// /resources/js/group/group-list.js

document.addEventListener('DOMContentLoaded', function() {
  // 1. 카테고리 변경 시 자동 검색
  const categorySelect = document.querySelector('.category-select');
  if (categorySelect) {
    categorySelect.addEventListener('change', function() {
      document.getElementById('filterForm').submit();
    });
  }

  // 2. 검색 입력창에서 엔터 시 자동 submit (기본 form behavior)
  // 3. 카드 전체 클릭 시 이동 (jsp에서 <a>로 감쌌으니 js 필요 없음, but 보강 예시)
  const cards = document.querySelectorAll('.group-card-link');
  cards.forEach(card => {
    card.addEventListener('click', function(e) {
      // card에 추가 효과 주고 싶으면 여기서 구현
      // ex) card.classList.add('clicked'); setTimeout(() => { ... }, 100);
    });
  });

  // 4. "새 모임 만들기" 버튼 클릭 시 로그인 필요 안내 등 (선택사항)
  // const createBtn = document.querySelector('.btn-create');
  // if (createBtn) {
  //   createBtn.addEventListener('click', function(e) {
  //     // 로그인 체크 후 아니면 alert 띄우고 return false 등
  //   });
  // }
});