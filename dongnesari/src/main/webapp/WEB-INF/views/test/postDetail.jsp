<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page session="true"%>
<html>
<head>
<meta charset="UTF-8">
<title>${post.postTitle}</title> <%-- 게시글 제목으로 타이틀 설정 --%>

<%-- Bootstrap CDN --%>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.6/dist/css/bootstrap.min.css" rel="stylesheet">
<%-- Font Awesome for heart icons and comment icons --%>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css"> 

<style>
/* 기본적인 스타일 */
body { background-color: #f8f9fa; font-family: Arial, sans-serif; }
.container { max-width: 800px; margin-top: 30px; background-color: #fff; padding: 30px; border-radius: 8px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }
h1.post-title { font-size: 2.2em; margin-bottom: 20px; color: #333; }
.post-meta { font-size: 0.9em; color: #666; border-bottom: 1px solid #eee; padding-bottom: 10px; margin-bottom: 20px; }
.post-content { line-height: 1.8; color: #444; margin-bottom: 30px; }
.like-section { text-align: center; margin-top: 30px; padding-top: 20px; border-top: 1px solid #eee; }
.like-btn {
    padding: 10px 20px;
    font-size: 1.1em;
    cursor: pointer;
    border: 1px solid #ddd;
    border-radius: 5px;
    background-color: #f0f0f0;
    transition: background-color 0.3s ease;
}
.like-btn:hover {
    background-color: #e0e0e0;
}
.like-count {
    font-size: 1.2em;
    font-weight: bold;
    color: #007bff;
    margin-left: 10px;
}

/* 댓글 섹션 스타일 */
.reply-section {
    margin-top: 40px;
    padding-top: 20px;
    border-top: 1px solid #eee;
}
.reply-list {
    list-style: none;
    padding: 0;
}
.reply-item {
    background-color: #f0f0f0;
    border: 1px solid #e9ecef;
    border-radius: 5px;
    padding: 15px;
    margin-bottom: 10px;
}
.reply-meta {
    font-size: 0.85em;
    color: #777;
    margin-bottom: 5px;
}
.reply-author {
    font-weight: bold;
    color: #555;
    margin-right: 10px;
}
.reply-content {
    font-size: 0.95em;
    color: #333;
    line-height: 1.5;
}
.reply-form-area {
    margin-top: 20px;
    padding: 15px;
    background-color: #e9ecef;
    border-radius: 5px;
}
</style>
</head>
<body>

<%-- 디버그 헤더 포함 (기존 헤더) --%>
<jsp:include page="/WEB-INF/views/common/debugheader.jsp" />

<div class="container">
    <h1 class="post-title">${post.postTitle}</h1> <%-- 게시글 제목 --%>
    <div class="post-meta">
        작성자: <a href="<%=request.getContextPath()%>/member/profile?nickname=${post.nickname}">${post.nickname}</a> | 
        작성일: ${post.createAt} | 
        조회수: ${post.viewCount}
        <!-- 신고버튼 -->
        <span class="float-end">
        	<button class="btn btn-outline-danger btn-sm report-btn">🚨</button>
        </span>
    </div>
    <div class="post-content">
        <p>${post.content}</p> <%-- 게시글 내용 --%>
        <c:if test="${not empty post.picDir}">
            <img src="<%=request.getContextPath()%>/resources/images/post_images/${post.picDir}" alt="게시글 이미지" class="img-fluid mt-3">
        </c:if>
    </div>

    <div class="like-section">
        <button id="likeBtn" class="like-btn" 
                data-login="<c:out value="${not empty sessionScope.login_data ? 'true' : 'false'}" />">
            <c:choose>
                <c:when test="${post.isLiked == true}">❤️ 좋아요 취소</c:when> 
                <c:otherwise>🤍 좋아요</c:otherwise>
            </c:choose>
        </button>
        <span id="likeCount" class="like-count">${post.likeCount}</span> 
        <input type="hidden" id="postId" value="${post.postId}"> 
    </div>

    <%-- 댓글 섹션 시작 --%>
    <div class="reply-section">
        <h3>댓글 <span id="replyCount">${post.replyCount}</span>개</h3> <%-- 댓글 수 표시 --%>
        
        <%-- 댓글 목록 --%>
        <ul id="replyList" class="reply-list">
            <%-- 댓글 아이템은 JavaScript로 동적으로 로드됩니다 --%>
            <li class="text-center text-muted" id="initialLoadingMessage">댓글을 불러오는 중...</li>
        </ul>

        <%-- 댓글 작성 폼 --%>
        <div class="reply-form-area">
            <h4>댓글 작성</h4>
            <c:choose>
                <c:when test="${not empty sessionScope.login_data}">
                    <textarea id="replyContent" class="form-control" rows="3" placeholder="댓글을 입력하세요"></textarea>
                    <button id="submitReplyBtn" class="btn btn-primary mt-2">댓글 등록</button>
                    <div id="replyMessage" class="mt-2"></div>
                </c:when>
                <c:otherwise>
                    <div class="alert alert-info text-center">
                        댓글을 작성하려면 <a href="<%=request.getContextPath()%>/member/login?returnUrl=<%=request.getRequestURI()%>">로그인</a>이 필요합니다.
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
    <%-- 댓글 섹션 끝 --%>
</div>

<%-- jQuery CDN --%>
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>

<script>
// 좋아요 기능 JavaScript (기존 코드)
window.addEventListener("DOMContentLoaded", function () {
    const contextPath = "<%= request.getContextPath() %>";
    const postId = document.getElementById("postId") ? document.getElementById("postId").value : null;

    // --- 좋아요 기능 ---
    const likeBtn = document.getElementById("likeBtn");
    const likeCountSpan = document.getElementById("likeCount");

    if (likeBtn && likeCountSpan && postId) {
        const isLoggedIn = likeBtn.dataset.login === "true";

        likeBtn.addEventListener("click", function () {
            if (!isLoggedIn) {
                alert("로그인이 필요합니다.");
                setTimeout(() => {
                    const returnUrl = window.location.pathname + window.location.search;
                    window.location.href = contextPath + "/member/login?returnUrl=" + encodeURIComponent(returnUrl);
                }, 100);
                return;
            }

            fetch(contextPath + "/post/like.do", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ postId: postId })
            })
            .then(res => res.json())
            .then(data => {
                if (data.status === "ok") {
                    likeBtn.innerHTML = data.liked ? "❤️ 좋아요 취소" : "🤍 좋아요";
                    likeCountSpan.innerText = data.count;
                } else {
                    alert("좋아요 처리 중 오류가 발생했습니다: " + (data.message || "알 수 없는 오류"));
                }
            })
            .catch(err => {
                console.error("좋아요 요청 실패:", err);
                alert("네트워크 오류가 발생했습니다.");
            });
        });
    } else {
        console.warn("좋아요 기능에 필요한 DOM 요소가 완전히 로드되지 않았습니다.");
    }

    // --- 댓글 기능 ---
    const replyList = document.getElementById("replyList");
    const replyContentTextarea = document.getElementById("replyContent");
    const submitReplyBtn = document.getElementById("submitReplyBtn");
    const replyMessageDiv = document.getElementById("replyMessage");
    const replyCountSpan = document.getElementById("replyCount");
    const initialLoadingMessage = document.getElementById("initialLoadingMessage");

    // 댓글 목록 렌더링 함수
    function renderReplies(replies) {
        replyList.innerHTML = ''; // 기존 목록 초기화
        if (replies && replies.length > 0) {
            replies.forEach(reply => {
                const replyItem = document.createElement('li');
                replyItem.className = 'reply-item';
                replyItem.innerHTML = `
                    <div class="reply-meta">
                        <span class="reply-author">${reply.nickname}</span>
                        <span>${reply.createdAt}</span>
                    </div>
                    <div class="reply-content">${reply.content}</div>
                `;
                replyList.appendChild(replyItem);
            });
        } else {
            replyList.innerHTML = '<li class="text-center text-muted">아직 댓글이 없습니다.</li>';
        }
        // 댓글 수 업데이트
        if (replyCountSpan) {
            replyCountSpan.innerText = replies ? replies.length : 0;
        }
    }

    // 댓글 불러오기 함수
    function loadReplies() {
        if (!postId) {
            replyList.innerHTML = '<li class="text-center text-danger">게시글 ID가 없어 댓글을 불러올 수 없습니다.</li>';
            return;
        }
        
        if(initialLoadingMessage) initialLoadingMessage.style.display = 'block'; // 로딩 메시지 다시 표시

        fetch(contextPath + "/reply/list.do?postId=" + postId, {
            method: 'GET',
            headers: { 'Accept': 'application/json' }
        })
        .then(res => {
            if (!res.ok) {
                throw new Error('HTTP error ' + res.status);
            }
            return res.json();
        })
        .then(data => {
            if (data.status === 'ok') {
                renderReplies(data.replies); // 'replies' 필드에 댓글 목록이 있다고 가정
            } else {
                replyList.innerHTML = '<li class="text-center text-danger">댓글을 불러오지 못했습니다: ' + (data.message || '오류') + '</li>';
                console.error('Failed to load replies:', data);
            }
        })
        .catch(err => {
            replyList.innerHTML = '<li class="text-center text-danger">네트워크 오류로 댓글을 불러올 수 없습니다.</li>';
            console.error('Load replies request failed:', err);
        })
        .finally(() => {
            if(initialLoadingMessage) initialLoadingMessage.style.display = 'none'; // 로딩 메시지 숨김
        });
    }

    // 댓글 등록 버튼 클릭 이벤트
    if (submitReplyBtn && replyContentTextarea && postId) {
        submitReplyBtn.addEventListener("click", function () {
            const replyContent = replyContentTextarea.value.trim();
            if (replyContent.length === 0) {
                if(replyMessageDiv) replyMessageDiv.innerText = "댓글 내용을 입력해주세요.";
                replyMessageDiv.style.color = 'red';
                return;
            }

            // 로그인 여부는 HTML에서 이미 처리 (submitReplyBtn이 보이면 로그인된 상태)

            fetch(contextPath + "/reply/add.do", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({
                    postId: postId,
                    content: replyContent
                    // memId, nickname은 서버 세션에서 가져와야 함 (클라이언트에서 보내지 않음)
                })
            })
            .then(res => res.json())
            .then(data => {
                if (data.status === "ok") {
                    if(replyMessageDiv) replyMessageDiv.innerText = "댓글이 성공적으로 등록되었습니다.";
                    replyMessageDiv.style.color = 'green';
                    replyContentTextarea.value = ''; // 폼 비우기
                    loadReplies(); // 댓글 목록 새로고침
                } else {
                    if(replyMessageDiv) replyMessageDiv.innerText = "댓글 등록 실패: " + (data.message || "오류");
                    replyMessageDiv.style.color = 'red';
                }
            })
            .catch(err => {
                console.error("댓글 등록 요청 실패:", err);
                if(replyMessageDiv) replyMessageDiv.innerText = "네트워크 오류로 댓글 등록에 실패했습니다.";
                replyMessageDiv.style.color = 'red';
            });
        });
    }

    // 페이지 로드 시 댓글 불러오기
    if (postId) {
        loadReplies();
    }
});
</script>

</body>
</html>