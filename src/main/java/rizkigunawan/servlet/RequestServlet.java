package rizkigunawan.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/request")
public class RequestServlet extends HttpServlet{
    
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.getWriter().println("Method: " + req.getMethod());
        resp.getWriter().println("Query String: " + req.getQueryString());
        resp.getWriter().println("Request URI: " + req.getRequestURI());
        resp.getWriter().println("Context Path: " + req.getContextPath());
        resp.getWriter().println("Servlet Path: " + req.getServletPath());
    }

}
