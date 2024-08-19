package com.jas.erp.produit.Response;

public class FileDataResponse {

    private Long file_id;
    private String name;
    private String filePath;

    public Long getFile_id() {
        return file_id;
    }

    public void setFile_id(Long file_id) {
        this.file_id = file_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public FileDataResponse(Long file_id, String name, String filePath) {
        this.file_id = file_id;
        this.name = name;
        this.filePath = filePath;
    }
}
