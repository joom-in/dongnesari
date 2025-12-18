package com.dongnesari.comm.common.exception;

public class 그룹예외 extends RuntimeException {
    private static final long serialVersionUID = 1L;
    private final 그룹예외원인 errorCode;

    public 그룹예외(그룹예외원인 errorCode) {
        super(errorCode.message());
        this.errorCode = errorCode;
    }

    public 그룹예외(그룹예외원인 errorCode, Throwable cause) {
        super(errorCode.message(), cause);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode.code();
    }

    @Override
    public String getMessage() {
        return errorCode.message();
    }

    public 그룹예외원인 getError() {
        return errorCode;
    }

    public enum 그룹예외원인 {
        // --- 입력값 관련 오류 ---
        ID_필수("GROUP_ID_REQUIRED", "모임 ID는 필수입니다."),
        이름_필수("NAME_REQUIRED", "모임 이름을 입력해주세요."),
        카테고리_필수("CATEGORY_REQUIRED", "카테고리를 선택해주세요."),

        // --- 권한 관련 오류 ---
        수정권한_없음("NO_EDIT_AUTH", "모임 수정 권한이 없습니다."),
        삭제권한_없음("NO_DELETE_AUTH", "모임 삭제 권한이 없습니다."),
        로그인필요("LOGIN_REQUIRED", "로그인이 필요한 서비스입니다."),

        // --- 조회/처리 관련 오류 ---
        모임없음("GROUP_NOT_FOUND", "해당 모임이 존재하지 않습니다."),
        이미삭제됨("ALREADY_DELETED", "이미 삭제된 모임입니다."),
        생성실패("CREATE_FAILED", "모임 생성에 실패했습니다."),
        가입실패("JOIN_FAILED", "모임 가입에 실패했습니다."),
        이미가입됨("ALREADY_JOINED", "이미 가입된 모임입니다."),
        가입대기중("JOIN_PENDING", "이미 가입 신청 후 승인 대기중입니다."),
        정원초과("CAPACITY_FULL", "모임 정원이 초과되었습니다."),
        가입정책_불가("JOIN_POLICY_UNMET", "모임 가입 정책에 맞지 않습니다."),

        // --- 삭제/탈퇴 관련 오류 ---
        삭제실패("DELETE_FAILED", "삭제에 실패했습니다."),
        탈퇴실패("LEAVE_FAILED", "모임 탈퇴에 실패했습니다."),
        수정실패("EDIT_FAILED", "모임 탈퇴에 실패했습니다."),

        // --- 게시글 오류 ---
        게시글작성실패("POST_CREATE_FAILED", "게시글 작성에 실패했습니다."),
        게시글수정실패("POST_UPDATE_FAILED", "게시글 수정에 실패했습니다."),
        게시글삭제실패("POST_DELETE_FAILED", "게시글 삭제에 실패했습니다."),

        // --- 댓글 오류 ---
        댓글작성실패("COMMENT_CREATE_FAILED", "댓글 작성에 실패했습니다."),
        댓글삭제실패("COMMENT_DELETE_FAILED", "댓글 삭제에 실패했습니다."),

        // --- 일정 오류 ---
        일정등록실패("SCHEDULE_CREATE_FAILED", "일정 등록에 실패했습니다."),
        일정삭제실패("SCHEDULE_DELETE_FAILED", "일정 삭제에 실패했습니다."),
        알수없는오류("UNKNOWN_ERROR", "알 수 없는 오류가 발생했습니다.");

        private final String code;
        private final String message;

        그룹예외원인(String code, String message) {
            this.code = code;
            this.message = message;
        }

        public String code()    { return code; }
        public String message() { return message; }
    
    }
}