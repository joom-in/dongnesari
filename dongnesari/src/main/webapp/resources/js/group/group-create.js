document.addEventListener('DOMContentLoaded', () => {
  const form = document.getElementById('createForm');

  form.addEventListener('submit', (e) => {
    const name = form.name.value.trim();
    const category = form.category.value;
    const desc = form.description.value.trim();

    if (!name) {
      alert('모임명을 입력하세요.');
      form.name.focus();
      e.preventDefault();
      return;
    }

    if (!category) {
      alert('카테고리를 선택하세요.');
      form.category.focus();
      e.preventDefault();
      return;
    }

    if (!desc) {
      alert('모임 소개를 입력하세요.');
      form.description.focus();
      e.preventDefault();
      return;
    }

    // Optional: 이미지 크기/확장자 체크
    const fileInput = form.thumbnail;
    if (fileInput.files.length > 0) {
      const file = fileInput.files[0];
      const maxSize = 2 * 1024 * 1024; // 2MB
      if (file.size > maxSize) {
        alert('이미지 파일은 2MB 이하로 등록해주세요.');
        e.preventDefault();
        return;
      }
      const allowed = ['image/jpeg','image/png','image/gif'];
      if (!allowed.includes(file.type)) {
        alert('JPEG/PNG/GIF 이미지만 업로드 가능합니다.');
        e.preventDefault();
      }
    }
	
	document.addEventListener('DOMContentLoaded', () => {
	  const thumbInput = document.getElementById('thumbnail');
	  const preview = document.createElement('img');
	  preview.style.maxWidth = '200px';
	  preview.style.display = 'block';

	  if (thumbInput) {
	    thumbInput.after(preview);
	    thumbInput.addEventListener('change', (e) => {
	      const file = e.target.files[0];
	      if (file) {
	        preview.src = URL.createObjectURL(file);
	        preview.style.display = 'block';
	      } else {
	        preview.style.display = 'none';
	      }
	    });
	  }
	});
	
  });
});