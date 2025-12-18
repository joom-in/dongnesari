package com.dongnesari.comm.util.하드코딩방지;

public enum 파라미터 {
    게시판고유번호("board_id"),
    게시판이름("board_name"),
    카테고리고유번호("category_id"),
    카테고리이름("category_name"),
    검색어("keyword"),
    
    
    게시판페이지("page"),
    게시글번호("post_id"),
    질의글번호("query_id"),
    
    회원고유번호("mem_id"),
    회원로그인아이디("login_id"),
    회원닉네임("nickname"),
    
    타입("type"),
    정보("info"),
    이웃만("only_neighbor")
    ;

    private final String value;

    파라미터(String value) {
        this.value = value;
    }

    public String get() {
        return value;
    }
}