package com.dongnesari.comm.util.하드코딩방지;

public enum DB코드 {
    게시글_활성("ACTIVE"),
    게시글_비공개("HIDE"),
    게시글_관리자삭제("ADMDEL"),
    게시글_관리자숨김("ADMHIDE"),
    게시글_삭제("DELETE"),
    
    신고수락("ACCEPT"),
    신고반려("REJECT"),
    
    플래그Y("Y"),
    플래그N("N"),
    
    회원("member"),
    게시글("post"),
    댓글("reply"),
    ;

    private final String value;

    DB코드(String value) {
        this.value = value;
    }

    public String get() {
        return value;
    }
}