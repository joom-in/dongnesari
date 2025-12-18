package com.dongnesari.comm.common.exception;

public class 신고예외 extends RuntimeException {
	private static final long serialVersionUID = 1L;
    private final 신고예외원인 errorCode;

    public 신고예외(신고예외원인 errorCode) {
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

    public 신고예외원인 getError() {
        return errorCode;
    }

    /** 오류코드와 메시지를 담는 enum */
    public enum 신고예외원인 {
    	신고타입불명("UNKNOWN_TYPE", "신고 대상이 불분명합니다."),
    	신고대상없음("NO_TARGET", "신고 대상이 없습니다."),
    	신고번호가숫자가아님("QUERY_ID_PATTERN", "신고 번호는 숫자로 입력해 주세요."),
    	권한없음("NO_AUTH", "해당 신고에 대한 권한이 없습니다."),
    	
        몰루("UNKNOWN", "알 수 없는 오류가 발생했습니다.");

        private final String code;
        private final String message;

        신고예외원인(String code, String message) {
            this.code = code;
            this.message = message;
        }

        public String code() { return code; }
        public String message() { return message; }
    }
}