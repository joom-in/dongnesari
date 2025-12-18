<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}" />

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>${board_page.generalBoardDTO.boardName} 게시판</title>
<link rel="icon" href="${pageContext.request.contextPath}/resources/images/default/동네사리.png" type="image/png">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/footer.css">
<link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/header.css">
<link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/reportBoardPage.css">
</head>
<body>

<jsp:include page="/WEB-INF/views/board/header.jsp" />

<!-- 메인 컨테이너 -->
<div class="container">
    <!-- 게시판 헤더 -->
    <div class="board-header">
        <h2> ${board_page.generalBoardDTO.boardName}</h2>
        <div class="subtitle">시설물 고장 및 불편사항을 신고해주세요. 접수된 신고는 신속히 처리됩니다.</div>
    </div>

    <!-- 액션 영역 -->
    <div class="action-area">
        <div class="board-stats">
            총 <strong>${board_page.paginationDTO.totalCount}</strong>건의 신고가 접수되었습니다.
        </div>
        <form action="/dongnesari/board/write" method="GET" style="margin: 0;">
            <input type="hidden" name="board_name" value="${board_page.generalBoardDTO.boardName}">
            <button type="submit" class="write-button">신고 접수</button>
        </form>
    </div>

    <!-- 테이블 컨테이너 -->
    <div class="table-container">
        <table class="table">
            <thead>
                <tr>
                    <th>신고 제목</th>
                    <th>신고자</th>
                    <th>분류</th>
                    <th>접수일</th>
                    <th>조회</th>
                    <th>댓글</th>
                    <th>공감</th>
                    <th>처리상태</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="post" items="${board_page.postList}">
                    <tr class="
                        <c:choose>
                            <c:when test='${post.progress == "UNREAD"}'>status-unread-row</c:when>
                            <c:when test='${post.progress == "DOING"}'>status-doing-row</c:when>
                            <c:when test='${post.progress == "DONE"}'>status-done-row</c:when>
                        </c:choose>
                        <c:if test='${post.viewCnt > 100}'>urgent</c:if> <!-- 조회수 100 넘으면 빨간효과 줌 -->
                    ">
                        <td>
                            <a href="/dongnesari/board/detail?post_id=${post.postId}">
                                <c:if test="${post.postStat == 'HIDE'}">
                                    <span class="private-label">비공개</span>
                                </c:if>
                                <c:out value="${post.postTitle}" />
                            </a>
                        </td>
                        <td>
                            <c:choose>
                                <c:when test="${not empty post.nickname}">${post.nickname}</c:when>
                                <c:otherwise>${post.memId}</c:otherwise>
                            </c:choose>
                        </td>
                        <td>${post.categoryName}</td>
                        <td>${post.formatedCreateAt}</td>
                        <td>${post.viewCnt}</td>
                        <td>${post.replyCnt}</td>
                        <td>${post.likeCnt}</td>
                        <td>
                            <span class="status-badge 
                                <c:choose>
                                    <c:when test='${post.progress == "UNREAD"}'>status-unread</c:when>
                                    <c:when test='${post.progress == "TRANSFER"}'>status-transfer</c:when>
                                    <c:when test='${post.progress == "DONE"}'>status-done</c:when>
                                    <c:when test='${post.progress == "REJECT"}'>status-reject</c:when>
                                    <c:otherwise>status-unknown</c:otherwise>
                                </c:choose>
                            ">
                                <c:choose>
                                    <c:when test='${post.progress == "UNREAD"}'>미처리</c:when>
                                    <c:when test='${post.progress == "TRANSFER"}'>처리중</c:when>
                                    <c:when test='${post.progress == "DONE"}'>처리완료</c:when>
                                    <c:when test='${post.progress == "REJECT"}'>반려됨</c:when>
                                    <c:otherwise>알 수 없음</c:otherwise>
                                </c:choose>
                            </span>
                        </td>
                    </tr>
                </c:forEach>
                
                <!-- 게시글이 없을 때 -->
                <c:if test="${empty board_page.postList}">
                    <tr>
                        <td colspan="8" class="empty-message">
                            접수된 신고가 없습니다.<br>
                            시설물 고장이나 불편사항이 있으시면 언제든 신고해주세요.
                        </td>
                    </tr>
                </c:if>
            </tbody>
        </table>
    </div>
    
    <!-- 페이지네이션 영역 -->
            <c:if test="${board_page.paginationDTO.totalPages > 1}">
                <div class="pagination-container">
                    <ul class="pagination">
                        <!-- 이전 페이지 -->
                        <c:if test="${board_page.paginationDTO.hasPrev}">
                            <li>
                                <a href="${contextPath}/board/list?board_name=${board_page.generalBoardDTO.boardName}&category_name=${board_page.currentCategoryName}&page=${board_page.paginationDTO.currentPage - 1}">
                                    &laquo; 이전
                                </a>
                            </li>
                        </c:if>

                        <!-- 페이지 번호 목록 -->
                        <c:forEach var="i" begin="1" end="${board_page.paginationDTO.totalPages}">
                            <li class="${i == board_page.paginationDTO.currentPage ? 'active' : ''}">
                                <a href="${contextPath}/board/list?board_name=${board_page.generalBoardDTO.boardName}&category_name=${board_page.currentCategoryName}&page=${i}">
                                    ${i}
                                </a>
                            </li>
                        </c:forEach>

                        <!-- 다음 페이지 -->
                        <c:if test="${board_page.paginationDTO.hasNext}">
                            <li>
                                <a href="${contextPath}/board/list?board_name=${board_page.generalBoardDTO.boardName}&category_name=${board_page.currentCategoryName}&page=${board_page.paginationDTO.currentPage + 1}">
                                    다음 &raquo;
                                </a>
                            </li>
                        </c:if>
                    </ul>
                </div>
            </c:if>

    <!-- 🔥 신고 관련 상세 정보 섹션 추가 -->
    <div class="info-section">
        <!-- 처리 절차 안내 -->
        <div class="info-card">
            <h3>📋 신고 처리 절차</h3>
            <div class="process-steps">
                <div class="step">
                    <div class="step-number">1</div>
                    <div class="step-content">
                        <strong>신고 접수</strong>
                        <span>동네살이에서 즉시 접수</span>
                    </div>
                </div>
                <div class="step">
                    <div class="step-number">2</div>
                    <div class="step-content">
                        <strong>담당기관 전달</strong>
                        <span>관할 기관에 신고 내용 전달 (1일 이내)</span>
                    </div>
                </div>
                <div class="step">
                    <div class="step-number">3</div>
                    <div class="step-content">
                        <strong>현장 확인</strong>
                        <span>담당기관에서 현장 점검 (3-5일)</span>
                    </div>
                </div>
                <div class="step">
                    <div class="step-number">4</div>
                    <div class="step-content">
                        <strong>처리 결과 회신</strong>
                        <span>동네살이를 통해 결과 안내 (7-14일)</span>
                    </div>
                </div>
            </div>
            <div class="process-note">
                <strong>📢 중개 서비스:</strong> 동네살이가 주민과 관할기관을 연결해드립니다<br>
                <strong>⏰ 전체 처리기간:</strong> 영업일 기준 7-14일<br>
                <strong>🚨 긴급사항:</strong> 즉시 관할기관에 직접 전달
            </div>
        </div>

        <!-- 연락처 정보 -->
        <div class="info-card">
            <h3>📞 문의 및 연락처</h3>
            <div class="contact-info">
                <div class="contact-item">
                    <strong>동네살이 고객센터</strong>
                    <span>📞 042-1234-5678</span>
                </div>
                <div class="contact-item">
                    <strong>긴급신고 (직접 신고)</strong>
                    <span>🚨 119 (화재/응급상황)</span>
                </div>
                <div class="contact-item">
                    <strong>구청 시설관리과</strong>
                    <span>📞 042-270-8900</span>
                </div>
                <div class="contact-item">
                    <strong>이메일 문의</strong>
                    <span>📧 report@dongnesari.co.kr</span>
                </div>
            </div>
            <div class="work-hours">
                <strong>🕒 운영시간:</strong> 평일 09:00~18:00 (점심시간 12:00~13:00 제외)<br>
                <strong>💡 참고:</strong> 온라인 신고는 24시간 접수 가능
            </div>
        </div>

        <!-- FAQ -->
        <div class="info-card">
            <h3>❓ 자주 묻는 질문</h3>
            <div class="faq-list">
                <div class="faq-item">
                    <div class="faq-question">Q. 동네살이는 어떤 역할을 하나요?</div>
                    <div class="faq-answer">A. 주민의 신고를 접수받아 관할 기관에 전달하고, 처리 결과를 다시 주민에게 안내하는 중개 역할을 합니다.</div>
                </div>
                <div class="faq-item">
                    <div class="faq-question">Q. 신고 후 언제 처리되나요?</div>
                    <div class="faq-answer">A. 접수 후 1일 이내 관할기관에 전달되며, 전체 처리기간은 7-14일입니다.</div>
                </div>
                <div class="faq-item">
                    <div class="faq-question">Q. 처리 결과를 어떻게 확인하나요?</div>
                    <div class="faq-answer">A. 마이페이지에서 확인하거나 SMS/이메일로 알림을 받으실 수 있습니다.</div>
                </div>
                <div class="faq-item">
                    <div class="faq-question">Q. 관할기관에서 직접 신고해도 되나요?</div>
                    <div class="faq-answer">A. 네, 가능합니다. 하지만 동네살이를 통하면 진행상황을 쉽게 확인할 수 있습니다.</div>
                </div>
            </div>
        </div>

        <!-- 관련 법령 -->
        <div class="info-card">
            <h3>⚖️ 관련 법령</h3>
            <div class="law-list">
                <div class="law-item">
                    <strong>「시설물의 안전 및 유지관리에 관한 특별법」</strong>
                    <span>시설물 안전관리의 법적 근거</span>
                </div>
                <div class="law-item">
                    <strong>「건축법」 제91조</strong>
                    <span>건축물의 유지·관리 의무</span>
                </div>
                <div class="law-item">
                    <strong>「도로법」 제30조</strong>
                    <span>도로의 유지·수선 규정</span>
                </div>
                <div class="law-item">
                    <strong>「공익신고자 보호법」</strong>
                    <span>신고자 신분 보호 및 권익 보장</span>
                </div>
            </div>
        </div>
    </div>

    <!-- 기존 게시판 푸터 -->
    <div class="board-footer">
        동네살이가 신고 내용을 관할기관에 전달하여 처리됩니다. 전체 처리기간은 통상 14일 이내이며, 긴급한 사항은 119로 직접 신고해주세요.
    </div>
