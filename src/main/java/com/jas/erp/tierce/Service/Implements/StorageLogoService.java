package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.produit.Models.FileData;
import com.jas.erp.tierce.Repository.LogoDataRepo;
import com.jas.erp.tierce.model.LogoData;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Service
@AllArgsConstructor
public class StorageLogoService {

    private LogoDataRepo logoDataRepo;

    private final String FOLDER_PATH = "G:\\JAS PROjet\\ERP\\core-manage\\kyria-core-management\\src\\main\\java\\com\\jas\\erp\\MediasData\\Logo";

    public String uploadImageToFileSystem(MultipartFile file) throws IOException {
        String logPath=FOLDER_PATH+file.getOriginalFilename();

        LogoData logoData=logoDataRepo.save(LogoData.builder()
                .name(file.getOriginalFilename())
                .type(file.getContentType())
                .logoPath(logPath).build());

        file.transferTo(new File(logPath));

        if (logoData != null) {
            return logPath;
        }
        return null;
    }
}
