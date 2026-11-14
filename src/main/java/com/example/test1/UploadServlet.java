
package com.example.test1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;

@WebServlet("/upload")
@MultipartConfig
public class UploadServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        // 1. Get the uploaded file
        Part filePart = req.getPart("file");

        // 2. Get the filename
        String fileName = new File(
                filePart.getSubmittedFileName()
        ).getName();

        // 3. Get the upload directory
        String uploadPath = getServletContext()
                .getRealPath("/upload");

        // 4. Create the directory if necessary
        File directory = new File(uploadPath);

        if (!directory.exists()) {
            directory.mkdirs();
        }

        // 5. Save the file
        File uploadedFile = new File(directory, fileName);

        filePart.write(uploadedFile.getAbsolutePath());

        // 6. Display confirmation
        resp.setContentType("text/html;charset=UTF-8");

        resp.getWriter().println(
                "<h2>Fichier uploade avec succes !</h2>"
        );

        resp.getWriter().println(
                "<p>Nom du fichier : " + fileName + "</p>"
        );
    }
}
