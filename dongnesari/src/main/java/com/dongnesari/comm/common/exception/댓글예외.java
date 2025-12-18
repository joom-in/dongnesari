package com.dongnesari.comm.common.exception;

public class 댓글예외 extends RuntimeException {
	private static final long serialVersionUID = 1L;
    private final 댓글예외원인 errorCode;

    public 댓글예외(댓글예외원인 errorCode) {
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

    public 댓글예외원인 getError() {
        return errorCode;
    }

    /** 오류코드와 메시지를 담는 enum */
    public enum 댓글예외원인 {
    	댓글번호입력안함("REPLY_ID_NOT_INPUT", "댓글 번호를 입력하세요."),
    	댓글번호가숫자가아님("REPLY_ID_PATTERN", "댓글 번호는 숫자로 입력해 주세요."),
    	
        댓글작성실패("WRITE_FAIL", "댓글 작성이 실패했습니다."),
        삭제권한없음("NO_AUTH", "댓글 삭제 권한이 없습니다."),
    	내용안씀("NEED_CONTENT", "내용을 입력하세요."),
    	
    	댓글없음("REPLY_NOT_FOUND", "해당 댓글이 존재하지 않습니다."),
    	이미삭제됨("ALREDAY_DELETE", "이미 삭제된 댓글입니다."),
    	
        몰루("UNKNOWN", "알 수 없는 오류가 발생했습니다.");

        private final String code;
        private final String message;

        댓글예외원인(String code, String message) {
            this.code = code;
            this.message = message;
        }

        public String code() { return code; }
        public String message() { return message; }
    }
}