package com.example.websocket_practice.handler;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;

//핸들러는 클라이언트-서버 간 데이터를 실시간으로 이동(핸들) 해줌.
@Component
public class handler extends TextWebSocketHandler {

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws IOException {
        //TextMessage는 텍스트 담고 뺌
        String payload = message.getPayload();
        System.out.println(payload + "(client -> server)");

        TextMessage reply = new TextMessage(payload + "(server -> client)");

        //어느 세션(사용자) 인지 구분함 (세션은 연결 그 자체)
        session.sendMessage(reply);
    }

}
