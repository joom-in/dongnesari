<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>공지사항 작성</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
    
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/jquery-serializejson@3.2.1/jquery.serializejson.min.js"></script>
    
    <style>
      body {
        background: linear-gradient(145deg, #ffeac3 0%, #fff7ea 100%);
        font-family: 'Roboto', 'Apple SD Gothic Neo', 'Noto Sans KR', sans-serif;
        min-height: 100vh;
      }
      .notice-write-container {
        max-width: 660px;
        margin: 48px auto 70px auto;
        background: #fff;
        border-radius: 28px;
        box-shadow: 0 4px 30px #ffe2b87e;
        padding: 46px 36px 38px 36px;
      }
      .notice-write-title-bar {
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
      .notice-write-title-bar h3 {
        color: #ff8800;
        font-weight: 900;
        font-size: 2.05rem;
        margin: 0;
        letter-spacing: -1.1px;
        text-shadow: 0 2px 0 #fff6e0;
        flex: 1;
      }
      .notice-write-form label.form-label {
        color: #ff8800;
        font-weight: 600;
        font-size: 1.09em;
        margin-bottom: 7px;
      }
      .notice-write-form .form-select,
      .notice-write-form .form-control {
        border-radius: 11px;
        border: 1.4px solid #ffe8c5;
        font-size: 1.07em;
      }
      .notice-write-form textarea.form-control {
        min-height: 200px;
        font-size: 1.09em;
        padding: 18px 13px;
        background: #fffaf4;
      }
      .notice-write-form input[type="file"].form-control {
        background: #fffefa;
      }
      .notice-write-form .form-check-label {
        color: #8e782f;
        font-weight: 500;
        font-size: 1.05em;
      }
      .notice-write-form .form-check-input:checked {
        background-color: #ffa724;
        border-color: #ffa724;
      }
      /* 버튼 */
      .notice-write-form .btn-primary {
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
      .notice-write-form .btn-primary:hover {
        background: linear-gradient(90deg,#ffa724 10%,#ff8800 100%);
        color: #fff !important;
      }
      .notice-write-form .btn-secondary {
        border-radius: 13px;
        padding: 8px 26px;
        font-size: 1.07em;
        background: #eee;
        color: #666;
        border: none;
        transition: background 0.15s, color 0.15s;
      }
      .notice-write-form .btn-secondary:hover {
        background: #f7e6c3;
        color: #ff8800;
      }
      @media (max-width: 700px) {
        .notice-write-container { padding: 7vw 2vw 4vw 2vw; }
        .notice-write-title-bar { padding: 13px 2vw 10px 2vw;}
        .notice-write-title-bar h3 { font-size: 1.17rem;}
      }
      
/* 이미지 첨부 버튼 */
.upload-btn {
    background: #6c757d;
    color: white;
    border: none;
    padding: 8px 16px;
    border-radius: 6px;
    font-size: 13px;
    cursor: pointer;
    transition: all 0.2s ease;
    width: auto;
    display: inline-block;
}

.upload-btn:hover {
    background: #5a6268;
    transform: translateY(-1px);
}

/* 이미지 미리보기 영역 */
#parentPreviewArea {
    margin-top: 15px;
    padding: 15px;
    border: 2px dashed #dee2e6;
    border-radius: 8px;
    text-align: center;
    min-height: 60px;
    background: #fff;
}

#parentPreviewArea:empty::before {
    content: "첨부된 이미지가 여기에 표시됩니다";
    color: #6c757d;
    font-size: 13px;
}

#parentPreviewArea img {
    width: 100px;
    height: 100px;
    object-fit: cover;
    margin: 5px;
    border: 1px solid #dee2e6;
    border-radius: 6px;
    transition: transform 0.2s ease;
}

#parentPreviewArea img:hover {
    transform: scale(1.05);
}
    </style>
