package ca.sheridancollege.ricos.websockets_demo.beans;

//the service will process it by creating a greeting and publishing that greeting on a separate queue to which the client is subscribed. 
public class Greeting {

  private String content;

  public Greeting() {
  }

  public Greeting(String content) {
    this.content = content;
  }

  public String getContent() {
    return content;
  }

}