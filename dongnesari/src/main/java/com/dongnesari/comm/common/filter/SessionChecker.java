package com.dongnesari.comm.common.filter;

import java.io.IOException;
import java.util.Enumeration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

public class SessionChecker implements Filter {

    private static final Logger logger = LogManager.getLogger(SessionChecker.class);

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        logger.info("세션체커필터 가동.");
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;

        String uri = httpRequest.getRequestURI();
        String contextPath = httpRequest.getContextPath();
        if (uri.startsWith(contextPath + "/resources/")) {
            chain.doFilter(request, response);
            return;
        }

        // 요청 시점 세션 상태 확인
        HttpSession session = httpRequest.getSession(false);
        if (session != null) {
        	Enumeration<String> attributeNames = session.getAttributeNames();
            if (attributeNames.hasMoreElements()) {
            	logger.info("요청 전 세션 데이터 목록 :");
                while (attributeNames.hasMoreElements()) {
                    String key = attributeNames.nextElement();
                    Object value = session.getAttribute(key);
                    logger.info(" * {} = {}", key, value);
                }
            }
        }

        String requestURI = httpRequest.getRequestURI();               // /some/path
        String queryString = httpRequest.getQueryString();             // param1=abc&param2=123
        String fullURL = requestURI + (queryString != null ? "?" + queryString : "");
        String method = httpRequest.getMethod();
        logger.info("요청 URL: {}, 요청 방식: {}", fullURL, method);

        // 요청 처리 진행
        chain.doFilter(request, response);

        session = httpRequest.getSession(false);
        if (session != null) {
        	Enumeration<String> attributeNames = session.getAttributeNames();
            if (attributeNames.hasMoreElements()) {
            	logger.info("응답 후 세션 데이터 목록 :");
                while (attributeNames.hasMoreElements()) {
                    String key = attributeNames.nextElement();
                    Object value = session.getAttribute(key);
                    logger.info(" * {} = {}", key, value);
                }
            }
        }

        System.out.println();
    }

    @Override
    public void destroy() {
        logger.info("세션체커필터 종료.");
    }
}