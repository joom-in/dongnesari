package com.dongnesari.comm.util.하드코딩방지;

import java.util.HashMap;
import java.util.Map;

/**
 * AJAX 등 클라이언트 요청에 대한 표준 응답 포맷 모음
 */
public enum 비동기응답 {
	필수요소("status", "code", "message", "data"),
    성공("ok", "ok", "요청이 성공적으로 처리되었습니다.", null),
    실패("no", "fail", "요청이 실패했습니다.", null),
    찾을수없음("no", "not-found", "해당 정보를 찾을 수 없습니다.", null),
    권한없음("no", "unauthorized", "권한이 없습니다.", null),
    로그인필요("no", "need-login", "로그인이 필요한 서비스입니다.", null),
    잘못된입력("no", "invalid-input", "입력값이 잘못되었습니다.", null),
    중복됨("no", "duplicate", "중복된 요청입니다.", null),
    테스트중("no", "debuging", "디버깅 중임.", null),
    
    로그인실패("no", "login_fail", "아이디나 비밀번호가 잘못되었습니다.", null),
    
    글수정실패("no", "fail", "글 수정이 실패했습니다.", null),
    글수정권한없음("no", "unauthorized", "작성자만 수정할 수 있습니다.", null),
    
    좋아요눌렀음("ok", "on-like", "좋아요를 눌렀습니다.", null),
    좋아요취소했음("ok", "no-like", "좋아요를 취소했습니다.", null),
    
    댓글삭제성공("ok", "reply-deleted", "삭제되었습니다.", null),
    
    몰루("no", "error", "요청 처리 중 알 수 없는 문제가 발생했습니다.", null),
    ;

    private final String 성공여부;
    private final String 상태코드;
    private final String 메시지;
    private final Object 데이터;

    비동기응답(String 상태, String 코드, String 메시지, Object 데이터) {
        this.성공여부 = 상태;
        this.상태코드 = 코드;
        this.메시지 = 메시지;
        this.데이터 = 데이터;
    }

    public String 상태() {
        return 성공여부;
    }

    public String 코드() {
        return 상태코드;
    }

    public String 메시지() {
        return 메시지;
    }
    
    public Object 데이터() {
    	return 데이터;
    }

    /**
     * Map 형태로 응답을 만들고 싶을 때 사용
     */
    public Map<String, Object> 맵() {
        Map<String, Object> map = new HashMap<>();
        map.put("status", 성공여부);
        map.put("code", 상태코드);
        map.put("message", 메시지);
        map.put("data", 데이터);
        return map;
    }
}
