document.addEventListener('DOMContentLoaded', () => {
  const albumContainer = document.querySelector('.thumbs');
  if (!albumContainer) return;

  // 모달 엘리먼트 생성
  const modal = document.createElement('div');
  modal.className = 'image-modal';
  modal.innerHTML = '<span class="close-modal">&times;</span><img class="modal-content" />';
  document.body.appendChild(modal);

  const modalImg = modal.querySelector('.modal-content');
  const closeBtn = modal.querySelector('.close-modal');

  // 앨범 이미지 클릭 시 모달 열기
  albumContainer.addEventListener('click', (e) => {
    const img = e.target.closest('img');
    if (img && albumContainer.contains(img)) {
      modal.style.display = 'flex';
      modalImg.src = img.src;
    }
  });
  

  // 모달 닫기 (X버튼)
  closeBtn.addEventListener('click', () => {
    modal.style.display = 'none';
  });
  // ESC키로 닫기
  window.addEventListener('keydown', (e) => {
    if (e.key === 'Escape') modal.style.display = 'none';
  });
  // 배경 클릭 시 닫기
  modal.addEventListener('click', (e) => {
    if (e.target === modal) modal.style.display = 'none';
  });
});



