package com.dongnesari.comm.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// 많이 쓰는 메서드들 여기에 짱박아놓고 쓰면 될걸요
public class ServletUtil {
	// post 방식으로 보내는 json데이터 읽어서 문자열로 바꿔주는 메서드
    public static String readRequestBody(HttpServletRequest request) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader reader = request.getReader()) {
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
        }
        return sb.toString();
    }
    
    /**
	 * 
	 * 오류 메시지와 함께 오류 페이지로 던져버리는 메서드.
	 * 조건문과 함께 호출 후 꼭 return 써서 밑으로 흐르지 않게 해야함!
	 * 
	 * @author 송태호
	 * @param errorMsg 당신이 보여주고 싶은 오류메시지
	 * @param request doGet, handleXXX 의 request 그대로 전달
	 * @param response doGet, handleXXX 의 response 그대로 전달
	 */
    public static void throwToErrorPage(String errorMsg, HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	request.setAttribute("errorMsg", errorMsg);
    	request.getRequestDispatcher("/WEB-INF/views/common/error.jsp").forward(request, response);
    }
    
    /**
	 * 어떤 페이지에 GET 방식으로 접근하려 할 때<br>
	 * 제공하는 메시지를 alert로 띄워주며 이전 페이지로 돌려보내는 메서드.<br>
	 * 메서드 호출 후 return으로 이후 코드 동작 막아줘야 함.
	 * @param alertMsg alert로 띄워줄 메시지
	 * @param request 서블릿에서 쓰던 request 넣어주면 됨
	 * @param response 서블릿에서 쓰던 reponse 넣어주면 됨
	 * @author 송태호
	 */
	public static void returnToBackPageWithMsg(String alertMsg, HttpServletRequest request, HttpServletResponse response) throws IOException {
		String referer = request.getHeader("Referer");
	    String redirectUrl;
	    if (referer != null && referer.startsWith(request.getScheme() + "://" + request.getServerName())) {
	        redirectUrl = referer;
	    } else {
	        redirectUrl = request.getContextPath() + "/main";
	    }

	    response.setContentType("text/html; charset=UTF-8");
	    response.setCharacterEncoding("UTF-8");
	    PrintWriter out = response.getWriter();
	    out.println("<script>");
	    out.println("alert('" + alertMsg + "');");
	    out.println("location.href='" + redirectUrl + "';");
	    out.println("</script>");
	    out.flush();
	    return;
	}
	
	
}