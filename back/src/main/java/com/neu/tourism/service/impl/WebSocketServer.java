package com.neu.tourism.service.impl;

import jakarta.websocket.OnClose;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@ServerEndpoint("/chat/{clientId}/{targetId}")
@Component
public class WebSocketServer {

    // 使用线程安全的 ConcurrentHashMap 以支持多线程访问
    private static Map<String, Session> sessionMap = new ConcurrentHashMap<>();

    @OnOpen
    public void onOpen(Session session, @PathParam("clientId") String clientId, @PathParam("targetId") String targetId) {
        System.out.println("与客户端 " + clientId + " 建立连接，目标ID: " + targetId);
        sessionMap.put(clientId, session);
    }

    @OnMessage
    public void onMessage(String message, @PathParam("clientId") String clientId, @PathParam("targetId") String targetId) {
        System.out.println("接收到 " + clientId + " 的消息: " + message);
        sendToClient(clientId, targetId, message);
    }

    @OnClose
    public void onClose(@PathParam("clientId") String clientId) {
        System.out.println("客户端 " + clientId + " 断开连接");
        sessionMap.remove(clientId);
    }

    private void sendToClient(String clientId, String targetId, String message) {
        Session targetSession = sessionMap.get(targetId);
        if (targetSession == null) {
            System.out.println("目标客户端 " + targetId + " 不在线");
        } else {
            try {
                System.out.println("向 " + targetId + " 发送消息: " + message);
                // 只发送消息本身，不包括 clientId
                targetSession.getBasicRemote().sendText(message);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
