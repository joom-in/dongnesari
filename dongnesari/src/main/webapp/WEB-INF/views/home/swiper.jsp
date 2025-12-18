<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>메인 배너 슬라이드</title>
    <!-- Swiper CSS -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/Swiper/10.3.1/swiper-bundle.min.css">
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', 'Noto Sans KR', sans-serif;
            /* background-color: #f8f9fa; */
        }

        /* 메인 배너 컨테이너 */
        .main-banner {
            width: 100%;
            max-width: 1200px;  /* 1200px */
            margin: 0 auto;
            position: relative;
            background: white;
            border-radius: 12px;
            overflow: hidden;
            box-shadow: 0 4px 20px rgba(0,0,0,0.08);
        }

        .swiper {
            width: 100%;
            height: 360px;
        }

        .swiper-slide {
            position: relative;
            overflow: hidden;
            cursor: pointer;
        }

        /* 슬라이드 배경 이미지 */
        .slide-bg {
            width: 100%;
            height: 100%;
            background-size: cover;
            background-position: center;
            background-repeat: no-repeat;
            position: relative;
        }

        /* 개별 슬라이드 배경 */
        .slide-bg.slide-1 {
            background-image: url('https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=1200&h=400&fit=crop&crop=center');
        }

        .slide-bg.slide-2 {
            background-image: url('https://images.unsplash.com/photo-1551632811-561732d1e306?w=1200&h=400&fit=crop&crop=center');
        }

        .slide-bg.slide-3 {
            background-image: url('https://images.unsplash.com/photo-1504307651254-35680f356dfd?w=1200&h=400&fit=crop&crop=center');
        }

        .slide-bg.slide-4 {
            background-image: url('https://images.unsplash.com/photo-1586953208448-b95a79798f07?w=1200&h=400&fit=crop&crop=center');
        }

        /* 오버레이 */
        .slide-overlay {
            position: absolute;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background: linear-gradient(90deg, rgba(0,0,0,0.6) 0%, rgba(0,0,0,0.3) 60%, rgba(0,0,0,0.1) 100%);
            z-index: 1;
        }

        /* 슬라이드 콘텐츠 */
        .slide-content {
            position: absolute;
            left: 60px;
            top: 50%;
            transform: translateY(-50%);
            z-index: 2;
            color: white;
            max-width: 500px;
        }

        .slide-category {
            display: inline-block;
            background: rgba(255,255,255,0.9);
            color: #333;
            padding: 6px 14px;
            border-radius: 20px;
            font-size: 12px;
            font-weight: 600;
            margin-bottom: 16px;
            letter-spacing: -0.3px;
        }

        .slide-title {
            font-size: 32px;
            font-weight: 700;
            line-height: 1.2;
            margin-bottom: 12px;
            text-shadow: 0 2px 8px rgba(0,0,0,0.3);
            letter-spacing: -0.5px;
        }

        .slide-subtitle {
            font-size: 16px;
            opacity: 0.95;
            margin-bottom: 24px;
            line-height: 1.4;
            text-shadow: 0 1px 4px rgba(0,0,0,0.3);
        }

        .slide-cta {
            display: inline-flex;
            align-items: center;
            background: #f16203; /* #ff6f0f, #007bff */ 
            color: white;
            padding: 12px 24px;
            border-radius: 6px;
            text-decoration: none;
            font-weight: 600;
            font-size: 14px;
            transition: all 0.3s ease;
            box-shadow: 0 4px 12px rgba(241, 98, 3, 0.3); /*  0 4px 12px rgba(0,123,255,0.3) */
        }

        .slide-cta:hover {
            background: #0056b3;
            transform: translateY(-2px);
            box-shadow: 0 6px 20px rgba(0,123,255,0.4);
        }

        .slide-cta::after {
            content: '→';
            margin-left: 8px;
            transition: transform 0.3s ease;
        }

        .slide-cta:hover::after {
            transform: translateX(4px);
        }

        /* 네비게이션 버튼 */
        .swiper-button-next,
        .swiper-button-prev {
            width: 48px;
            height: 48px;
            background: rgba(255,255,255,0.9);
            border-radius: 50%;
            color: #333;
            box-shadow: 0 4px 12px rgba(0,0,0,0.15);
            transition: all 0.3s ease;
        }

        .swiper-button-next:hover,
        .swiper-button-prev:hover {
            background: white;
            transform: scale(1.1);
            box-shadow: 0 6px 20px rgba(0,0,0,0.2);
        }

        .swiper-button-next::after,
        .swiper-button-prev::after {
            font-size: 18px;
            font-weight: 600;
        }

        /* 페이지네이션 */
        .swiper-pagination {
            bottom: 24px;
            left: 60px;
            width: auto;
            text-align: left;
        }

        .swiper-pagination-bullet {
            width: 8px;
            height: 8px;
            background: rgba(255,255,255,0.5);
            border-radius: 50%;
            margin: 0 6px;
            transition: all 0.3s ease;
            opacity: 1;
        }

        .swiper-pagination-bullet-active {
            background: white;
            width: 24px;
            border-radius: 4px;
        }

        /* 프로그레스 바 */
        .slide-progress {
            position: absolute;
            bottom: 0;
            left: 0;
            width: 100%;
            height: 3px;
            background: rgba(255,255,255,0.2);
            z-index: 3;
        }

        .progress-fill {
            height: 100%;
            background: #969696; /* #007bff, #ff6f0f */
            width: 0;
            transition: width 0.1s linear;
        }

        /* 슬라이드별 개별 스타일 제거 */

        /* 컨트롤 버튼 */
        .banner-controls {
            position: absolute;
            top: 20px;
            right: 20px;
            z-index: 10;
            display: flex;
            gap: 8px;
        }

        .control-button {
            width: 36px;
            height: 36px;
            background: rgba(0,0,0,0.5); 
            border: none;
            border-radius: 6px;
            color: white;
            cursor: pointer;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 14px;
            transition: all 0.3s ease;
        }

        .control-button:hover {
            background: rgba(0,0,0,0.7);
            transform: scale(1.1);
        }

        /* 반응형 디자인 */
        @media (max-width: 768px) {
            .swiper {
                height: 280px;
            }
            
            .slide-content {
                left: 30px;
                right: 30px;
                max-width: none;
            }
            
            .slide-title {
                font-size: 24px;
            }
            
            .slide-subtitle {
                font-size: 14px;
            }
            
            .swiper-pagination {
                left: 30px;
                bottom: 20px;
            }
            
            .banner-controls {
                top: 15px;
                right: 15px;
            }
        }

        @media (max-width: 480px) {
            .swiper {
                height: 240px;
            }
            
            .slide-content {
                left: 20px;
                right: 20px;
            }
            
            .slide-title {
                font-size: 20px;
            }
            
            .swiper-button-next,
            .swiper-button-prev {
                width: 40px;
                height: 40px;
            }
        }
    </style>
