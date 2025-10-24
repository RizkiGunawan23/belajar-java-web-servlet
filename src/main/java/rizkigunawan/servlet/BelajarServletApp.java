package rizkigunawan.servlet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

// Menandai kelas ini sebagai aplikasi Spring Boot dan mengaktifkan pemindaian komponen servlet
// di dalam package ini dan sub-package-nya.
// Dengan ini, servlet yang didefinisikan dengan anotasi @WebServlet akan terdeteksi secara otomatis.
// Aplikasi berjalan di atas server embedded Tomcat dari Spring Boot.
@ServletComponentScan
@SpringBootApplication
public class BelajarServletApp {
    
    public static void main(String[] args) {
        SpringApplication.run(BelajarServletApp.class);
    }

}
