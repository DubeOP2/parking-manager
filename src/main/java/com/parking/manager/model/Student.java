package com.parking.manager.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Student {

    @GeneratedValue
    @Id
    public long Id;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "student_uploaded_file",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "uploaded_file_id")
    )
    public List<UploadedFile> uploadedFiles = new ArrayList<>();

    public List<UploadedFile> getUploadedFiles() {
        return uploadedFiles;
    }
}
