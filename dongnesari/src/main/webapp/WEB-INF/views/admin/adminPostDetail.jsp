<%@page import="com.dongnesari.comm.boardGeneral.dto.ReplyDetailDTO"%>
<%@page import="com.dongnesari.comm.admin.dto.PictureAdminDTO"%>
<%@page import="java.util.List"%>
<%@ page import="java.io.File" %>
<%@page import="com.dongnesari.comm.util.하드코딩방지.어트리븉"%>
<%@page import="com.dongnesari.comm.boardGeneral.dto.PostDetailDTO"%>
<%@ page import="com.dongnesari.comm.boardGeneral.vo.PostVO" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    PostDetailDTO post = (PostDetailDTO) request.getAttribute("post_detail");
    List<PictureAdminDTO> pictureList = (List<PictureAdminDTO>) request.getAttribute("pictureList");
    List<ReplyDetailDTO> replyList = post.getReplyList();
    boolean hasCoord = post.getCoord() != null 
                    && post.getCoord().getLati() != null 
                    && post.getCoord().getLongi() != null;
    
    boolean isReport = post.getCategoryName().equals("시설신고");
    
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>게시글 상세보기</title>
<link href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&display=swap" rel="stylesheet">
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
<style>
body {
  background: linear-gradient(145deg, #ffeac3 0%, #fff7ea 100%);
  font-family: 'Roboto', 'Apple SD Gothic Neo', 'Noto Sans KR', sans-serif;
  min-height: 100vh;
}
.post-detail-wrap {
  background: #fff;
  border-radius: 28px;
  box-shadow: 0 2px 22px #ffe2b8a2;
  max-width: 900px;
  margin: 40px auto 48px auto;
  padding: 52px 48px 48px 48px;
}
.post-detail-top {
  margin-bottom: 10px;
}
.post-title-card {
  display: flex;
  align-items: flex-start;
  gap: 14px;
  padding: 26px 30px 22px 32px;
  background: linear-gradient(90deg,#fff6df 50%,#fffbe9 100%);
  border-radius: 17px 17px 0 0;
  border-bottom: 2.5px solid #ffe1a9;
  box-shadow: 0 1.5px 8px #ffecbf0d;
}
.post-title {
  font-size: 2.16rem;
  font-weight: 900;
  color: #ff9800;
  letter-spacing: -1.4px;
  line-height: 1.3;
  flex: 1;
  margin: 0;
  word-break: break-all;
  text-shadow: 0 1px 0 #fff7e8;
}
.post-category-badge {
  display: inline-block;
  background: #f5f6fa;
  color: #606877;
  font-size: 1.02em;
  font-weight: 700;
  padding: 6px 17px 6px 16px;
  border-radius: 15px;
  border: 1.2px solid #d3dae6;
  box-shadow: 0 1px 4px #e5e8ef80;
  margin-left: 12px;
  margin-top: 4px;
  letter-spacing: 0.7px;
  vertical-align: middle;
}
.post-util-btns {
  margin-top: 12px;
  text-align: right;
}
.post-util-btns button {
  font-size: 1.07rem; border-radius: 10px; border: 1px solid #ffe2b8;
  background: #fffaee; color: #c98a2b; margin-left: 7px; padding: 5px 18px;
  font-weight: 700; transition: background .15s;
}
.post-util-btns button:hover { background: #ffe2b8; color: #fff; }
.post-meta {
  font-size: 0.99em; color: #a89772; margin: 16px 0 18px 2px; letter-spacing: -0.3px;
  display: flex; gap: 17px; flex-wrap: wrap;
}
.post-meta span { color: #b89560; font-weight: 500; }
.post-image-wrap {
  margin: 28px 0 20px 0; display: flex; flex-direction: column; gap: 16px;
  align-items: flex-start;
}
.post-image {
  max-width: 500px; width: 100%; border-radius: 15px; border: 2px solid #ffe1a9;
  background: #fffefc;
  box-shadow: 0 4px 22px #ffecb635;
}
.post-content {
  font-size: 1.23em; color: #443017; background: #fffaf4; border-radius: 14px;
  padding: 30px 23px; margin-bottom: 38px; min-height: 145px; line-height: 1.74;
  border: 1.3px solid #ffe8c5;
  word-break: break-all; white-space: pre-line;
}
.post-footer {
  border-top: 1.5px solid #ffefd3; padding-top: 19px;
  display: flex; gap: 38px; font-size: 1.13em; color: #e0a140;
  margin-bottom: 10px;
}
.post-like { margin-right: 16px; font-weight: 600; }
.post-reply { font-weight: 600; }

.comment-block {
  margin-top: 50px;
  background: #fffdfa;
  border-radius: 22px;
  box-shadow: 0 4px 22px #ffe9c547;
  border: 2px solid #ffecd3;
  padding: 34px 40px 28px 40px;
}
.comment-block h3 {
  color: #e19100;
  font-size: 1.22rem;
  font-weight: 900;
  margin-bottom: 18px;
  letter-spacing: -0.7px;
  display: flex;
  align-items: center;
  gap: 10px;
}
.comment-list {
  margin-top: 12px;
}
.comment-item {
  padding: 16px 4px 13px 4px;
  border-bottom: 1.3px solid #ffe7c7;
}
.comment-author {
  font-weight: 700;
  color: #ea9200;
  font-size: 1.08em;
}
.comment-content {
  margin-top: 3px;
  color: #5b4a36;
  font-size: 1.13em;
  line-height: 1.62;
}
.comment-date {
  font-size: 13px;
  color: #b59561;
  margin-top: 4px;
}
.comment-empty {
  color: #b5a285;
  text-align: center;
  padding: 25px 0 18px 0;
  font-size: 1.08em;
  font-weight: 500;
  letter-spacing: -0.5px;
}
.back-btn {
  display: block;
  margin: 38px auto 0 auto;
  padding: 10px 34px;
  background: linear-gradient(90deg,#ffb94a 0%,#ffa724 100%);
  color: #fff;
  border: none;
  border-radius: 12px;
  font-weight: bold;
  font-size: 1.05em;
  letter-spacing: -0.5px;
  box-shadow: 0 2px 10px 0 rgba(255,168,0,0.07);
  text-decoration: none;
  transition: background 0.18s, color 0.18s;
  cursor: pointer;
  width: auto;
  min-width: 96px;
  max-width: 230px;
  text-align: center;
}
.back-btn:hover {
  background: linear-gradient(90deg,#ffa724 10%,#ff8800 100%);
  color: #fff;
}
@media (max-width: 1100px) {
  .post-detail-wrap { max-width: 97vw; padding: 20px 5vw 20px 5vw; }
  .comment-block { padding: 18px 3vw 16px 3vw; }
  .post-image { max-width: 95vw; }
}
@media (max-width: 700px) {
  .post-detail-wrap { padding: 9px 0 18px 0; }
  .comment-block { padding: 10px 1vw 8px 1vw; }
  .back-btn { width: 98vw; padding: 12px 0; }
  .post-title-card { padding: 17px 4vw 13px 5vw; }
}

/* 모달 기본 스타일 */
#progressModal {
  display: none;
  position: fixed;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  background: white;
  padding: 30px 25px 20px;
  border: 1px solid #ccc;
  border-radius: 12px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.2);
  z-index: 9999;
  text-align: center;
  min-width: 300px;
  font-family: 'Segoe UI', sans-serif;
}

</style>
</head>
<body>
<div class="post-detail-wrap">
    <!-- 제목/카테고리/상단 버튼 -->
  <div class="post-title-card">
    <div class="post-title"><%= post.getPostTitle() %></div>
    <span class="post-category-badge"><%= post.getCategoryName() %></span>
  </div>
  <div class="post-util-btns">
    <button class="post-edit-btn">수정</button>
    <button class="post-del-btn">삭제</button>
  </div>
  <div class="post-meta">
    <span>작성자: <%= post.getNickname() %></span>
    <span>조회수: <%= post.getViewCnt() %></span>
    <span>작성일: <%= post.getFormatedCreateAt() %></span>
  </div>
  <!-- 이미지 -->
  <% if (pictureList != null && !pictureList.isEmpty()) { %>
    <div class="post-image-wrap">
      <% for (PictureAdminDTO pic : pictureList) { %>
        <img class="post-image"
             src="<%= request.getContextPath() %>/image/view?picOrder=<%= pic.getPicOrder() %>"
             alt="첨부이미지">
      <% } %>
    </div>
  <% } %>
  <!-- 본문 -->
  <div class="post-content"><%= post.getContent() %></div>
  <!-- 하단 좋아요/댓글수 -->
  <div class="post-footer">
    <span class="post-like"><i class="bi bi-heart-fill" style="color:#ff5e5e"></i> 좋아요 <%= post.getLikeCnt() != null ? post.getLikeCnt() : 0 %></span>
    <span class="post-reply">댓글 <%= post.getReplyCnt() != null ? post.getReplyCnt() : 0 %></span>
  </div>

  <!-- 댓글 영역 -->
  <div class="comment-block">
    <h3><i class="bi bi-chat-dots"></i> 댓글</h3>
    <div class="comment-list">
    <% if (replyList != null && !replyList.isEmpty()) { 
        for (ReplyDetailDTO reply : replyList) { %>
          <div class="comment-item">
              <div class="comment-author"><%= reply.getNickname() %></div>
              <div class="comment-content"><%= reply.getContent() %></div>
              <div class="comment-date"><%= reply.getFormatedCreateAt() %></div>
          </div>
    <%  }
       } else { %>
        <div class="comment-empty">등록된 댓글이 없습니다.</div>
    <% } %>
    </div>
  </div>
  <!-- 뒤로가기 -->
  <a href="#" class="back-btn"> 목록으로</a>
</div>

<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script>

$(document).ready(function () {
    $(".back-btn").on("click", function (e) {
        e.preventDefault();
        <% if(!isReport) { %>
        $("#content").load("/dongnesari/admin/postlist");
        <% } else {%>
        
        $("#content").load("/dongnesari/admin/facilityreportlist");
        <% } %>
    });
    // 수정/삭제 기능은 필요시 JS에서 추가
});
</script>
</body>
</html>
