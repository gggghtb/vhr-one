package com.example.vhrone.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

/**
 * WebSocket 配置类
 */
@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    /**
     * 注册 STOMP 协议的节点(endpoint), 并映射指定的 URL
     * @param registry StompEndpointRegistry
     */
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // 配置 WebSocket 的连接点，"/ws/endpointChat" 是前端将来要连接的服务端地址
        // withSockJS() 的作用是开启 SockJS 支持, 解决浏览器对 WebSocket 的兼容性问题
        registry.addEndpoint("/ws/endpointChat")
                .setAllowedOriginPatterns("*") // 允许本地不同端口页面连接
                .withSockJS();
    }

    /**
     * 配置消息代理 (Message Broker)
     * @param registry MessageBrokerRegistry
     */
    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // 配置一个或多个应用目标前缀。
        // 所有从前端发往后端的 STOMP 消息，其目标地址都应以 "/app" 开头。
        // 例如，前端发送消息到 "/app/ws/chat"，后端 WsController 里的 @MessageMapping("/ws/chat") 注解的方法就能接收到。
        registry.setApplicationDestinationPrefixes("/app");

        // 配置一个简单的消息代理，用于将消息广播给订阅了特定主题的客户端。
        // 这里配置了 "/queue" 和 "/topic" 两个前缀。
        // 前端可以订阅 "/queue/..." 或 "/topic/..." 开头的地址来接收来自服务端的消息。
        registry.enableSimpleBroker("/queue", "/topic");
    }
}
