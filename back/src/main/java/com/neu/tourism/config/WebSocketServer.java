package com.neu.tourism.config;

import com.neu.tourism.entity.ChatMessage;
import com.neu.tourism.service.ChatMessageService;
import jakarta.annotation.Resource;
import jakarta.websocket.*;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

@ServerEndpoint("/chat/{clientId}/{targetId}")
public class WebSocketServer {

    private static final ConcurrentHashMap<String, Session> clients = new ConcurrentHashMap<>();

    private String clientId;  // 当前连接的客户端 ID
    private String targetId;  // 目标客户端 ID

    @Resource
    private ChatMessageService chatMessageService;  // 注入服务层

    // 连接时触发
    @OnOpen
    public void onOpen(Session session, @PathParam("clientId") String clientId, @PathParam("targetId") String targetId) {
        this.clientId = clientId;
        this.targetId = targetId;

        // 保存当前连接的客户端会话
        clients.put(clientId, session);
        System.out.println("与客户端 " + clientId + " 建立连接，目标客户端 " + targetId);
    }

    // 收到消息时触发
    @OnMessage
    public void onMessage(String message, Session session) {
        System.out.println("接收到 " + clientId + " 的消息: " + message);
        try {
            // 解析消息内容（假设是 JSON 格式）
            ChatMessage chatMessage = parseMessage(message);

            // 存储聊天消息到数据库
            chatMessageService.save(chatMessage);

            // 发送消息给目标用户
            sendMessageToTarget(chatMessage);
        } catch (IOException e) {
            System.out.println("消息发送失败：" + e.getMessage());
        }
    }

    // 连接关闭时触发
    @OnClose
    public void onClose(Session session) {
        clients.remove(clientId);
        System.out.println("客户端 " + clientId + " 断开连接");
    }

    // 错误时触发
    @OnError
    public void onError(Session session, Throwable error) {
        System.out.println("发生错误：" + error.getMessage());
        error.printStackTrace();
    }

    // 解析 WebSocket 消息并构造 ChatMessage 对象
    private ChatMessage parseMessage(String message) {
        ChatMessage chatMessage = new ChatMessage();
        chatMessage.setClientId(Long.parseLong(clientId));
        chatMessage.setTargetId(Long.parseLong(targetId));
        chatMessage.setContent(message);  // 假设消息内容是直接传递的
        chatMessage.setClientName("客户端 " + clientId);  // 您可以根据实际情况填充这些字段
        chatMessage.setTargetName("客户端 " + targetId);
        return chatMessage;
    }

    // 发送消息给目标客户端
    private void sendMessageToTarget(ChatMessage chatMessage) throws IOException {
        Session targetSession = clients.get(targetId);
        if (targetSession != null && targetSession.isOpen()) {
            targetSession.getBasicRemote().sendText(chatMessage.getContent());
            System.out.println("向 " + targetId + " 发送消息: " + chatMessage.getContent());
        } else {
            System.out.println("目标客户端 " + targetId + " 不在线");
        }
    }
}
