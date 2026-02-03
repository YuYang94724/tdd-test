package org.example.test.infra.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

// 3. 例外處理與耗時統計 (順序 3)
public class LogicExceptionHandlerFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        long startTime = System.currentTimeMillis();
        try {
            chain.doFilter(request, response);
        } catch (Exception e) {
            handleException(response, e, startTime);
        }
    }

    private void handleException(HttpServletResponse response, Exception e, long startTime) throws IOException {
        long duration = System.currentTimeMillis() - startTime;
        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(500);
        String json = String.format("{\"error\":\"%s\",\"duration\":\"%dms\"}", e.getMessage(), duration);
        response.getWriter().write(json);
    }
}