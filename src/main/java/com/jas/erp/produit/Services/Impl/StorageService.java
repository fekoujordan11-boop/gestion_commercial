package com.jas.erp.produit.Services.Impl;

import com.jas.erp.produit.Models.FileData;
import com.jas.erp.produit.Repositories.FileDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
public class StorageService {

//    @Autowired
//    private StorageRepository repository;

    @Autowired
    private FileDataRepository fileDataRepository;

    private final String FOLDER_PATH = "src/main/resources/Medias/";

//    public String uploadImage(MultipartFile file) throws IOException {
//        ImageData imageData = repository.save(ImageData.builder()
//                .name(file.getOriginalFilename())
//                .type(file.getContentType())
//                .imageData(ImageUtils.compressImage(file.getBytes())).build());
//        if (imageData != null) {
//            return "file uploaded successfully : " + file.getOriginalFilename();
////            return FileData.builder().build();
//        }
//        return null;
//    }
//
//
//
//    public byte[] downloadImage(String fileName) {
//        Optional<ImageData> dbImageData = repository.findByName(fileName);
//        byte[] images = ImageUtils.decompressImage(dbImageData.get().getImageData());
//        return images;
//    }


    public Set<FileData> uploadImageToFileSystem(MultipartFile file) throws IOException {
        Set<FileData> fileDataSet = new HashSet<>();

        // Ensure the directory exists
        File directory = new File(FOLDER_PATH);
        if (!directory.exists()) {
            directory.mkdirs();
        }

        // Construct the file path
        String filePath = FOLDER_PATH + file.getOriginalFilename();
        File destinationFile = new File(filePath);

        // Transfer the file to the destination
        file.transferTo(destinationFile);

        // Create FileData object and add to the set (for response purposes)
        FileData fileData = FileData.builder()
                .name(file.getOriginalFilename())
                .type(file.getContentType())
                .filePath(filePath).build();

        fileDataSet.add(fileData);

        return fileDataSet;
    }

    public byte[] downloadImageFromFileSystem(String fileName) throws IOException {
        Optional<FileData> fileData = fileDataRepository.findByName(fileName);
        String filePath=fileData.get().getFilePath();
        byte[] images = Files.readAllBytes(new File(filePath).toPath());
        return images;
    }



}
