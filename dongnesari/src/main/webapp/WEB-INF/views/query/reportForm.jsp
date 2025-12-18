<%@ page contentType="text/html; charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>신고하기</title>
<link rel="icon" href="${pageContext.request.contextPath}/resources/images/default/동네사리.png" type="image/png">
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/jquery-serializejson@3.2.1/jquery.serializejson.min.js"></script>
<link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/reportForm.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/footer.css">

</head>

<body data-context="<%=request.getContextPath()%>"
data-board-name="${board.boardName}">

<jsp:include page="/WEB-INF/views/board/header.jsp" />

<div class="container">
<h2>신고하기</h2>
<form id="post-form">

<input type="hidden" value="${report_target.targetType}" name="targetType"> <%-- 신고 GET 요청에 따라 받아온 밸류 넣어야함 --%>
<input type="hidden" value="${report_target.targetInfo}" name="targetInfo"> <%-- 신고 GET 요청에 따라 받아온 밸류 넣어야함 --%>
<%-- 글이면 글제목, 댓글이면 댓글내용, 회원이면 닉네임 --%>

<h2>신고 대상 : 
<c:choose>
	<c:when test="${report_target.targetType == 'member'}">
		(회원)
	</c:when>
	<c:when test="${report_target.targetType == 'post'}">
		(글)
	</c:when>
	<c:when test="${report_target.targetType == 'reply'}">
		(댓글)
	</c:when>
	<c:otherwise>
		(불명)
	</c:otherwise>
</c:choose>
${report_target_plus}</h2>

<%-- 사진첨부 관련 --%>
<input type="hidden" id="picBundleId" name="picBundleId">
<div class="form-group">
    <label>증빙 자료 (선택)</label>
    <div id="parentPreviewArea"></div>
    <button type="button" onclick="openUploadPopup()">이미지 첨부</button>
</div>
<%-- 사진첨부 관련 --%>

<%-- 신고 내용 (글자 수 제한 추가) --%>
<div class="form-group required">
    <label for="reason">신고 내용</label>
    <textarea id="reason" name="reason" required maxlength="1000" 
              placeholder="신고하시는 이유를 구체적으로 작성해주세요. 허위 신고 시 제재를 받을 수 있습니다. (최소 6자 이상)"></textarea>
    <div class="char-count">
        <span id="current-length">0</span> / 1000자
    </div>
    <div class="error-message" id="reason-error"></div>
</div>

<%-- 개인정보 처리 동의 추가 --%>
<div class="form-group required">
    <label class="checkbox-label">
        <input type="checkbox" id="privacy-agree" name="privacyAgree" required>
        <span>개인정보 수집 및 이용에 동의합니다. <a href="#" class="privacy-link" onclick="showPrivacyModal(); return false;">자세히 보기</a></span>
    </label>
    <div class="error-message" id="privacy-error"></div>
</div>

<div class="button-group">
				<button type="button" id="cancel-btn">취소</button>
				<button type="button" id="report-btn">신고하기</button>
			</div>
</form>
</div>

<!-- 개인정보 처리방침 모달 -->
<div id="privacy-modal" style="display: none; position: fixed; top: 0; left: 0; width: 100%; height: 100%; background: rgba(0,0,0,0.5); z-index: 1000;">
    <div style="position: absolute; top: 50%; left: 50%; transform: translate(-50%, -50%); background: white; padding: 30px; border-radius: 8px; max-width: 500px; width: 90%;">
        <h3 style="margin-bottom: 20px;">개인정보 수집 및 이용 안내</h3>
        <div style="margin-bottom: 20px; line-height: 1.6; font-size: 14px;">
            <p><strong>수집 목적:</strong> 신고 접수 및 처리</p>
            <p><strong>수집 항목:</strong> 신고 내용, 첨부 파일</p>
            <p><strong>보유 기간:</strong> 신고 처리 완료 후 30일</p>
            <p><strong>처리 근거:</strong> 정보통신망법, 개인정보보호법</p>
            <p style="color: #6c757d; font-size: 12px; margin-top: 10px;">
                위 내용에 동의하지 않으실 경우 신고 접수가 제한될 수 있습니다.
            </p>
        </div>
        <button onclick="closePrivacyModal()" style="background: #007bff; color: white; border: none; padding: 8px 16px; border-radius: 4px; cursor: pointer;">확인</button>
	</div>
</div>


<!-- footer -->
  <%@ include file="/WEB-INF/views/common/footer.jsp" %>


<script>

// 신고 작성 요청 관련 JS
const contextPath = $('body').data('context');

// ===== 새로 추가된 기능들 =====

