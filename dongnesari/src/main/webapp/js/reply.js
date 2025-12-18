window.addEventListener("DOMContentLoaded", function () {
  /** 좋아요 버튼, 카운트, postId 요소 찾기 */
  const btn = document.getElementById("likeBtn");
  const count = document.getElementById("likeCount");
  const postIdInput = document.getElementById("postId");
  const contextPath = document.body.dataset.context || "";

  // 요소 확인
  if (!btn || !count || !postIdInput) return;

  /** 로그인 여부 판단 (JSP에서 data-login="true" 또는 "false" 설정) */
  const isLoggedIn = btn.dataset.login === "true";
  const postId = postIdInput.value;

  /** 좋아요 버튼 클릭 시 */
  btn.addEventListener("click", function () {
    if (!isLoggedIn) {
      alert("로그인이 필요합니다.");
      // alert 이후 바로 redirect하면 무시될 수 있어서 약간 딜레이 줌
      setTimeout(() => {
        const returnUrl = window.location.pathname + window.location.search;
        window.location.href = contextPath + "/member/loginForm.jsp?returnUrl=" + encodeURIComponent(returnUrl);
      }, 100);
      return; // 흐름 중단
    }

    // 로그인된 상태 → Ajax 요청
    fetch(contextPath + "/post/like.do", {
      method: "POST",
      headers: {
        "Content-Type": "application/json"
      },
      body: JSON.stringify({ postId: postId })
    })
      .then(res => res.json())
      .then(data => {
        if (data.status !== "ok") {
          alert("좋아요 처리 중 오류가 발생했습니다.");
          return;
        }

        // 응답 데이터: { liked: boolean, count: number }
        const liked = data.liked;
        const likeCount = data.count;

        // 버튼 텍스트 갱신
        btn.innerText = liked ? "❤️ 좋아요 취소" : "🤍 좋아요";

        // 좋아요 수 갱신
        count.innerText = likeCount;
      })
      .catch(err => {
        console.error("좋아요 요청 실패:", err);
        alert("네트워크 오류가 발생했습니다.");
      });
  });
});