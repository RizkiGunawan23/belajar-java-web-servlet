package rizkigunawan.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/unsafe")
public class UnsafeServlet extends HttpServlet{
    
    // Contoh Servlet yang tidak aman untuk diakses secara bersamaan (concurrent)
    // karena menggunakan variable instance untuk menyimpan response.
    // Jika diakses bersamaan oleh banyak user, maka response bisa saling tumpang tindih.
    // private String response = "";
    
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String response = "";

        String name = req.getParameter("name");
        Long sleep = Long.valueOf(req.getParameter("sleep"));

        response = "Hello " + name;

        try {
            Thread.sleep(sleep);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        resp.getWriter().println(response);
    }

}
