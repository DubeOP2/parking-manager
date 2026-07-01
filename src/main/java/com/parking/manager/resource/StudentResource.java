package com.parking.manager.resource;


import com.parking.manager.model.MultipartBody;
import com.parking.manager.model.Student;
import com.parking.manager.model.UploadedFile;
import com.parking.manager.service.StudentService;
import io.vertx.ext.web.FileUpload;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

@Path("/students")
public class StudentResource {

    @Inject
    StudentService s;

    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Path("/addFileToStudent")
    public Response addFileToStudent(@QueryParam("id") Long id, MultipartBody m) throws IOException {
        if (!s.exists(id)) {
            return Response.status(Response.Status.NOT_FOUND).entity("Student nije pronadjen.").build();
        }
        try {
//            Files.createDirectories(java.nio.file.Path.of("C:/uploads/"));
            java.nio.file.Path path = java.nio.file.Path.of("C:/uploads/" + m.filename);

            if (!Files.exists(path)) {
                Files.copy(m.file.uploadedFile(), path);
            }

            UploadedFile u = new UploadedFile();
            u.setFilename(path.toString());

            Student s1 = s.getStudent(id);
            s1.getUploadedFiles().add(u);
            s.updateStudent(s1);

            return Response.ok().entity("Uspjesno dodati fajlovi.").build();
        } catch (IOException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build();
        }

    }

    @GET
    @Path("/getStudentWithFiles")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    public Response getStudentWithFiles(@QueryParam("id") Long id) throws IOException {
        Student s1 = s.getStudent(id);
        if (!s.exists(id)) {
            return Response.status(Response.Status.NOT_FOUND).entity("Student nije pronadjen.").build();
        }

        List<UploadedFile> files = s1.getUploadedFiles();

        for (int i = 0; i < files.size(); i++) {
            UploadedFile u = files.get(i);
            u.setFile(new java.io.File(u.getFilename()));
        }

        return Response.ok(s1).build();
    }

    @POST
    @Path("/addStudent")
    public void addStudent(Student s1) {
        s.saveStudent(s1);
    }
}
