package com.dongnesari.comm.admin.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * 관리자 로그인 여부를 체크하는 필터<br>
 * /admin/* 으로 들어오는 모든 요청에 대해 먼저 실행됨<br>
 * 주요 기능 : 관리자 로그인 안 했으면 로그인 페이지로 강제 이동시킴
 */
@WebFilter("/admin/*")  // 이 경로로 들어오는 모든 요청에 대해 필터 적용
public class AdminLoginCheckFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        // ServletRequest와 ServletResponse를 HttpServletRequest/Response로 캐스팅
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        // 세션에서 관리자 로그인 정보 꺼냄
        HttpSession session = request.getSession();
        Object adminLogin = session.getAttribute("loginAdmin");

        // 요청된 URI를 가져옴
        String uri = request.getRequestURI();

        // 로그인 페이지로 가는 요청은 필터를 통과시킴 (예외 처리)
        if (uri.contains("/admin/login") || uri.contains("/admin/login.do") || uri.contains("/admin/logout")) {
            chain.doFilter(req, res); // 그냥 다음으로 넘김 (로그인 페이지는 검사 안 함)
            return;
        }

        if (adminLogin == null) {
            session.setAttribute("loginMsg", "관리자 로그인이 필요한 서비스입니다."); // 메시지 저장
            response.sendRedirect(request.getContextPath() + "/admin/login"); // 로그인 페이지로 이동
            return;
        }

        // 로그인 상태이면 요청 처리 계속 진행
        chain.doFilter(req, res);
    }
}