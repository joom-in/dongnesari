document.addEventListener('DOMContentLoaded', function () {
  // 댓글 등록
  const commentForm = document.getElementById('commentForm');
  if (commentForm) {
    commentForm.addEventListener('submit', function(e) {
      e.preventDefault();
      const content = this.content.value.trim();
      const postId = this.postId.value;
      if (!content) {
        alert('댓글 내용을 입력하세요!');
        return;
      }
      fetch(`${contextPath}/group/comments/create`, {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({ postId, content })
      })
      .then(res => res.json())
      .then(result => {
        if (result.status === 'ok') {
          location.reload();
        }
      });
    });
  }
});