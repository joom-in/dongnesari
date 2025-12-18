// /resources/js/group/group-edit.js

document.addEventListener('DOMContentLoaded', function() {

    // --- 1. 썸네일 미리보기 기능 ---
    const thumbnailInput = document.getElementById('thumbnail');
    const thumbnailPreviewImg = document.getElementById('thumbnail-preview-img');

    if (thumbnailInput && thumbnailPreviewImg) {
        thumbnailInput.addEventListener('change', function(e) {
            const file = e.target.files[0];

            if (file) {
                const reader = new FileReader();
                
                // FileReader가 파일을 다 읽으면, img 태그의 src를 변경하여 미리보기를 보여줌
                reader.onload = function(event) {
                    thumbnailPreviewImg.src = event.target.result;
                }
                
                // 파일을 읽기 시작함
                reader.readAsDataURL(file);
            }
        });
    }

    // --- 2. 폼 제출 시 기본 유효성 검사 ---
    const editForm = document.getElementById('group-edit-form');

    if (editForm) {
        editForm.addEventListener('submit', function(e) {
            const name = document.getElementById('name').value.trim();
            const category = document.getElementById('category').value;
            const description = document.getElementById('description').value.trim();

            if (!name) {
                alert('모임 이름을 입력해주세요.');
                e.preventDefault(); // 폼 제출 중단
                document.getElementById('name').focus();
                return;
            }
            if (!category) {
                alert('카테고리를 선택해주세요.');
                e.preventDefault();
                document.getElementById('category').focus();
                return;
            }
            if (!description) {
                alert('설명을 입력해주세요.');
                e.preventDefault();
                document.getElementById('description').focus();
                return;
            }
        });
    }
});