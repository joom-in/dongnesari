<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>공지사항 수정</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
    <style>
      body {
        background: linear-gradient(145deg, #ffeac3 0%, #fff7ea 100%);
        font-family: 'Roboto', 'Apple SD Gothic Neo', 'Noto Sans KR', sans-serif;
        min-height: 100vh;
      }
      .notice-edit-container {
        max-width: 660px;
        margin: 48px auto 70px auto;
        background: #fff;
        border-radius: 28px;
        box-shadow: 0 4px 30px #ffe2b87e;
        padding: 46px 36px 38px 36px;
      }
      .notice-edit-title-bar {
        display: flex;
        align-items: center;
        gap: 12px;
        background: #fff8e2;
        border-radius: 18px 18px 0 0;
        border-bottom: 2px solid #ffe1a9;
        padding: 25px 30px 13px 28px;
        margin-bottom: 33px;
        box-shadow: 0 2px 12px #ffeac66c;
      }
      .notice-edit-title-bar h3 {
        color: #ff8800;
        font-weight: 900;
        font-size: 2.05rem;
        margin: 0;
        letter-spacing: -1.1px;
        text-shadow: 0 2px 0 #fff6e0;
        flex: 1;
      }
      .notice-edit-form label.form-label {
        color: #ff8800;
        font-weight: 600;
        font-size: 1.09em;
        margin-bottom: 7px;
      }
      .notice-edit-form .form-select,
      .notice-edit-form .form-control {
        border-radius: 11px;
        border: 1.4px solid #ffe8c5;
        font-size: 1.07em;
      }
      .notice-edit-form textarea.form-control {
        min-height: 200px;
        font-size: 1.09em;
        padding: 18px 13px;
        background: #fffaf4;
      }
      .notice-edit-form input[type="file"].form-control {
        background: #fffefa;
      }
      .notice-edit-form .form-check-label {
        color: #8e782f;
        font-weight: 500;
        font-size: 1.05em;
      }
      .notice-edit-form .form-check-input:checked {
        background-color: #ffa724;
        border-color: #ffa724;
      }
      /* 버튼 */
      .notice-edit-form .btn-primary {
        background: linear-gradient(90deg,#ffb94a 0%,#ffa724 100%);
        border: none;
        color: #fff !important;
        font-weight: 700;
        border-radius: 13px;
        font-size: 1.08em;
        padding: 8px 30px;
        box-shadow: 0 2px 10px 0 rgba(255,168,0,0.09);
        transition: background 0.15s;
      }
      .notice-edit-form .btn-primary:hover {
        background: linear-gradient(90deg,#ffa724 10%,#ff8800 100%);
        color: #fff !important;
      }
      .notice-edit-form .btn-outline-secondary {
        border-radius: 13px;
        padding: 8px 26px;
        font-size: 1.07em;
      }
      @media (max-width: 700px) {
        .notice-edit-container { padding: 7vw 2vw 4vw 2vw; }
        .notice-edit-title-bar { padding: 13px 2vw 10px 2vw;}
        .notice-edit-title-bar h3 { font-size: 1.17rem;}
      }
    </style>
</head>
<body>
<div class="notice-edit-container">
    <!-- 타이틀 바 -->
    <div class="notice-edit-title-bar">
      <i class="bi bi-pencil-square" style="font-size: 2rem; color:#ffa724"></i>
      <h3>공지사항 수정</h3>
    </div>

    <form id="noticeForm" class="notice-edit-form" method="post">
        <!-- 카테고리 선택 -->
        <div class="mb-3">
            <label class="form-label">카테고리</label>
            <select class="form-select" name="categoryId" required>
                <option value="">선택하세요</option>
                <c:forEach var="cat" items="${categoryList}">
                    <option value="${cat.categoryId}" 
                        <c:if test="${cat.categoryId == notice.categoryId}">selected</c:if>>
                        ${cat.categoryName}
                    </option>
                </c:forEach>
            </select>
        </div>
        <!-- 제목 -->
        <div class="mb-3">
            <label class="form-label">제목</label>
            <input type="text" class="form-control" name="noticeTitle" required 
                   value="${notice.noticeTitle}">
        </div>
        <!-- 내용 -->
        <div class="mb-3">
            <label class="form-label">내용</label>
            <textarea class="form-control" name="content" rows="6" required>${notice.content}</textarea>
        </div>
        <!-- 사용 여부 -->
        <div class="form-check mb-3">
            <input class="form-check-input" type="checkbox" name="isUsing" value="Y"
                   <c:if test="${notice.isUsing == 'Y'}">checked</c:if>>
            <label class="form-check-label">사용 여부</label>
        </div>
        <!-- 첨부파일 -->
        <div class="mb-3">
            <label class="form-label">첨부파일 <span style="color:#b7a573; font-size:0.95em;">(새로 업로드 시 기존 파일은 대체됩니다)</span></label>
            <input type="file" class="form-control" name="uploadFiles" multiple accept="image/*">
        </div>
        <!-- 숨겨진 정보 -->
        <input type="hidden" name="admId" value="${sessionScope.loginAdmin.admId}" />
        <input type="hidden" name="noticeId" value="${notice.noticeId}" />

        <!-- 버튼 -->
        <div class="mt-4 d-flex gap-2 justify-content-end">
          <button type="submit" class="btn btn-primary">수정</button>
          <button type="button" class="btn btn-outline-secondary" onclick="history.back();">취소</button>
        </div>
    </form>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
$(function () {
    $("#noticeForm").on("submit", function (e) {
        e.preventDefault();

        const formData = $(this).serialize();

        $.ajax({
            url: "${pageContext.request.contextPath}/admin/noticeupdate.do",
            method: "POST",
            data: formData,
            success: function (res) {
                if (res === "success") {
                    const noticeId = $("input[name='noticeId']").val();
                    alert("✅ 수정 성공!");
                    location.href = "${pageContext.request.contextPath}/admin/noticedetail?noticeId=" + noticeId;
                } else {
                    alert("❌ 수정 실패: " + res);
                }
            },
            error: function () {
                alert("⚠️ 서버 오류");
            }
        });
    });
});
</script>
</body>
</html>
