<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>공지사항 목록</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    
</head>
<body data-context="<%=request.getContextPath()%>">
<div class="container mt-5">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h3 class="mb-0"><i class="bi bi-megaphone-fill text-danger"></i> 신고 목록</h3>
    </div>

    <div class="card shadow-sm">
        <div class="card-body">
            <table class="table table-bordered text-center" id="reportTable">
                <thead class="table-light">
                    <tr>
                        <th>타입</th>
                        <th>대상자</th>
                        <th>신고대상</th>
                        <th>신고내용보기</th>                        
                        <th>신고자</th>
                        <th>신고한날</th>
                        <th>진행상태</th>
                    </tr>
                </thead>
                <tbody>
                    <!-- JS로 채워짐 -->
                </tbody>
            </table>
        </div>
    </div>
</div>
</body>

<script>
$(function () { // 화면 로딩 후 실행되도록 하는중~
	
const contextPath = document.body.dataset.context;

// 조건에 맞춰 신고 목록 요청하는 함수.
function fetchReportList(searchParams = {}) {
    $.ajax({
        url: contextPath + "/admin/api/reportlist",
        method: "POST", // GET도 가능하나, 조건이 길어지면 POST 추천
        contentType: "application/json",
        dataType: "json",
        data: JSON.stringify(searchParams), // 아무 조건 없으면 빈 객체 전송
        success: function (res) {
        	if(res.status == 'ok') {
        		renderReportList(data);	
        	} else {
        		alert(res.message || '서버가 응답하였으나 오류가 발생하였습니다.');
        	}
        },
        error: function (xhr) {
            console.error("❌ 신고 목록 로딩 실패:", xhr.responseText);
            alert("신고 목록을 불러오는 데 실패했습니다.");
        }
    });
}

// 요청해서 가져온 응답을 넣으면 화면에 렌더링해주는 함수.
function renderReportList(data) {
    const $tbody = $("#reportTable tbody").empty();

    if (!Array.isArray(data) || data.length === 0) {
        $tbody.html("<tr><td colspan='6'>📭 해당 조건으로 검색된 신고 내역이 없습니다.</td></tr>");
        return;
    }

    data.forEach(function (report) {
        const queryId = report.queryId ?? "-";
        const type = report.targetType ?? "-";
        const reporter = report.memId ?? "-";
        const progress = report.progress ?? "-";
        const createAt = report.createAt ?? "-";

        let target = "-";
        if (type === 'post' && report.postData) {
            target = `<a href="${contextPath}/admin/postdetail?postId=${report.postData.postId}">${report.postData.postTitle}</a>`;
        } else if (type === 'reply' && report.replyData) {
            target = `<a href="${contextPath}/admin/postdetail?postId=${report.replyData.postId}">${report.replyData.replyContent}</a>`;
        } else if (type === 'member' && report.memberData) {
            target = `${report.memberData.nickname}`;
        }

        const typeText = {
            post: '게시글',
            reply: '댓글',
            member: '회원'
        }[type] || type;

        const progressText = {
            UNREAD: '미열람',
            CHECK: '확인 중',
            REJECT: '반려',
            DONE: '처리 완료'
        }[progress] || progress;

        const tr = `
            <tr>
                <td>${queryId}</td>
                <td>${typeText}</td>
                <td style="text-align : left">${target}</td>
                <td>상세보기</td>
                <td>${reporter}</td>
                <td>${createAt}</td>
                <td>${progressText}</td>
            </tr>
        `;
        $tbody.append(tr);
    });
}
	
//초기 실행
$(function () {
    const contextPath = document.body.dataset.context;
    fetchReportList(); // 조건 없이 최초 실행
});



}); // 화면 로딩 후 실행되도록 하는중~
</script>

</html>