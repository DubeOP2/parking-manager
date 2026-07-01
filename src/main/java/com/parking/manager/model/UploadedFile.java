package com.parking.manager.model;

import io.vertx.ext.web.FileUpload;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;

import java.io.File;

@Entity
public class UploadedFile {

    @GeneratedValue
    @Id
    private Long id;

    private String filename;

    @Transient
    private File file;

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public void setFile(File file) {
        this.file = file;
    }

    public String getFilename() {
        return this.filename;
    }
}
