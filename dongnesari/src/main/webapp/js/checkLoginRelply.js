/**
 * 비로그인 상태일 경우 alert 띄우고 로그인 페이지로 이동
 */
function checkLoginBeforeReply() {
  alert("로그인이 필요합니다!");
 window.location.href = document.body.dataset.context + "/login.do";
}

/**
 * 댓글 입력 또는 버튼 클릭 시 로그인 상태 확인 이벤트 등록
 */
window.addEventListener("DOMContentLoaded", function () {
  const replyInput = document.querySelector("#replyContent");
  const replyButton = document.querySelector("#submitReply");

  if (replyInput) {
    replyInput.addEventListener("focus", function () {
      if (!isLoggedIn) checkLoginBeforeReply();
    });
  }

  if (replyButton) {
    replyButton.addEventListener("click", function (e) {
      if (!isLoggedIn) {
        e.preventDefault();
        checkLoginBeforeReply();
      }
    });
  }
});