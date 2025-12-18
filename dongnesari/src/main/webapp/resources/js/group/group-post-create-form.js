document.addEventListener('DOMContentLoaded', function () {
  // 파일 업로드 미리보기 (여러장 가능)
  const fileInput = document.getElementById('uploadFile');
  const previewArea = document.getElementById('imagePreview');
  if (fileInput && previewArea) {
    fileInput.addEventListener('change', function() {
      previewArea.innerHTML = '';
      Array.from(this.files).forEach(file => {
        const img = document.createElement('img');
        img.style.maxWidth = '120px';
        img.style.marginRight = '8px';
        img.src = URL.createObjectURL(file);
        previewArea.appendChild(img);
      });
    });
  }
});