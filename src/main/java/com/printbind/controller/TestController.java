package com.printbind.controller;

import com.printbind.model.UserInfo;
import com.printbind.model.response.ErrorResponse;
import com.printbind.service.UserInfoService;
import org.apache.tika.Tika;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/test")
public class TestController {

    private final UserInfoService userService;

    public TestController(UserInfoService userService) {
        this.userService = userService;
    }

    @GetMapping
    String succeedTest() {
        return "PrintBind WORKING WELL";
    }

    @PostMapping("/profile")
    public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            String fileType = new Tika().detect(file.getInputStream());
            if (file.getSize() > 2 * 1024 * 1024) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body(new ErrorResponse("File size exceeds the maximum allowed size of 2MB.", HttpStatus.BAD_REQUEST, false));
            }
//            if ("image/png".equals(fileType) || "application/pdf".equals(fileType)) {
            System.out.print(file.getSize());
            ErrorResponse uploadImage = userService.uploadImage(file);
            return ResponseEntity.status(HttpStatus.OK).body(uploadImage);
//            } else {
//                return ResponseEntity
//                        .status(HttpStatus.BAD_REQUEST)
//                        .body(new ErrorResponse("Invalid file type. You can only upload PNG and PDF files.", 400, false));
//            }
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse("File upload failed.", HttpStatus.INTERNAL_SERVER_ERROR, false));
        }
    }

    @GetMapping("/profile/{id}")
    public ResponseEntity<InputStreamResource> downloadImageById(@PathVariable Long id) {
        try {
            Optional<byte[]> imageDataOptional = Optional.ofNullable(userService.downloadImageById(id));

            if (imageDataOptional.isPresent()) {
                byte[] imageData = imageDataOptional.get();

                String contentType = "image/png";

                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.parseMediaType(contentType));
                headers.setContentDispositionFormData("attachment", "image-" + id + ".png");

                InputStreamResource resource = new InputStreamResource(new ByteArrayInputStream(imageData));

                return ResponseEntity.ok()
                        .headers(headers)
                        .body(resource);
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }


    @GetMapping("/api")
    List<UserInfo> testApi() {
        return userService.getAll();
    }
}
