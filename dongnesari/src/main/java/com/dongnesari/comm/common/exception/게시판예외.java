package com.dongnesari.comm.common.exception;

public class 게시판예외 extends RuntimeException {
	private static final long serialVersionUID = 1L;
    private final 원인 errorCode;

    public 게시판예외(원인 errorCode) {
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

    public 원인 getError() {
        return errorCode;
    }

    /** 오류코드와 메시지를 담는 enum */
    public enum 원인 {
    	게시판아이디입력안함("BOARD_NAME_NOT_INPUT", "게시판 이름을 입력해주세요."),
    	게시판없음("BOARD_NOT_FOUND", "존재하지 않는 게시판입니다."),
    	준비중인게시판("BOARD_UNREADY", "아직 준비중인 게시판입니다."),
    	게시판페이지가0이하임("PAGE_MUST_POSI", "게시판 페이지는 양의 정수여야 합니다."),
    	자식카테고리가아님("NOT_SUB_CATEGORY", "요청한 게시판에 해당 카테고리가 없습니다."),
    	
    	게시글번호입력안함("POST_ID_NOT_INPUT", "게시글 번호를 입력하세요."),
    	게시글번호가숫자가아님("POST_ID_PATTERN", "게시글 번호는 숫자로 입력해 주세요."),
        게시글없음("POST_NOT_FOUND", "해당 게시글이 존재하지 않습니다."),
        
        비공개("POST_PRIVATE", "관리자와 작성자 본인만 볼 수 있는 게시글입니다."),
        삭제또는숨김("POST_NOT_REACHABLE", "삭제되었거나 숨겨진 게시글입니다."),
        
        게시글작성실패("WRITE_FAIL", "글 작성이 실패했습니다."),
        
        수정삭제권한없음("NO_AUTH", "해당 게시글에 대한 권한이 없습니다."),
        제목안씀("NEED_TITLE", "제목을 입력하세요."),
    	내용안씀("NEED_CONTENT", "내용을 입력하세요."),
    	카테고리지정안함("NEED_CATEGORY", "카테고리를 지정하세요."),
    	이미삭제됨("ALREDAY_DELETE", "이미 삭제된 게시글입니다."),
    	
    	잘못된요청("ILLEGAL_REQUEST", "잘못된 요청입니다."),
    	
        몰루("UNKNOWN", "알 수 없는 오류가 발생했습니다."),
    	디버깅("DEBUGING", "디버깅 중임.");
    	
        private final String code;
        private final String message;

        원인(String code, String message) {
            this.code = code;
            this.message = message;
        }

        public String code() { return code; }
        public String message() { return message; }
    }
}