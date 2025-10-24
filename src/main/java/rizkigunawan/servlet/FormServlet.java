package rizkigunawan.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// Di postman pakai x-www-form-urlencoded agar bisa berjalan dengan baik.
// Jika memakai form-data, maka req.getParameter akan mengembalikan null.
@WebServlet("/form")
public class FormServlet extends HttpServlet{
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("firstName") + " " + req.getParameter("lastName");
        resp.getWriter().println("Hello " + name);
    }

}
