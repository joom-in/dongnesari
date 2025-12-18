package com.dongnesari.comm.util.하드코딩방지;

public enum 어트리븉 {
	돌려보낼주소("redirect_url"),
	
    로그인데이터("login_data"),
    찾은아이디들("found_ids"),
    비번바꿀아이디("pwReset-loginId"),
    인증코드("auth_code"),
    프로필("profile"),
    
    게시판정보("board_info"),
    게시판이름("board_name"),
    하위카테고리들("sub_categories"),
    
    요청한게시판의페이지("board_page"),
    게시글목록("post_list"),
    게시글상세("post_detail"),
    게시글번호("post_id"),
    게시글좋아요눌렀는지("is_liked"),
    게시글좋댓조스("post_stat"),
    게시글사진주소들("pic_directories"),
    
    게시글수정폼데이터("post_rewrite"),
    
    신고카테고리목록("report_categories"),
    신고대상("report_target"),
    신고대상설명("report_target_plus"),
    내신고리스트("my_report_list"),
    신고내역상세("report_detail"),
    
    관리자가볼신고대상과신고내용("admin_report_detail"),
    
    ;

    private final String value;

    어트리븉(String value) {
        this.value = value;
    }

    public String get() {
        return value;
    }
}