</head>
<body>
<div class="notice-write-container">
    <!-- 타이틀 바 -->
    <div class="notice-write-title-bar">
      <i class="bi bi-megaphone-fill text-danger" style="font-size: 2rem;"></i>
      <h3>공지사항 작성</h3>
    </div>
    <form id="noticeForm" class="notice-write-form" method="post" enctype="multipart/form-data" action="${pageContext.request.contextPath}/admin/noticewrite.do">
        <!-- 카테고리 선택 -->
        <div class="mb-3">
            <label class="form-label">카테고리</label>
            <select class="form-select" name="genBoardId" required>
                <option value="">공지를 등록할 게시판을 선택하세요</option>
                <option value="21">시설물 신고</option>
                <option value="41">중고거래</option>
                <option value="23">동네생활</option>
                <option value="24">소식</option>
                <option value="1">관리자 내부 공지</option>
            </select>
        </div>
        <!-- 제목 -->
        <div class="mb-3">
            <label class="form-label">제목</label>
            <input type="text" class="form-control" name="noticeTitle" required>
        </div>
        <!-- 내용 -->
        <div class="mb-3">
            <label class="form-label">내용</label>
            <textarea class="form-control" name="content" rows="6" required></textarea>
        </div>
        <!-- 사용 여부 -->
        <div class="form-check mb-3">
            <input class="form-check-input" type="checkbox" name="isUsing" value="Y" checked>
            <label class="form-check-label">사용 여부</label>
        </div>
        <!-- 첨부파일 -->
        <div class="mb-3 image-section">
            <label class="form-label">사진 첨부 <span style="color:#b7a573; font-size:0.95em;">(여러장 선택 가능)</span></label>
            <button type="button" class="upload-btn" onclick="openUploadPopup()">
                <i class="fas fa-upload"></i> 이미지 선택
            </button>
            
            <!-- 부모 창에 숨겨진 picBundleId input -->
            <input type="hidden" id="picBundleId" name="picBundleId">
            
            <!-- 미리보기 이미지가 들어갈 곳 -->
            <div id="parentPreviewArea"></div>
        </div>
        
        <input type="hidden" name="admId" value="${sessionScope.loginAdmin.admId}" />
        <!-- 버튼 -->
        <div class="mt-4 d-flex gap-2 justify-content-end">
          <button type="submit" class="btn btn-primary">등록</button>
          <a href="${pageContext.request.contextPath}/admin/noticelist" class="btn btn-secondary">목록</a>
        </div>
    </form>
</div>


<script>

const contextPath = '<%=request.getContextPath()%>';

$(function () {
    $("#noticeForm").on("submit", function (e) {
        e.preventDefault();

        const formData = $('#noticeForm').serializeJSON();

        $.ajax({
            url: "<%=request.getContextPath()%>/admin/noticewrite.do",
            method: "POST",
            contentType: 'application/json',
            data: JSON.stringify(formData),
            success: function (res) {
                if (res.status === "ok") {
                    alert("📢 공지가 등록되었습니다.");
                    location.href = "${pageContext.request.contextPath}/admin/main?view=noticelist";
                } else {
                    alert("❌ 등록 실패");
                }
            },
            error: function () {
                alert("서버 오류 발생");
            }
        });
    });
});

//이미지 업로드 팝업
function openUploadPopup() {
    window.open(
        contextPath + '/file/form',
        'uploadPopup',
        'width=500,height=460,resizable=no,scrollbars=no'
    );
}

// 부모 창에서 picBundleId를 받아온 뒤 호출
function onUploadComplete(picBundleId) {
    document.getElementById("picBundleId").value = picBundleId;

    fetch("/dongnesari/file/list?picBundleId=" + encodeURIComponent(picBundleId))
        .then(resp => {
            if (!resp.ok) throw new Error("이미지 목록 요청 실패");
            return resp.json();
        })
        .then(data => {
            const previewArea = document.getElementById("parentPreviewArea");
            previewArea.innerHTML = ""; // 기존 이미지 초기화

            data.imageUrls.forEach(url => {
                const img = document.createElement("img");
                img.src = url;
                img.alt = "업로드된 이미지";
                previewArea.appendChild(img);
            });
        })
        .catch(err => {
            console.error(err);
        });
}

// 파일 첨부 관련 JS 끝

</script>
</body>
</html>
