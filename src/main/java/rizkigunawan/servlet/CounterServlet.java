package rizkigunawan.servlet;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicLong;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/counter")
public class CounterServlet extends HttpServlet{

    // AtomicLong digunakan untuk memastikan operasi penambahan bersifat thread-safe
    // sehingga tidak terjadi race condition pada saat banyak request masuk secara bersamaan
    // dan memastikan nilai counter selalu akurat.
    private final AtomicLong atomicLong = new AtomicLong(0);

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        long total = atomicLong.incrementAndGet();
        resp.getWriter().println("Total Counter: " + total);
    }

}
