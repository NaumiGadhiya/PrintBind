package com.printbind.service.impl;

import com.printbind.exception.InvalidRequestException;
import com.printbind.model.Address;
import com.printbind.model.ImageFile;
import com.printbind.model.UserInfo;
import com.printbind.model.response.ErrorResponse;
import com.printbind.payload.UserPayload;
import com.printbind.repository.AddressRepository;
import com.printbind.repository.ImageRepository;
import com.printbind.repository.UserInfoRepository;
import com.printbind.service.UserInfoService;
import com.printbind.util.GlobalConstant;
import com.printbind.util.ImageUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class UserInfoServiceImpl implements UserInfoService {

    private final UserInfoRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ImageRepository imageRepository;

    public UserInfoServiceImpl(
            UserInfoRepository userRepository,
            PasswordEncoder passwordEncoder,
            ImageRepository imageRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.imageRepository = imageRepository;
    }

    @Override
    public ErrorResponse uploadImage(MultipartFile file) throws IOException {

        ImageFile imageEntity = imageRepository.save(ImageFile.builder()
                .name(file.getOriginalFilename())
                .type(file.getContentType())
                .imageData(ImageUtils.compressImage(file.getBytes())).build());

        if (imageEntity != null) {
            return new ErrorResponse("file uploaded successfully : " + file.getOriginalFilename(), HttpStatus.CREATED, true);
        }
        return null;
    }

    @Override
    public byte[] downloadImageById(Long id) {
        Optional<ImageFile> dbImageDataOptional = imageRepository.findById(id);
        byte[] imageData = ImageUtils.decompressImage(dbImageDataOptional.get().getImageData());
        return imageData;
    }

    @Override
    public UserInfo signup(UserPayload userPayload) {
        Optional<UserInfo> existingUser = userRepository.findByEmail(userPayload.getEmail());

        if (existingUser.isPresent()) {
            log.error("User with email {} already exists", userPayload.getEmail());
            throw new InvalidRequestException("User with " + userPayload.getEmail() + " already exists");
        }

        if (userPayload.getPassword().trim().isEmpty() || userPayload.getPassword().trim().length() < 8){
            throw new InvalidRequestException("Password must contain 8 character");
        }

        UserInfo user = new UserInfo();
        BeanUtils.copyProperties(userPayload, user, "password", "addresses");
        user.setPassword(passwordEncoder.encode(userPayload.getPassword()));

        // ✅ Correctly set the profile image
        if (userPayload.getProfileImage() != null && userPayload.getProfileImage().length > 0) {
            user.setProfileImage(userPayload.getProfileImage());
        }

        if (!CollectionUtils.isEmpty(userPayload.getAddresses())) {
            List<Address> addressList = userPayload.getAddresses().stream().map(userAddress -> {
                Address address = new Address();
                BeanUtils.copyProperties(userAddress, address);
                address.setUser(user);
                return address;
            }).collect(Collectors.toList());

            user.setAddresses(addressList);
        }
        return userRepository.save(user);
    }

    @Override
    public List<UserInfo> getAll() {
        return userRepository.findAllByActiveIsTrue();
    }

    @Override
    public UserInfo getOne(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new NoSuchElementException(GlobalConstant.USER_NOT_FOUND_MSG + id));
    }

    @Override
    public UserInfo change(Long id, UserPayload userPayload) {
        UserInfo existingUser = this.getOne(id);

        // Email update check
        if (userPayload.getEmail() != null && !userPayload.getEmail().equals(existingUser.getEmail())) {
            Optional<UserInfo> emailCheckUser = userRepository.findByEmail(userPayload.getEmail());
            if (emailCheckUser.isPresent()) {
                throw new InvalidRequestException("User with email " + userPayload.getEmail() + " already exists.");
            }
            existingUser.setEmail(userPayload.getEmail());
        }

        // Update basic fields
        BeanUtils.copyProperties(userPayload, existingUser, "id", "password", "addresses", "profileImage");

        // Update password if provided
        if (userPayload.getPassword() != null && !userPayload.getPassword().isBlank()) {
            existingUser.setPassword(passwordEncoder.encode(userPayload.getPassword()));
        }

        // ✅ Update profile image if provided
        if (userPayload.getProfileImage() != null && userPayload.getProfileImage().length > 0) {
            existingUser.setProfileImage(userPayload.getProfileImage());
        }

        // ✅ Fix orphan removal issue by updating addresses properly
        if (!CollectionUtils.isEmpty(userPayload.getAddresses())) {
            // Clear existing addresses safely
            existingUser.getAddresses().clear();

            // Add new addresses and set user reference
            userPayload.getAddresses().forEach(userAddress -> {
                Address address = new Address();
                BeanUtils.copyProperties(userAddress, address);
                address.setUser(existingUser);
                existingUser.getAddresses().add(address);
            });
        }

        return userRepository.save(existingUser);
    }


    @Override
    public void delete(Long id) {
        UserInfo user = this.getOne(id);
        if (user != null) {
            userRepository.deleteById(id);
        }
    }
}
