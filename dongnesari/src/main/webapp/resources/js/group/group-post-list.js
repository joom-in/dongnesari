document.addEventListener('DOMContentLoaded', function () {
  // 게시글 클릭 시 상세페이지 이동
  document.querySelectorAll('.post-item').forEach(function(item) {
    item.addEventListener('click', function() {
      const postId = this.dataset.postId;
      const groupId = this.dataset.groupId;
      if (postId && groupId) {
        window.location.href = `${contextPath}/group/posts/view?groupId=${groupId}&postId=${postId}`;
      }
    });
  });

  // 키보드 접근성 (Enter, Space)
  document.body.addEventListener('keydown', function(e) {
    if (e.target.classList.contains('post-item') && (e.code === 'Enter' || e.code === 'Space')) {
      e.target.click();
    }
  });
});