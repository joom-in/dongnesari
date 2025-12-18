<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="post" value="${admin_report_detail.postDetailDTO}" />
<c:set var="report" value="${admin_report_detail.reportDetailDTO}" />
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>📄 신고 내용 확인</title>
<link href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&display=swap" rel="stylesheet">
<script src="https://dapi.kakao.com/v2/maps/sdk.js?appkey=557be24f9d362c9494a3e009125955af&autoload=false&libraries=services"></script>

<style>
    body {
        font-family: 'Roboto', sans-serif;
        background-color: #eef2f7;
    }
    .container {
        max-width: 1100px;
        margin: 0 auto;
    }
    h2 {
        color: #2c3e50;
        font-size: 32px;
        margin-bottom: 30px;
        border-left: 8px solid #3498db;
        padding-left: 16px;
    }
    .card {
        background-color: #fff;
        border-radius: 12px;
        box-shadow: 0 8px 24px rgba(0, 0, 0, 0.1);
        padding: 32px;
        margin-bottom: 40px;
    }
    .info-row {
        display: flex;
        margin-bottom: 20px;
        align-items: flex-start;
    }
    .info-label {
        flex: 0 0 140px;
        font-weight: bold;
        color: #34495e;
        padding-top: 6px;
    }
    .info-value {
        flex: 1;
        color: #555;
        word-break: break-word;
    }
    .info-content {
        white-space: pre-wrap;
        background-color: #fafafa;
        padding: 16px;
        border-radius: 6px;
        line-height: 1.6;
        min-height: 300px;
        max-height: 500px;
        overflow-y: auto;
    }
    .back-btn {
        display: inline-block;
        margin-top: 30px;
        padding: 10px 24px;
        background-color: #3498db;
        color: white;
        border: none;
        border-radius: 6px;
        text-decoration: none;
        font-weight: bold;
        transition: background-color 0.2s ease;
        cursor: pointer;
    }
    .back-btn:hover {
        background-color: #2980b9;
    }
    .comment-section {
        background-color: #fff;
        border-radius: 12px;
        padding: 24px 32px;
        box-shadow: 0 6px 20px rgba(0,0,0,0.08);
    }
    .comment-section h3 {
        margin-bottom: 20px;
        font-size: 20px;
        color: #2c3e50;
    }
    .comment-input {
        width: 100%;
        height: 100px;
        padding: 12px;
        font-size: 14px;
        border: 1px solid #ccc;
        border-radius: 6px;
        resize: vertical;
        margin-bottom: 16px;
    }
    .comment-btn {
        float: right;
        padding: 8px 16px;
        background-color: #2ecc71;
        color: white;
        border: none;
        border-radius: 6px;
        font-weight: bold;
        cursor: pointer;
    }
    .comment-btn:hover {
        background-color: #27ae60;
    }
    .comment-list {
        margin-top: 40px;
    }
    .comment-item {
        padding: 12px;
        border-bottom: 1px solid #eee;
    }
    .comment-author {
        font-weight: bold;
        color: #2c3e50;
    }
    .comment-content {
        margin-top: 4px;
        color: #555;
    }
</style>
</head>
<body>
<div class="container">
    <h2>📄 게시글 상세 보기</h2>
    <div class="card">
        <div class="info-row"><div class="info-label">글번호</div><div class="info-value">${post.postId}</div></div>
        <div class="info-row"><div class="info-label">제목</div><div class="info-value">${post.postTitle}</div></div>
        <div class="info-row"><div class="info-label">작성자</div><div class="info-value">${post.nickname}</div></div>
        <div class="info-row"><div class="info-label">작성일</div><div class="info-value">${post.createAt}</div></div>

		
        <div class="info-row">
		    <div class="info-label">이미지 첨부</div>
		    <div class="info-value">
		        
		        <ul style="padding-left: 20px;">
		            
		            <li style="margin-bottom: 10px;">
		                <div>
		                    <img src="<%= request.getContextPath() %>/image/view?picOrder="
		                         alt="첨부 이미지"
		                         style="max-width: 300px; max-height: 300px;">
		                </div>
		            </li>
		        </ul>
		        
		    </div>
		</div>

		
		
		<!-- 지도 -->
        <div class="info-row">
            <div class="info-label">지도</div>
            <div class="info-value">
                <div id="postMap" style="width:100%; height:400px;"></div>
            </div>
        </div>

        <div class="info-row">
            <div class="info-label">내용</div>
            <div class="info-value info-content">${post.content }</div>
        </div>
    </div>

		<div class="comment-section">
	    <h3>💬 댓글</h3>
		
		    <div class="comment-list" style="clear: both;">
		        
		            <div class="comment-item">
		                <div class="comment-author"></div>
		                <div class="comment-content"></div>
		                <div class="comment-date" style="font-size: 12px; color: #888;"></div>
		            </div>
		            <div style="color: #777;">등록된 댓글이 없습니다.</div>
		    </div>
		</div>


    <a href="#" class="back-btn">목록으로</a>


</div>


</body>
</html>