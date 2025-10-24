package rizkigunawan.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/todolist")
public class TodolistServlet extends HttpServlet{

    private List<String> todoList = new ArrayList<>();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.getWriter().write(todoList.toString());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String todoItem = req.getParameter("todo-item");
        if (todoItem == null || todoItem.isEmpty()) {
            resp.getWriter().println("Todo item tidak valid!");
            return;
        }

        todoList.add(todoItem);
        resp.getWriter().println("Berhasil menambahkan todo item: " + todoItem);
    }

}