</head>
<body>
	<!-- 전체 슬라이더를 감싸는 외부 컨테이너(슬라이드+버튼+프로그레스바) -->
    <div class="main-banner"> 
    	<!-- 최상위 슬라이더 래퍼 -->
        <div class="swiper banner-swiper">
        	<!-- Swiper에서 슬라이드들을 묶을 래퍼 -->
            <div class="swiper-wrapper">
            
                <!-- 슬라이드 1 - 동네소식 -->
                <div class="swiper-slide">
                    <div class="slide-bg slide-1">
                        <div class="slide-overlay"></div> <!-- 슬라이드 위에 반투명 오버레이 -->
                        <div class="slide-content">
                            <span class="slide-category">📢 동네소식</span>
                            <h2 class="slide-title">동네살이 여름맞이<br>대청소 캠페인</h2>
                            <p class="slide-subtitle">우리 동네를 더 깨끗하게 만들어요.<br>이웃들과 함께하는 의미있는 시간!</p>
                            <a href="${pageContext.request.contextPath}/board/list?board_name=소식" class="slide-cta">참여하기</a>
                        </div>
                    </div>
                </div>

                <!-- 슬라이드 2 - 소모임 -->
                <div class="swiper-slide">
                    <div class="slide-bg slide-2">
                        <div class="slide-overlay"></div>
                        <div class="slide-content">
                            <span class="slide-category">🚶‍♂️ 소모임</span>
                            <h2 class="slide-title">주말 등산 모임<br>새 멤버 모집</h2>
                            <p class="slide-subtitle">건강한 취미생활을 함께해요.<br>매주 토요일 오전 8시 출발</p>
                            <a href="${pageContext.request.contextPath}/group/list" class="slide-cta">가입하기</a>
                        </div>
                    </div>
                </div>

                <!-- 슬라이드 3 - 시설신고 -->
                <div class="swiper-slide">
                    <div class="slide-bg slide-3">
                        <div class="slide-overlay"></div>
                        <div class="slide-content">
                            <span class="slide-category">🛠️ 시설신고</span>
                            <h2 class="slide-title">우리 동네 시설<br>문제점 신고하기</h2>
                            <p class="slide-subtitle">더 나은 동네 환경을 만들어요.<br>작은 관심이 큰 변화를 만듭니다</p>
                            <a href="${pageContext.request.contextPath}/board/write?board_name=시설신고" class="slide-cta">신고하기</a>
                        </div>
                    </div>
                </div>

                <!-- 슬라이드 4 - 중고거래 -->
                <div class="swiper-slide">
                    <div class="slide-bg slide-4">
                        <div class="slide-overlay"></div>
                        <div class="slide-content">
                            <span class="slide-category">💰 중고거래</span>
                            <h2 class="slide-title">이웃과 함께하는<br>착한 중고거래</h2>
                            <p class="slide-subtitle">필요한 것은 나누고, 안 쓰는 것은 팔고.<br>믿을 수 있는 이웃간 거래</p>
                            <a href="${pageContext.request.contextPath}/board/list?board_name=중고거래" class="slide-cta">둘러보기</a>
                        </div>
                    </div>
                </div>
            </div>
            
            <!-- 네비게이션 -->
            <div class="swiper-button-next"></div>
            <div class="swiper-button-prev"></div>
            
            <!-- 페이지네이션 -->
            <div class="swiper-pagination"></div>
        </div>

        <!-- 컨트롤 버튼 -->
        <div class="banner-controls">
            <button class="control-button" id="playPause" title="자동재생 정지/시작">⏸</button>
        </div>

        <!-- 프로그레스 바 -->
        <div class="slide-progress">
            <div class="progress-fill" id="progressFill"></div>
        </div>
    </div>

    <!-- Swiper JS -->
    <script src="https://cdnjs.cloudflare.com/ajax/libs/Swiper/10.3.1/swiper-bundle.min.js"></script>
    <script>
        // 전역 변수
        let isAutoplayActive = true;
        let progressInterval;
        let swiper;

        // Swiper 초기화
        document.addEventListener('DOMContentLoaded', function() {
            swiper = new Swiper('.banner-swiper', {
                // 기본 설정
                loop: true,
                autoplay: {
                    delay: 5000,
                    disableOnInteraction: false,
                    pauseOnMouseEnter: true,
                },
                speed: 1000,
                
                // 이펙트
                effect: 'slide',
                slidesPerView: 1,
                spaceBetween: 0,
                
                // 네비게이션
                navigation: {
                    nextEl: '.swiper-button-next',
                    prevEl: '.swiper-button-prev',
                },
                
                // 페이지네이션
                pagination: {
                    el: '.swiper-pagination',
                    clickable: true,
                    dynamicBullets: false,
                },
                
                // 키보드 제어
                keyboard: {
                    enabled: true,
                    onlyInViewport: true,
                },
                
                // 접근성
                a11y: {
                    prevSlideMessage: '이전 슬라이드',
                    nextSlideMessage: '다음 슬라이드',
                    firstSlideMessage: '첫 번째 슬라이드',
                    lastSlideMessage: '마지막 슬라이드',
                },
                
                // 이벤트 콜백
                on: {
                    init: function() {
                        startProgressBar();
                    },
                    slideChange: function() {
                        resetProgressBar();
                        if (isAutoplayActive) {
                            startProgressBar();
                        }
                    },
                    autoplayStart: function() {
                        startProgressBar();
                    },
                    autoplayStop: function() {
                        stopProgressBar();
                    }
                }
            });

            // 자동재생 제어 버튼
            initPlayPauseButton();
        });

        // 자동재생 제어 버튼 초기화
        function initPlayPauseButton() {
            const playPauseBtn = document.getElementById('playPause');
            
            playPauseBtn.addEventListener('click', function() {
                if (isAutoplayActive) {
                    swiper.autoplay.stop();
                    this.innerHTML = '▶';
                    this.title = '자동재생 시작';
                    isAutoplayActive = false;
                    stopProgressBar();
                } else {
                    swiper.autoplay.start();
                    this.innerHTML = '⏸';
                    this.title = '자동재생 정지';
                    isAutoplayActive = true;
                    startProgressBar();
                }
            });
        }

        // 프로그레스 바 시작
        function startProgressBar() {
            const progressFill = document.getElementById('progressFill');
            let width = 0;
            const duration = 5000; // autoplay delay와 동일
            const increment = 100 / (duration / 50);
            
            progressInterval = setInterval(() => {
                width += increment;
                if (width >= 100) {
                    width = 100;
                    clearInterval(progressInterval);
                }
                progressFill.style.width = width + '%';
            }, 50);
        }

        // 프로그레스 바 정지
        function stopProgressBar() {
            if (progressInterval) {
                clearInterval(progressInterval);
            }
        }

        // 프로그레스 바 리셋
        function resetProgressBar() {
            const progressFill = document.getElementById('progressFill');
            progressFill.style.width = '0%';
            stopProgressBar();
        }

        // 슬라이드 클릭 이벤트
        document.querySelectorAll('.swiper-slide').forEach(slide => {
            slide.addEventListener('click', function() {
                const link = this.querySelector('.slide-cta');
                if (link) {
                    // 실제 링크로 이동하거나 이벤트 처리
                    console.log('슬라이드 클릭:', link.href);
                }
            });
        });

        // 접근성을 위한 키보드 이벤트
        document.addEventListener('keydown', function(e) {
            if (e.key === ' ' || e.key === 'Spacebar') {
                e.preventDefault();
                document.getElementById('playPause').click();
            }
        });
    </script>
</body>
</html>