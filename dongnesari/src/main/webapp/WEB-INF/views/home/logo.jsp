<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>현업 스타일 공유하기 UI</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', sans-serif;
            background: #f5f6f7;
            padding: 20px;
        }

        .demo-container {
            max-width: 600px;
            margin: 0 auto;
            background: white;
            border-radius: 12px;
            padding: 30px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }

        .share-button {
            background: #f8f9fa;
            border: 1px solid #dee2e6;
            color: #495057;
            padding: 8px 16px;
            border-radius: 20px;
            font-size: 13px;
            cursor: pointer;
            transition: all 0.2s ease;
            position: relative;
        }

        .share-button:hover {
            background: #e9ecef;
        }

        /* 드롭다운 스타일 */
        .share-dropdown {
            position: absolute;
            top: 100%;
            right: 0;
            background: white;
            border: 1px solid #e9ecef;
            border-radius: 8px;
            box-shadow: 0 4px 20px rgba(0,0,0,0.15);
            min-width: 200px;
            z-index: 1000;
            opacity: 0;
            visibility: hidden;
            transform: translateY(-10px);
            transition: all 0.2s ease;
        }

        .share-dropdown.active {
            opacity: 1;
            visibility: visible;
            transform: translateY(0);
        }

        .share-item {
            display: flex;
            align-items: center;
            gap: 12px;
            padding: 12px 16px;
            cursor: pointer;
            transition: background 0.2s ease;
            border-bottom: 1px solid #f1f3f4;
        }

        .share-item:last-child {
            border-bottom: none;
        }

        .share-item:hover {
            background: #f8f9fa;
        }

        .share-icon {
            width: 24px;
            height: 24px;
            border-radius: 4px;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 14px;
        }

        .kakao { background: #FEE500; color: #000; }
        .facebook { background: #1877F2; color: white; }
        .twitter { background: #1DA1F2; color: white; }
        .link { background: #6C757D; color: white; }

        /* 모달 스타일 */
        .modal-overlay {
            position: fixed;
            top: 0;
            left: 0;
            right: 0;
            bottom: 0;
            background: rgba(0,0,0,0.5);
            display: flex;
            align-items: center;
            justify-content: center;
            z-index: 2000;
            opacity: 0;
            visibility: hidden;
            transition: all 0.3s ease;
        }

        .modal-overlay.active {
            opacity: 1;
            visibility: visible;
        }

        .modal-content {
            background: white;
            border-radius: 12px;
            padding: 24px;
            max-width: 400px;
            width: 90%;
            transform: scale(0.8);
            transition: transform 0.3s ease;
        }

        .modal-overlay.active .modal-content {
            transform: scale(1);
        }

        .modal-header {
            text-align: center;
            margin-bottom: 20px;
        }

        .modal-title {
            font-size: 18px;
            font-weight: 600;
            color: #333;
        }

        .modal-close {
            position: absolute;
            top: 16px;
            right: 16px;
            background: none;
            border: none;
            font-size: 20px;
            cursor: pointer;
            color: #666;
        }

        .share-grid {
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 12px;
        }

        .share-card {
            display: flex;
            flex-direction: column;
            align-items: center;
            gap: 8px;
            padding: 16px;
            border: 1px solid #e9ecef;
            border-radius: 8px;
            cursor: pointer;
            transition: all 0.2s ease;
        }

        .share-card:hover {
            background: #f8f9fa;
            border-color: #dee2e6;
        }

        .share-card-icon {
            width: 40px;
            height: 40px;
            border-radius: 8px;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 20px;
        }

        .share-card-text {
            font-size: 14px;
            color: #495057;
            font-weight: 500;
        }

        /* 토스트 알림 */
        .toast {
            position: fixed;
            bottom: 20px;
            left: 50%;
            transform: translateX(-50%) translateY(100px);
            background: #333;
            color: white;
            padding: 12px 20px;
            border-radius: 6px;
            font-size: 14px;
            z-index: 3000;
            transition: transform 0.3s ease;
        }

        .toast.show {
            transform: translateX(-50%) translateY(0);
        }

        .demo-section {
            margin-bottom: 30px;
            padding: 20px;
            border: 1px solid #e9ecef;
            border-radius: 8px;
        }

        .demo-title {
            font-size: 16px;
            font-weight: 600;
            margin-bottom: 15px;
            color: #333;
        }

        .button-container {
            position: relative;
            display: inline-block;
        }
    </style>
</head>
<body>
    <div class="demo-container">
        <h1 style="text-align: center; margin-bottom: 30px; color: #333;">현업 공유하기 UI 패턴</h1>

        <!-- 1. 드롭다운 방식 -->
        <div class="demo-section">
            <div class="demo-title">1. 드롭다운 방식 (깔끔함)</div>
            <div class="button-container">
                <button class="share-button" onclick="toggleDropdown()">
                    📤 공유
                </button>
                <div class="share-dropdown" id="shareDropdown">
                    <div class="share-item" onclick="shareKakao()">
                        <div class="share-icon kakao">💬</div>
                        <span>카카오톡</span>
                    </div>
                    <div class="share-item" onclick="shareFacebook()">
                        <div class="share-icon facebook">f</div>
                        <span>페이스북</span>
                    </div>
                    <div class="share-item" onclick="shareTwitter()">
                        <div class="share-icon twitter">🐦</div>
                        <span>트위터</span>
                    </div>
                    <div class="share-item" onclick="copyLink()">
                        <div class="share-icon link">🔗</div>
                        <span>링크 복사</span>
                    </div>
                </div>
            </div>
        </div>

        <!-- 2. 모달 방식 -->
        <div class="demo-section">
            <div class="demo-title">2. 모달 방식 (가장 일반적)</div>
            <button class="share-button" onclick="openModal()">
                📤 공유하기
            </button>
        </div>

        <!-- 3. 간단한 토스트 방식 -->
        <div class="demo-section">
            <div class="demo-title">3. 간단한 토스트 방식 (현재 구현)</div>
            <button class="share-button" onclick="simpleShare()">
                📤 링크 복사
            </button>
        </div>
    </div>

    <!-- 모달 -->
    <div class="modal-overlay" id="shareModal">
        <div class="modal-content">
            <button class="modal-close" onclick="closeModal()">×</button>
            <div class="modal-header">
                <div class="modal-title">공유하기</div>
            </div>
            <div class="share-grid">
                <div class="share-card" onclick="shareKakao()">
                    <div class="share-card-icon kakao">💬</div>
                    <div class="share-card-text">카카오톡</div>
                </div>
                <div class="share-card" onclick="shareFacebook()">
                    <div class="share-card-icon facebook">f</div>
                    <div class="share-card-text">페이스북</div>
                </div>
                <div class="share-card" onclick="shareTwitter()">
                    <div class="share-card-icon twitter">🐦</div>
                    <div class="share-card-text">트위터</div>
                </div>
                <div class="share-card" onclick="copyLink()">
                    <div class="share-card-icon link">🔗</div>
                    <div class="share-card-text">링크 복사</div>
                </div>
            </div>
        </div>
    </div>

    <!-- 토스트 -->
    <div class="toast" id="toast"></div>

    <script>
        // 드롭다운 토글
        function toggleDropdown() {
            const dropdown = document.getElementById('shareDropdown');
            dropdown.classList.toggle('active');
        }

        // 모달 열기/닫기
        function openModal() {
            document.getElementById('shareModal').classList.add('active');
        }

        function closeModal() {
            document.getElementById('shareModal').classList.remove('active');
        }

        // 공유 기능들
        function shareKakao() {
            showToast('카카오톡으로 공유했습니다!');
            closeDropdownAndModal();
        }

        function shareFacebook() {
            const url = encodeURIComponent(window.location.href);
            window.open(`https://www.facebook.com/sharer/sharer.php?u=${url}`, '_blank', 'width=600,height=400');
            closeDropdownAndModal();
        }

        function shareTwitter() {
            const url = encodeURIComponent(window.location.href);
            const text = encodeURIComponent('이 글을 확인해보세요!');
            window.open(`https://twitter.com/intent/tweet?url=${url}&text=${text}`, '_blank', 'width=600,height=400');
            closeDropdownAndModal();
        }

        function copyLink() {
            navigator.clipboard.writeText(window.location.href);
            showToast('링크가 복사되었습니다!');
            closeDropdownAndModal();
        }

        function simpleShare() {
            navigator.clipboard.writeText(window.location.href);
            showToast('링크가 복사되었습니다!');
        }

        // 토스트 메시지
        function showToast(message) {
            const toast = document.getElementById('toast');
            toast.textContent = message;
            toast.classList.add('show');
            
            setTimeout(() => {
                toast.classList.remove('show');
            }, 3000);
        }

        function closeDropdownAndModal() {
            document.getElementById('shareDropdown').classList.remove('active');
            document.getElementById('shareModal').classList.remove('active');
        }

        // 외부 클릭 시 드롭다운 닫기
        document.addEventListener('click', function(e) {
            if (!e.target.closest('.button-container')) {
                document.getElementById('shareDropdown').classList.remove('active');
            }
        });

        // 모달 배경 클릭 시 닫기
        document.getElementById('shareModal').addEventListener('click', function(e) {
            if (e.target === this) {
                closeModal();
            }
        });
    </script>
</body>
</html>