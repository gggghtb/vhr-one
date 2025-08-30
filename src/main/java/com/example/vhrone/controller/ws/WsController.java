package com.example.vhrone.controller.ws;

import com.example.vhrone.model.ChatMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.security.Principal;
import java.util.Date;

@Controller
public class WsController {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/ws/chat")
    public void handleChat(Principal principal, ChatMessage message) {
        String fromUser = principal.getName();
        
        // 确保消息的发送者字段正确设置
        if (message.getFrom() == null || message.getFrom().isEmpty()) {
            message.setFrom(fromUser);
        }
        
        message.setCreateTime(new Date());
        
        System.out.println("[WsController] 收到消息: from=" + message.getFrom() + 
                          ", to=" + message.getTo() + 
                          ", content=" + message.getContent());
        
        // 发送消息给目标用户
        messagingTemplate.convertAndSendToUser(message.getTo(), "/queue/chat", message);
        
        System.out.println("[WsController] 消息已发送给用户: " + message.getTo());
    }
}