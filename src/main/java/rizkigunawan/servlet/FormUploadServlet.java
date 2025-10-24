package rizkigunawan.servlet;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

@WebServlet("/form-upload")
@MultipartConfig
public class FormUploadServlet extends HttpServlet{
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        Part profilePicture = req.getPart("profilePicture");

        String fileName = profilePicture.getSubmittedFileName();

        Path uploadDirectory = Paths.get(
                // Membaca path absolute dari project saat ini.
                System.getProperty("user.dir"),
                "upload", 
                UUID.randomUUID().toString()
            );
        // Membuat direktori upload jika belum ada.
        Files.createDirectories(uploadDirectory);
        // Menentukan lokasi file yang akan diupload.
        Path uploadLocation = uploadDirectory.resolve(fileName);

        try (InputStream inputStream = profilePicture.getInputStream()) {
            Files.copy(inputStream, uploadLocation);
        }

        resp.getWriter().printf("Hello %s, your profile saved in %s%n", name, uploadLocation.toString());
    }

}
