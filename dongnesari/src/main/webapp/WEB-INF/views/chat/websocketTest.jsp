<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8"/>
<title>웹소켓 사용 예제</title>
</head>
<body>
	<label for="userName">접속자 이름: </label><input type="text" id="userName" value="">
	<button type="button" id="connBtn" onclick="connect()">(재)연결</button>
	<button type="button" id="disConnBtn" disabled="disabled">접속끊기</button>
	<br>
	<hr align="left" width="410px">

    <!-- 메시지 표시 영역 -->
    <textarea id="messageTextArea" readonly="readonly" rows="10" cols="55"></textarea><br>

    <!-- 송신 메시지 텍스트박스 -->
    <input type="text" id="messageText" size="45">

    <!-- 송신 버튼 -->
    <button type="button">보내기</button>

<script>

/*
 	1. 웹소컷(WebSocket)에 대하여...
 	
 	웹소켓은 클라이언트와 서버 간에 실시간 양방향 통신을 가능하게 하는 고급 기술이다.
 	기존의 HTTP 프로토콜과 달리 웹소켓은 한번의 핸드쉐이크를 통해 연결이 설정되면 서버와
 	클라이언트가 언제든지 데이터를 주고 받을 수 있다.
 	
 	2. 웹소켓의 주요 특징
 	
 	- 양방향 통신 : 클라이언트와 서버가 동시에 데이터를 송수신할 수 있다.
 	- 지속적인 연결 : 핸드쉐이크 후 연결이 유지되며, 데이터를 실시간으로 주고 받을 수 있다.
 	- 낮은 오버헤드 : HTTP 요청/응답과 달리 추가적인 헤더가 필요하지 않아 작은 데이터를 
 	              빈번하게 전송해야 하는 환경에서 유리하다.
 	
 */
 
	// 웹소켓 객체변수 선언
	var webSocket;
	
	// 웹소켓 접속하기
	function connect(){
		
		const userName =  document.getElementById("userName").value;
		
		//console.log('userName : ', userName);
		
		if(userName.trim().length === 0){
			alert('접속자 이름을 입력해 주세요.');
			return;
		}
		
		/*
		
		웹소켓 객체의 readyState 값에 대하여...
		
		- CONNECTING = 0 (아직 연결이 안된(연결중)인 상태)
		- OPEN = 1 (연결이 되어 통신이 가능한 상태)
		- CLOSING = 2 (연결 종료가 실행 중인 상태)
		- CLOSED = 3 (연결이 종료된 상태)
		
		*/
		
		if(webSocket && webSocket.readyState !== 3){
			disConnect(); // 기존 연결 끊기
			
		}
		
		// 웹소켓 연결 및 이벤트 핸들러 등록하기
		// 웹소켓 URI 주소 : ws://호스트주소:포트번호/컨텍스트이름/웹소켓서비스명
		webSocket = new WebSocket("ws://" + location.host + "<%=request.getContextPath() %>/chat.do");
		
		// 웹소켓 연결 되었을 때...
		webSocket.onopen = (e) => {
			displayChatMessage("웹소켓이 연결되었습니다.");
			
			// 접속끊기 버튼 활성화
			document.getElementById("disConnBtn").disabled = false;
			
		};
		
		webSocket.onmessage = function(event){
			const receiveMsg = event.data;
			displayChatMessage(receiveMsg);
		};
		

	} //connect()
	
		// 대화창에 메시지 출력하기
		function displayChatMessage(msg){
			
			const taEl = document.getElementById("messageTextArea");
			
			taEl.value += msg + "\n";
			
			// 스크롤 맨아래로 내리기
			taEl.scrollTop = taEl.scrollHeight;

		}
	
	
	// 접속 끊기
	function disConnect(){
		webSocket.close(); // 기존 소켓 연결 끊기
		
		displayChatMessage('웹소켓 연결이 종료되었습니다.');
		
		// 접속끊기 버튼 비활성화
		document.getElementById("disConnBtn").disabled = true;
		
	}
	
	//메시지 보내기
	function sendMessage(){
		const input = document.getElementById("messageText");
		const message = input.value.trim();
		const userName = document.getElementById("userName").value.trim();
		
		if(message.length === 0){
			alert("메시지를 입력하세요.");
			return;
		}
		
		if(webSocket && webSocket.readyState === 1){
			const payload = userName + "||" + message; //문자열로 합치기
			
			webSocket.send(payload);  
			input.value="";
		}else {
			alert(" 웹소켓이 연결되어 있지 않습니다. ");
		}
	}
	
	//보내기 버튼에 이벤트 연결
	document.querySelector("button[type='button']:last-of-type").addEventListener("click", sendMessage);
	
	
	
	

</script>    
</body>
</html>