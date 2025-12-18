<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
<title>신고 목록</title>
<meta charset="UTF-8">
<!-- 부트스트랩, 아이콘, 폰트 -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.6/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
  <link href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&display=swap" rel="stylesheet">
  <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<style>
 body {
   background: linear-gradient(145deg, #ffeac3 0%, #fff7ea 100%);
   font-family: 'Roboto', 'Apple SD Gothic Neo', 'Noto Sans KR', sans-serif;
   min-height: 100vh;
 }
 .admin-list-wrap {
   background: #fff;
   border-radius: 34px;
   box-shadow: 0 8px 42px 0 rgba(255,168,0,0.14), 0 4px 18px 0 rgba(100,100,100,0.05);
   padding: 3.5rem 2.4rem 2.7rem 2.4rem;
   margin: 56px auto 46px auto;
   max-width: 1420px;
   min-width: 340px;
   transition: padding-left 0.33s;
 }
 .admin-list-header {
   background: linear-gradient(90deg,#fff5e2 0%,#fffbe6 80%);
   border-radius: 22px;
   box-shadow: 0 2px 18px 0 #ffecbf26;
   padding: 1.5rem 0 1.0rem 0;
   margin-bottom: 30px;
   text-align: center;
   
 }
 
 

 h2 {
   color: #ff8800;
   font-weight: 700;
   letter-spacing: -1px;
 }
 .table-responsive {
   border-radius: 20px;
   box-shadow: 0 2px 11px 0 rgba(255,168,0,0.08);
   background: #fffefc;
   padding: 0;
 }
 .table {
   background: #fffefc;
   border-radius: 14px;
   border: 2px solid #ffecd3;
   margin-bottom: 0;
   min-width: 1180px;
 }
 .table th, .table td {
   vertical-align: middle;
   border-top: none;
   border-bottom: 1.2px solid #ffe7c7;
   font-size: 1.05rem;
   color: #7d551a;
   background: none;
   text-align: center;
   white-space: nowrap;
   padding: 0.84em 0.7em;
 }
 .table thead th {
   background: #ffefda;
   color: #ff8800;
   font-weight: 600;
   border-bottom: 2px solid #ffecd3;
 }
 .table-hover tbody tr:hover {
   background: #fff4db !important;
   box-shadow: 0 2px 15px 0 #ffe3b1a8;
   transition: background 0.12s;
 }
 .table-hover tbody tr:hover td, .table-hover tbody tr:hover th {
   color: #7d551a;
 }
 .table tr:last-child td { border-bottom: none; }
 .table-responsive::-webkit-scrollbar {
   height: 10px;
   background: #fff7ea;
 }
 .table-responsive::-webkit-scrollbar-thumb {
   background: #ffe5b6;
   border-radius: 7px;
 }
 @media (max-width: 1200px) {
   .admin-list-wrap { padding: 1.6rem 0.2rem; max-width: 100vw; }
   .admin-list-header { padding: 1.2rem 0 0.7rem 0; }
   .table { min-width: 900px; }
 }
 @media (max-width: 900px) {
   h2 { font-size: 1.13rem; }
   .table { min-width: 760px; }
 }
 
        
 /* 테이블 내 링크: 검정색(갈색톤) → hover시 오렌지 */
#reportTable td a, #reportTable td a:visited {
  color: #222 !important;    /* 검정/짙은 갈색 계열 */
  text-decoration: none;
  font-weight: 700;
  border-bottom: none;
  background: none;
  transition: color 0.16s cubic-bezier(0.55,0.06,0.68,0.19);
}
#reportTable td a:hover, #reportTable td a:focus {
  color: #ff8800 !important; /* 오렌지 */
  text-decoration: none;
  border-bottom: none;
  background: none;
}
        
    
    /* 추가 버튼/기타 통일 필요시 더 붙이면 됨 */
