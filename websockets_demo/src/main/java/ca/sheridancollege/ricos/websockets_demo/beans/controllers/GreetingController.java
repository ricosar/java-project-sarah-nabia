package ca.sheridancollege.ricos.websockets_demo.beans.controllers;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.util.HtmlUtils;

import ca.sheridancollege.ricos.websockets_demo.beans.Greeting;
import ca.sheridancollege.ricos.websockets_demo.beans.HelloMessage;

//In Spring’s approach to working with STOMP messaging, STOMP messages can be routed to @Controller classes. For example, the GreetingController (from src/main/java/com/example/messagingstompwebsocket/GreetingController.java) is mapped to handle messages to the /hello destination
@Controller
public class GreetingController {

//annotation ensures that, if a message is sent to the /hello destination, the greeting() method is called.
  @MessageMapping("/hello")
  @SendTo("/topic/greetings")  //the return value is broadcast to all subscribers of /topic/greetings, as specified in the @SendTo
  public Greeting greeting(HelloMessage message) throws Exception {
    Thread.sleep(1000); // simulated delay
    return new Greeting("Hello, " + HtmlUtils.htmlEscape(message.getName()) + "!"); //returns a greeting object
  }

}
