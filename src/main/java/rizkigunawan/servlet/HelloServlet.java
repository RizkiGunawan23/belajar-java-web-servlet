package rizkigunawan.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// urlPatterns bisa lebih dari satu.
// Bukan berarti harus dua-duanya dipanggil, cukup salah satu saja.
// Misal: /hello atau /world
@WebServlet(urlPatterns = {"/hello", "/world"})
public class HelloServlet extends HttpServlet {
    
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.getWriter().println("Hello World!");
    }

}