// 1. 글자 수 카운터
document.getElementById('reason').addEventListener('input', function() {
    const currentLength = this.value.length;
    const charCountElement = document.querySelector('.char-count');
    const currentLengthSpan = document.getElementById('current-length');
    
    currentLengthSpan.textContent = currentLength;
    
    // 글자 수에 따른 색상 변경
    if (currentLength > 900) {
        charCountElement.className = 'char-count danger';
    } else if (currentLength > 800) {
        charCountElement.className = 'char-count warning';
    } else {
        charCountElement.className = 'char-count';
    }
    
    // 최대 글자 수 제한
    if (currentLength > 1000) {
        this.value = this.value.substring(0, 1000);
        currentLengthSpan.textContent = 1000;
    }
});

// 2. 폼 유효성 검사
const validateForm = () => {
    let isValid = true;
    
    // 신고 내용 검사
    const reason = document.getElementById('reason').value.trim();
    const reasonError = document.getElementById('reason-error');
    
    if (reason.length < 5) {
        reasonError.textContent = '신고 내용을 5자 이상 입력해주세요.';
        reasonError.style.display = 'block';
        isValid = false;
    } else {
        reasonError.style.display = 'none';
    }
    
    // 개인정보 동의 검사
    const privacyAgree = document.getElementById('privacy-agree').checked;
    const privacyError = document.getElementById('privacy-error');
    
    if (!privacyAgree) {
        privacyError.textContent = '개인정보 처리 동의가 필요합니다.';
        privacyError.style.display = 'block';
        isValid = false;
    } else {
        privacyError.style.display = 'none';
    }
    
    return isValid;
};

// 3. 개인정보 처리방침 모달
function showPrivacyModal() {
    document.getElementById('privacy-modal').style.display = 'block';
}

function closePrivacyModal() {
    document.getElementById('privacy-modal').style.display = 'none';
}

// ESC 키로 모달 닫기
document.addEventListener('keydown', function(e) {
    if (e.key === 'Escape') {
        closePrivacyModal();
    }
});

// 4. 개선된 신고 제출 함수
const reportWrite = () => {
    // 폼 유효성 검사
    if (!validateForm()) {
        return;
    }
    
    const button = document.getElementById('report-btn');
    const originalText = button.textContent;
    
    // 로딩 상태 표시
    button.disabled = true;
    button.textContent = '처리중...';
    
    $.ajax({
        url: contextPath + '/query/report/write',
        method: 'POST',
        contentType: 'application/json',
        data: JSON.stringify($('#post-form').serializeJSON()),
        dataType: 'json',
        success: function(response) {
            if (response.status === 'ok') {
                alert('신고가 접수되었습니다.\n검토 후 조치하겠습니다.');
                window.location.href = '${redirect_url}';
            } else {
                alert('서버에 오류가 발생하여 신고가 실패하였습니다.');
            }
        },
        error: function(error) {
            console.error('AJAX 에러(아마도 응답없음)', error);
            alert('신고 접수 중 오류가 발생했습니다. 잠시 후 다시 시도해주세요.');
        },
        complete: function() {
            // 로딩 상태 해제
            button.disabled = false;
            button.textContent = originalText;
        }
    });
};

//전송 버튼 클릭시
$('#report-btn').on('click', reportWrite);

//파일 첨부 관련 JS
function openUploadPopup() {
    window.open(
        contextPath + '/file/form',
        'uploadPopup',
        'width=500,height=400,resizable=no,scrollbars=no'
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
            img.style.width = "120px";
            img.style.height = "120px";
            img.style.objectFit = "cover";
            img.style.margin = "5px";
            img.style.border = "1px solid #ccc";
            img.style.borderRadius = "4px";
            previewArea.appendChild(img);
        });
    })
    .catch(err => {
        console.error(err);
        alert("이미지 미리보기 로드 실패: " + err.message);
    });
}
// 파일 첨부 관련 JS 끝

// 취소 버튼 클릭 이벤트
document.getElementById('cancel-btn').addEventListener('click', function() {
    // 내용이 있는지 확인
    const reason = document.getElementById('reason').value.trim();
    const hasFiles = document.getElementById('picBundleId').value;
    
    if (reason.length > 0 || hasFiles) {
        // 내용이 있으면 확인 창 표시
        if (confirm('작성 중인 내용이 있습니다. 정말 취소하시겠습니까?')) {
            closeWindow();
        }
    } else {
        // 내용이 없으면 바로 닫기
        closeWindow();
    }
});

// 창 닫기 함수
function closeWindow() {
    // 팝업 윈도우인지 확인
    if (window.opener) {
        window.close(); // 팝업이면 닫기
    } else {
        history.back(); // 일반 페이지면 뒤로 가기
    }
}

// ESC 키로도 취소 가능하도록
document.addEventListener('keydown', function(e) {
    if (e.key === 'Escape') {
        // 모달이 열려있으면 모달만 닫기
        if (document.getElementById('privacy-modal').style.display === 'block') {
            closePrivacyModal();
        } else {
            // 모달이 없으면 취소 버튼과 같은 동작
            document.getElementById('cancel-btn').click();
        }
    }
});


</script>

</body>



</html>