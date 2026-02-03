package org.example.test.infra.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.List;

public class LoggingFilter extends OncePerRequestFilter {
    private static final Logger log = LoggerFactory.getLogger(LoggingFilter.class);

    private final List<String> excludePaths;

    public LoggingFilter(List<String> excludePaths) {
        log.info(">>> LoggingFilter initialized with excludePaths: {}", excludePaths);
        this.excludePaths = excludePaths;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getServletPath();
        return excludePaths.stream()
                .map(String::trim)
                .anyMatch(excludePath -> excludePath.equals(path));
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // 【進來】記錄開始時間與請求資訊
        long startTime = System.currentTimeMillis();
        String path = request.getRequestURI();
        String method = request.getMethod();

        log.info(">>> [REQ] Start - Method: [{}], Path: [{}]", method, path);

        try {
            // 往下交給下一個 Filter 或 Controller
            filterChain.doFilter(request, response);
        } finally {
            // 【出去】計算耗時並打印
            // 無論執行成功或是拋出例外，finally 區塊保證一定會執行
            long duration = System.currentTimeMillis() - startTime;
            int status = response.getStatus(); // 取得 HTTP 狀態碼 (200, 500 等)

            log.info("<<< [RES] End - Path: [{}], Status: [{}], Duration: [{}ms]", path, status, duration);
        }
    }
}