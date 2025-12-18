/**
 * 
 */


$(function () {
	const mypath = document.querySelector("meta[name='contextPath']").getAttribute("content");
	console.log("mypath =", mypath); //
	
	
	 // 페이지 로딩 시 전체 회원 조회
	 loadAdminList();
	
	
	// 검색 이벤트 처리
	$('#searchForm').on('submit', function (e) {
	  e.preventDefault(); // 폼 기본 제출 막고
	  console.log('실행중');
	  loadAdminList();   // 검색 수행
	});
	
	
	
	// 관리 버튼 클릭 이벤트
	// 관리자 리스트에서 관리 버튼을 눌렀을때 회원 상세 페이지로 이동하는 경로  
	$(document).off('click', '.manage-btn')
	           .on('click', '.manage-btn', function () {
	  const admLoginId = $(this).data('id');
	  console.log("넘어가는 관리자 로그인 ID:", admLoginId);

	   window.location.href = `${mypath}/admin/main?view=admindetail&admId=${admLoginId}`;
	});
	
	
	
	// AJAX를 통한 회원 목록 불러오기
	function loadAdminList() {
	  const keyword = $('input[name="keyword"]').val();
	
	  $.ajax({
	    url: mypath + "/admin/adminlist.do", 
	    method: 'POST',
	    data: {
	      keyword: keyword
	    },
	    dataType: 'json',
	    success: function (data) {
	      console.log("관리자 전체 데이터:", data);
	      let html = '';
	      let count = 1;
	      if (data.length === 0) {
	        html = '<tr><td colspan="5" class="text-center">검색 결과가 없습니다.</td></tr>';
	      } else {
	        $.each(data, function (i, admin) {
	          if (!admin) return;
			  
			  // 디버깅용 콘솔 출력!
			  console.log("admin 객체 전체:", admin);
			  console.log("ID:", admin.admLoginid);  // ✅ camelCase로 바꿔야 실제 값 나옴
			  console.log("이름:", admin.admName);
	
			  
	          html += `
	            <tr>
	              <td>${count++}</td>
	              <td>${admin.admLoginid}</td>
	              <td>${admin.admName}</td>
	              <td>
				  	<button type="button" class="btn btn-admin-action manage-btn" data-id="${admin.admLoginid}">
			          관리
			        </button>
	              </td>
	            </tr>
	          `;
	        });
	      }
	      $('#adminList').html(html);
	    },
	    error: function () {
	      alert('관리자 조회 중 오류가 발생했습니다.');
	    }
	  });
	}
	
	
	
	// 관리자 추가 폼 제출 이벤트
	$(document).on('submit', '#addAdminForm', function (e) {
	  e.preventDefault();
	  
	  //비밀번호 불 일치시 서브밋으로 제출 불가(방어)
	  const pw = $('#admPw').val().trim();
	  const pwCheck = $('#admPwCheck').val().trim();
	  
	  
	   //아이디 중복 후 폼 제출시 방어
	   if (!isIdValid) {
	      $('#admLoginid').focus();
	      e.preventDefault();
	      return;
	    }
		
		//비밀번호 불일치 중 폼 제출시 방어
	   if (pw !== pwCheck) {
	     $('#admPwCheck').focus();
	     e.preventDefault(); // 제출 막기
	     return;
	   }
	
	  const formData = $(this).serialize(); // form 내용을 URL 인코딩 문자열로 변환
	
	  $.ajax({
	    url: mypath + "/admin/admininsert.do", // 너가 만든 서블릿 주소
	    method: "POST",
	    data: formData,
	    success: function (res) {
	      if (res === 'success') {
	        alert("관리자 추가 완료!");
	        $('#addAdminModal').modal('hide');  // 모달 닫기
	        loadAdminList(); // 목록 새로고침
	        $('#addAdminForm')[0].reset(); // 폼 초기화
	      } else {
	        alert("추가 실패: " + res);
	      }
	    },
	    error: function () {
	      alert("서버 오류로 추가에 실패했습니다.");
	    }
	  });
	});
	
	
	
	// 모달 확인용 (중복 버튼 완성 후 삭제)
	$('#addAdminModal').on('shown.bs.modal', function () {
	  console.log("✅ 모달 완전히 열림!");
	});
	
	
	let isIdValid = false;  // 아이디 중복 여부 저장
	
	// 아이디 중복 체크
	$(document).on('click', '#checkIdBtn', function() {
	  
	
	  const loginId = $('#admLoginid').val().trim();
	  if (!loginId) {
	    $('#idCheckResult').text('ID를 입력하세요').css('color', 'red');
	    return;
	  }
	
	  $.ajax({
	    url:  mypath +  '/admin/admincheckdupl.do',
	    method: 'POST',
	    data: { admLoginid: loginId },
	    dataType: 'json',
	    success: function(res) {
	      if (res.duplicated) {
	        $('#idCheckResult').text('이미 사용 중인 ID입니다.').css('color', 'red');
			isIdValid = false; // 중복값을 저장
	      } else {
	        $('#idCheckResult').text('사용 가능한 ID입니다!').css('color', 'green');
			isIdValid = true; // 중복값을 저장
	      }
	    },
	    error: function() {
	      alert('서버 오류 발생');
		  isIdValid = false;
	    }
	  });
	});
	
	
	// 비밀번호 확인 입력할 때마다 자동 비교
	$(document).on('input', '#admPwCheck', function () {
	  const pw = $('#admPw').val() || ""; // undefined 방지
	  const pwCheck = $(this).val() || "";

	  if (!pwCheck) {
	    $('#pwCheckResult').text('');
	    return;
	  }

	  if (pw.trim() === pwCheck.trim()) {
	    $('#pwCheckResult').text('비밀번호가 일치합니다!').css('color', 'green');
	  } else {
	    $('#pwCheckResult').text('비밀번호가 일치하지 않습니다.').css('color', 'red');
	  }
	});
	
	
});



