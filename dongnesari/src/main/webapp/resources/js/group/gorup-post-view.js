document.addEventListener('DOMContentLoaded', function () {
  // 예시: 좋아요 버튼 클릭
  const likeBtn = document.getElementById('btnLike');
  if (likeBtn) {
    likeBtn.addEventListener('click', function () {
      const postId = this.dataset.postId;
      fetch(`${contextPath}/group/posts/like`, {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({ postId })
      })
      .then(res => res.json())
      .then(result => {
        if (result.status === 'ok') {
          document.getElementById('likeCount').innerText = result.likeCount;
          likeBtn.classList.toggle('active', result.liked);
        } else {
          alert('좋아요 처리 오류');
        }
      });
    });
  }
});