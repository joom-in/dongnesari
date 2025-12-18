document.addEventListener("DOMContentLoaded", function(){
    const uploadBtn = document.getElementById("uploadBtn");
    const form = document.getElementById("uploadForm");
    const previewArea = document.getElementById("previewArea");
    const fileInput = form.querySelector("input[type='file']");

    // 이미지 선택 시 미리보기 동작
    fileInput.addEventListener("change", function(){
        const files = this.files;
        previewArea.innerHTML = ""; // 기존 미리보기 초기화
        
		//업로드 제한 : 최대 5개
        if(files.length > 5) {
            alert("최대 5개까지만 선택 가능합니다.");
            this.value = ""; // 파일 선택 초기화
            return;
        }
        
        // 선택된 파일들 미리보기 표시
        for(let i = 0; i < files.length; i++) {
            const file = files[i];
            
            // 이미지 파일이 아닌 경우 건너뜀
            if(!file.type.startsWith('image/')) {
                continue;
            }
            
            const reader = new FileReader();
            reader.onload = function(e) {
                const img = document.createElement("img");
                img.src = e.target.result;
                img.alt = "미리보기";
                img.style.width = "120px";
                img.style.height = "120px";
                img.style.objectFit = "cover";
                img.style.margin = "5px";
                img.style.border = "1px solid #ddd";
                img.style.borderRadius = "4px";
                previewArea.appendChild(img);
            };
            reader.readAsDataURL(file); //base64로 변환해서 미리보기
        }
    });

    // 업로드 버튼 클릭
    uploadBtn.addEventListener("click", function(){
        const files = fileInput.files; // files() → files 수정
        
		//파일이 없으면 알림
        if(files.length === 0){
            alert("이미지를 선택해주세요.");
            return;
        }
        
        if(files.length > 5) {
            alert("최대 5개까지만 업로드 가능합니다.");
            return;
        }

        const formData = new FormData();
        
        // 각 파일을 FormData에 추가
        for(let i = 0; i < files.length; i++){
            formData.append("uploadFile", files[i]);
        }

		//서버에 비동기 요청 (파일 업로드)
        fetch("/dongnesari/file/upload", {
            method: "POST",
            body: formData,
        })
        .then((resp) => {
            if(!resp.ok) throw new Error("업로드 실패!");
            return resp.json(); //서버에서 JSON 응답 받음
        })
        .then((data) => {
            const { fileNames, picBundleId } = data;

            // 부모 창에 전달 (함수 호출 방식으로 전달)
            if (window.opener && !window.opener.closed) {
                if (typeof window.opener.onUploadComplete === 'function') {
                    window.opener.onUploadComplete(picBundleId);
                }
            }

            alert(`${fileNames.length}개 파일 업로드 성공!`);
            window.close();
        })
        .catch((err) => {
            console.error(err);
            alert("업로드 중 오류 발생: " + err.message);
        });
    });
});