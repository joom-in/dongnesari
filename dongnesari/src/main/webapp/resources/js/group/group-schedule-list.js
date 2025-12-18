document.addEventListener('DOMContentLoaded', function () {
  document.querySelectorAll('.btn-join-schedule').forEach(btn => {
    btn.addEventListener('click', function () {
      const scheduleId = this.dataset.scheduleId;
      fetch(`${contextPath}/group/schedules/join`, {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({ scheduleId })
      })
      .then(res => res.json())
      .then(result => {
        if (result.status === 'ok') {
          alert('참가 완료!');
          location.reload();
        }
      });
    });
  });
});