</div>

<jsp:include page="/WEB-INF/views/common/footer.jsp" />

<script>
// 행 클릭 시 상세페이지로 이동
document.querySelectorAll('.table tbody tr').forEach(row => {
    if (!row.querySelector('.empty-message')) {
        row.addEventListener('click', function(e) {     //행을 클릭했을 때 실행되는 함수 등록
            if (e.target.tagName !== 'A') {
                const link = this.querySelector('a');   //클릭된 행 내부에서 첫번째 <a>태그 찾기
                if (link) {
                    window.location.href = link.href;   //해당 링크로 이동(상세 페이지로 이동됨)
                }
            }
        });
    }
});

// FAQ 토글 기능 -아코디언 형식
document.querySelectorAll('.faq-question').forEach(question => {
    question.addEventListener('click', function() {              //질문을 클릭했을 때 실행될 함수
        const answer = this.nextElementSibling;                  //바로 뒤에 있는 답변 요소(.faq-answer) 선택
        const isOpen = answer.style.display === 'block';         //열려있는지 확인
        
        // 모든 답변 닫기
        document.querySelectorAll('.faq-answer').forEach(ans => {
            ans.style.display = 'none';      //모든 답변을 display:none으로 닫음
        });
        
        // 클릭한 질문의 답변 토글
        if (!isOpen) {
            answer.style.display = 'block';   //클릭한 답변만 다시 열어줌
        }
    });
});
</script>

</body>
</html>