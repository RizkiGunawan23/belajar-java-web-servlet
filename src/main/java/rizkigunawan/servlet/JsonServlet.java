package rizkigunawan.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/json")
public class JsonServlet extends HttpServlet{
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String json = "{'name': 'Rizki Gunawan', 'email': 'rizkigunawan@mail.com'}"
                .replaceAll("\'", "\"");
        resp.setContentType("application/json");
        resp.getWriter().println(json);
    }

}
