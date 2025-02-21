package com.printbind.repository;

import com.printbind.model.ImageFile;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface ImageRepository extends CrudRepository<ImageFile, Long> {

    Optional<ImageFile> findByName(String filename);
}
