package com.dongnesari.comm.common.exception;

public class 회원예외 extends RuntimeException {
	private static final long serialVersionUID = 1L;
    private final 회원예외원인 errorCode;

    public 회원예외(회원예외원인 errorCode) {
        super(errorCode.message);  // 부모 예외에 메시지 전달
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode.code;
    }

    @Override
    public String getMessage() {
        return errorCode.message;
    }

    public 회원예외원인 getError() {
        return errorCode;
    }

    /** 오류코드와 메시지를 담는 enum */
    public enum 회원예외원인 {
    	회원가입필수입력값누락("NEED_MORE", "를 입력하지 않았습니다."),
    	회원가입유효성검사실패("NO_VALIDATED", "를 다시 확인해 주세요."),
    	인증안된이메일("NO_AUTH_EMAIL", "인증된 이메일이 아닙니다."),
    	주소지저장실패("INVALID_ADDRESS", "주소를 다시 확인해 주세요."),
    	
    	로그인필요("NEED_LOGIN", "로그인이 필요한 서비스입니다."),
    	로그인실패("LOGIN_FAIL", "잘못된 아이디나 비밀번호를 입력하셨습니다."),
    	이미로그인함("ALREADY", "이미 로그인 상태입니다."),
    	일치하는이메일보유자없음("NO_SUCH_EMAIL", "해당 주소로 가입한 회원이 없습니다."),
    	
    	
        몰루("UNKNOWN", "알 수 없는 오류가 발생했습니다.");
    	

        private final String code;
        private final String message;

        회원예외원인(String code, String message) {
            this.code = code;
            this.message = message;
        }

        public String code() { return code; }
        public String message() { return message; }
    }
}