package com.dongnesari.comm.common.filter;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;

public class UriChanger implements Filter {
	
	private static final Logger logger = LogManager.getLogger(SessionChecker.class);

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        logger.info("uri체인저 가동.");
    }
	
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
    	HttpServletRequest req = (HttpServletRequest) request;
        String uri = req.getRequestURI();
        String contextPath = req.getContextPath();
        
        System.out.println(uri);

        if (uri.startsWith(contextPath + "/home")) {
            RequestDispatcher dispatcher = request.getRequestDispatcher("/main/home");
            dispatcher.forward(request, response);
            return;
        }
    	chain.doFilter(request, response); // 그 외 요청은 정상 처리
    }
}