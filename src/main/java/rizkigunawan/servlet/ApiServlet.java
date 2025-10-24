package rizkigunawan.servlet;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import rizkigunawan.servlet.model.SayHelloRequest;
import rizkigunawan.servlet.util.JsonUtil;

@WebServlet("/api/say-hello")
public class ApiServlet extends HttpServlet{
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        SayHelloRequest sayHelloRequest = JsonUtil.getObjectMapper().readValue(req.getReader(), SayHelloRequest.class);
        String sayHello = "Hello " + sayHelloRequest.getFirstName() + " " + sayHelloRequest.getLastName();

        Map<String, String> response = new HashMap<>();
        response.put("data", sayHello);

        String jsonResponse = JsonUtil.getObjectMapper().writeValueAsString(response);

        resp.setContentType("application/json");
        resp.getWriter().println(jsonResponse);
    }

}