.btn {
  margin: 5px;
  padding: 8px 16px;
  border: none;
  border-radius: 6px;
  color: white;
  cursor: pointer;
  font-size: 14px;
}
.UNREAD {
  background-color: #888;
}
.ACCEPT {
  background-color: #4CAF50;
}
.REJECT {
  background-color: #F44336;
}

</style>
</head>
<body data-context="<%=request.getContextPath()%>">
<div class="admin-list-wrap mx-auto">
    <!-- 오렌지 헤더 -->
    <div class="admin-list-header d-flex justify-content-between align-items-center mb-4 mt-5">
        <h2 class="mb-0"><i class="bi bi-megaphone-fill text-danger"></i> 신고 목록</h2>
    </div>
    <!-- 표 카드 -->
    <div class="card shadow-sm">
        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-bordered table-hover text-center" id="reportTable">
                    <thead class="table-light">
                        <tr>
                            <th>타입</th>
                            <th>신고대상</th>
                            <th>신고받은 회원</th>
                            <th>신고내용 보기</th>
                            <th>신고한 회원</th>
                            <th>신고한 날</th>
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
</div>

<script>
$(function () {
    const contextPath = document.body.dataset.context;
    fetchReportList();

    function fetchReportList(searchParams = {}) {
        $.ajax({
            url: contextPath + "/admin/api/reportlist",
            method: "POST",
            contentType: "application/json",
            dataType: "json",
            data: JSON.stringify(searchParams),
            success: function (res) {
                if(res.status == 'ok') {
                    renderReportList(res.data);	
                } else {
                    alert(res.message || '서버가 응답하였으나 오류가 발생하였습니다.');
                }
            },
            error: function (xhr) {
                alert("신고 목록을 불러오는 데 실패했습니다.");
            }
        });
    }

    function renderReportList(data) {
        const $tbody = $("#reportTable tbody").empty();

        if (!Array.isArray(data) || data.length === 0) {
            $tbody.html("<tr><td colspan='7'>📭 해당 조건으로 검색된 신고 내역이 없습니다.</td></tr>");
            return;
        }

        data.forEach(function (report) {
            const {
                queryId = "-",
                targetType = "-",
                reportedLoginId = "-",
                reportedNickname = "-",
                targetInfo = "-",
                targetSummary = "-",
                reporterLoginId = "-",
                reporterNickname = "-",
                formatedCreateAt = "-",
                progress = "-"
            } = report;

            let targetHtml = "-";
            if (targetType === "post" || targetType === "reply") {
                targetHtml = `<a href="\${contextPath}/admin/postdetail?postId=\${targetInfo}">\${targetSummary}</a>`;
            } else if (targetType === "member") {
                targetHtml = targetSummary;
            }

            const typeText = {
                post: "글",
                reply: "댓글",
                member: "회원"
            }[targetType] || targetType;

            const progressText = {
                UNREAD: "미열람",
                REJECT: "반려",
                ACCEPT: "처리완료"
            }[progress] || progress;

            const tr = `
                <tr>
                    <td>\${typeText}</td>
                    <td style="text-align:left">\${targetHtml}</td>
                    <td><a href='\${contextPath}/admin/memberdetail?loginId=\${reportedLoginId}'>\${reportedNickname}</a></td>
                    <td>
                        <button type="button" class="btn btn-primary btn-sm report-detail-btn" data-report-id="\${queryId}">신고 내용 보기</button>
                    </td>
                    <td><a href='\${contextPath}/admin/memberdetail?loginId=\${reporterLoginId}'>\${reporterNickname}</a></td>
                    <td>\${formatedCreateAt}</td>
                    <td><button type="button" class="btn \${progress}">\${progressText}</button></td>
                </tr>
            `;
            $tbody.append(tr);
        });
    }

    $(document).on('click', '.report-detail-btn', function () {
        const reportId = $(this).data('report-id');
        $("#content").load(`\${contextPath}/admin/reportdetail?report_id=\${reportId}`);
    });
});
</script>
</body>
</html>
