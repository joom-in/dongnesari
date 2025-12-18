package com.dongnesari.comm.common.exception;

public class 관리자예외 extends RuntimeException {
	private static final long serialVersionUID = 1L;
    private final 관리예외원인 errorCode;

    public 관리자예외(관리예외원인 errorCode) {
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

    public 관리예외원인 getError() {
        return errorCode;
    }

    /** 오류코드와 메시지를 담는 enum */
    public enum 관리예외원인 {
    	글번호숫자아님("POST_ID_TYPE", "유효하지 않은 글 번호입니다."),
    	신고상태코드불명("INVALID_CODE", "올바르지 않은 코드입니다."),
    	신고글찾을수없음("NOT_FOUND", "해당 신고 글을 찾을 수 없습니다."),
    	
    	신고답변행동코드불명("INVALID_CODE", "올바르지 않은 답변 행동 코드입니다."),
    	
    	개발중인기능("IN_DEV", "개발 중인 기능입니다."),
    	
        몰루("UNKNOWN", "알 수 없는 오류가 발생했습니다.");
    	

        private final String code;
        private final String message;

        관리예외원인(String code, String message) {
            this.code = code;
            this.message = message;
        }

        public String code() { return code; }
        public String message() { return message; }
    }
}