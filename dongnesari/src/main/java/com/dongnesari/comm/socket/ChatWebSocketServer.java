package com.dongnesari.comm.socket;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import jakarta.websocket.*;
import jakarta.websocket.server.ServerEndpoint;

@ServerEndpoint("/chat.do")
public class ChatWebSocketServer {

    // 접속 중인 사용자 목록 (세션 ID → 세션)
    private static final Map<String, Session> sessionMap = new ConcurrentHashMap<>();

    @OnOpen
    public void onOpen(Session session) {
        sessionMap.put(session.getId(), session);
        System.out.println("🟢 연결됨: " + session.getId());
        sendToAll("🟢 [알림] 새로운 사용자가 접속했습니다.");
    }

    
    @OnMessage
    public void onMessage(String message, Session senderSession) {
    	String[] parts = message.split("\\|\\|");
    	String sender = parts.length > 0 ? parts[0] : "익명";
    	String content = parts.length > 1 ? parts[1]: "(내용없음)";
    	
    	System.out.println("[" + sender + "] " + content);
    	
        for(Session session : sessionMap.values()) {
        	if(session.isOpen()) {
        		try {
        			session.getBasicRemote().sendText(sender + ": " + content);
        		}catch(IOException e) {
        			e.printStackTrace();
        		}
        	}
        }
        
    }

    @OnClose
    public void onClose(Session session) {
        sessionMap.remove(session.getId());
        System.out.println("🔴 연결 종료: " + session.getId());
        sendToAll("🔴 [알림] 사용자가 나갔습니다.");
    }

    @OnError
    public void onError(Session session, Throwable e) {
        System.out.println("⚠️ 에러 발생: " + e.getMessage());
    }

    // 전체 사용자에게 메시지 전송
    private void sendToAll(String message) {
        for (Session session : sessionMap.values()) {
            if (session.isOpen()) {
                try {
                    session.getBasicRemote().sendText(message);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
