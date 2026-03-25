package websockets_java_project.websocket_project.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker //Turns on WebSocket + STOMP messaging support in Spring
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        config.enableSimpleBroker("/topic"); //client to server, any destination that starts with /topic is handled by springs in memory broker, it auto pushes to all subscribers, all clients subscribed to /topic get userMessage
        config.setApplicationDestinationPrefixes("/app"); //server to clients, broadcasts messages to all subscribed to /topic/messages any destination starting with /app is routed to server-side controller methods (@MessageMapping)
    }

    //defines where the client connects
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/chat");// This is the entry point for the WebSocket connection
        registry.addEndpoint("/chat").withSockJS(); 
    }
}