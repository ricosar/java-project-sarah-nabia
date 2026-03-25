package websockets_java_project.websocket_project.controllers;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;

import websockets_java_project.websocket_project.beans.Message;
import websockets_java_project.websocket_project.beans.OutputMessage;

@Controller
public class MessageController {

   private final SimpMessagingTemplate messagingTemplate;
   //lets you send as many messages as you want from the method
    public MessageController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }
	    

    @MessageMapping("/chat")
    public void send(Message message) throws Exception {
        String time = new SimpleDateFormat("HH:mm").format(new Date());

        //Send the user's message
        OutputMessage userMessage = new OutputMessage(message.getFrom(), message.getText(), time);
        messagingTemplate.convertAndSend("/topic/messages", userMessage);

        ObjectMapper mapper = new ObjectMapper();
        String userJson = mapper.writeValueAsString(userMessage);
        System.out.println("Sending User JSON: " + userJson);
        
        Thread.sleep(1000);
        //Send automatic bot reply
        OutputMessage botMessage = new OutputMessage(
                "Bot",
                "You said: " + message.getText(),
                new SimpleDateFormat("HH:mm").format(new Date())
        );
        //convert and send method automatically converts your java object to JSON before sending it to STOMP/WebSocket clients.
        messagingTemplate.convertAndSend("/topic/messages", botMessage); ///topic/messages is the destination where the server broadcasts messages
    }
}