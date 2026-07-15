package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.*;

@WebServlet("/image")
public class ImageServlet extends HttpServlet {

    private static final String IMAGE_DIR = "C:/library_images/";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String fileName = req.getParameter("name");

        if(fileName == null || fileName.isEmpty()){
            res.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        File file = new File(IMAGE_DIR + fileName);

        if(!file.exists()){
            res.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        // 🔥 Tipo imagen
        res.setContentType("image/jpeg");

        // 🔥 Enviar imagen
        FileInputStream fis = new FileInputStream(file);
        OutputStream os = res.getOutputStream();

        byte[] buffer = new byte[1024];
        int bytesRead;

        while((bytesRead = fis.read(buffer)) != -1){
            os.write(buffer, 0, bytesRead);
        }

        fis.close();
        os.close();
    }
}