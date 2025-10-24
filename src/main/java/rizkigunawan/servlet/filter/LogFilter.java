package rizkigunawan.servlet.filter;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import lombok.extern.slf4j.Slf4j;

@WebFilter("/*")
@Slf4j
public class LogFilter extends HttpFilter{
    
    @Override
    protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        log.info("Receive request for URL {}", request.getRequestURI());
        // Lanjutkan ke filter selanjutnya atau servlet tujuan.
        // Jika tidak memakai ini, maka request tidak akan diteruskan.
        chain.doFilter(request, response);
    }

}
