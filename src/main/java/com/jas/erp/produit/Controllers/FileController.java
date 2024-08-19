//package com.jas.erp.produit.Controllers;
//
//import lombok.extern.slf4j.Slf4j;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.ResponseBody;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.nio.file.Paths;
//
//@RestController
//@Slf4j
//public class FileController {
//
//    private static final Logger logger = LoggerFactory.getLogger(FileController.class);
//
//    @GetMapping("/static/Medias/{fileName:.+}")
//    @ResponseBody
//    public String serveStaticFile(@PathVariable String fileName) {
//        String mediaDirectory = "src/main/resources/static/Medias/";
//        Path filePath = Paths.get(mediaDirectory, fileName);
//
//        if (Files.exists(filePath)) {
//            logger.info("File {} exists at {}", fileName, filePath);
//            return "File found at " + filePath.toString();
//        } else {
//            logger.error("File {} does not exist at {}", fileName, filePath);
//            return "File not found";
//        }
//    }
//}
