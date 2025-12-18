// mypage.js

// 문서가 모두 로드되면 이 스크립트를 실행합니다.
$(document).ready(function() {
    // 컨텐츠가 표시될 영역과 로딩 스피너를 변수로 저장해두어 재사용합니다. (성능에 좋음)
    const $mypageContentArea = $('#mypageContentArea');
    const $loader = $('#loader');

    // 메뉴 아이템(.menu-item)을 클릭했을 때의 동작을 정의합니다.
    $('.menu-item').on('click', function(e) {
        // a 태그의 기본 동작(페이지 이동)을 막습니다.
        e.preventDefault(); 
        
        // 클릭된 메뉴의 data-url 속성에서 가져올 컨텐츠의 주소를 읽어옵니다.
        const targetUrl = $(this).data('url'); 

        // 모든 메뉴에서 'active' 스타일을 제거하고,
        $('.mypage-menu .menu-item').removeClass('active');
        // 지금 클릭한 메뉴에만 'active' 스타일을 적용합니다.
        $(this).addClass('active');

        // 컨텐츠를 불러오기 전에 로딩 아이콘을 보여주고, 이전 내용을 깨끗하게 비웁니다.
        $loader.show();
        $mypageContentArea.empty();

        // AJAX를 사용해 서버에 비동기적으로 컨텐츠를 요청합니다.
        $.ajax({
            url: targetUrl,         // 요청을 보낼 주소
            type: 'GET',            // HTTP 요청 방식
            dataType: 'html',       // 받아올 데이터의 종류 (HTML 조각)
            success: function(htmlResponse) {
                // 요청 성공 시, 받아온 HTML을 컨텐츠 영역에 삽입합니다.
                $mypageContentArea.html(htmlResponse); 
            },
            error: function(xhr, status, error) {
                // 요청 실패 시, 사용자에게 에러 메시지를 보여주고 콘솔에 상세 내용을 기록합니다.
                $mypageContentArea.html('<div class="alert alert-danger" role="alert">페이지를 불러오는 중 오류가 발생했습니다. 잠시 후 다시 시도해 주세요.</div>');
                console.error('AJAX Load Error:', status, error, xhr);
            },
            complete: function() {
                // 요청이 성공하든 실패하든, 작업이 끝나면 항상 로딩 아이콘을 숨깁니다.
                $loader.hide(); 
            }
        });
    });

    // 페이지가 처음 로드될 때, 'active' 클래스를 가진 메뉴(보통 '기본 정보')를
    // 강제로 클릭해서 기본 컨텐츠를 표시하도록 합니다.
    $('.menu-item.active').click(); 
});
