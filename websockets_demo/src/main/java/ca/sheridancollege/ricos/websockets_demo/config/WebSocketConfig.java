package ca.sheridancollege.ricos.websockets_demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker //@EnableWebSocketMessageBroker enables WebSocket message handling, backed by a message broker.
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

	//WebSocketConfig tells Spring to accept WebSocket connections at /gs-guide-websocket (via registerStompEndpoints()). This is the handshake point - client and server agree to talk here.
	
//The configureMessageBroker() method implements the default method in WebSocketMessageBrokerConfigurer to configure the message broker. 
  @Override
  public void configureMessageBroker(MessageBrokerRegistry config) {
    config.enableSimpleBroker("/topic"); //Creates an in-memory message broker that handles destinations starting with /topic
    config.setApplicationDestinationPrefixes("/app"); //any message arriving at a destination starting with /app should be routed to a @MessageMapping controller method.
  }

  //The registerStompEndpoints() method registers the /gs-guide-websocket endpoint for websocket connections.
  @Override
  public void registerStompEndpoints(StompEndpointRegistry registry) {
    registry.addEndpoint("/gs-guide-websocket");
  }

}