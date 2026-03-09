package com.example.websocket_practice.config;

import com.example.websocket_practice.handler.handler;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

//config 는 어느 웹에서 어느 핸들러를 사용할지 결정함
@Configuration
@EnableWebSocket
public class config implements WebSocketConfigurer {
    private final handler handler;

    public config(handler handler) {
        this.handler = handler;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(handler, "/my-websocket").setAllowedOrigins("*");
    }

}
