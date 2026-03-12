package com.chat.app.controller;

import com.chat.app.entity.Message;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {

    @MessageMapping("/message") // client will send his message to this url
    @SendTo("/topic/return-to") // All those who have subscribed to this url can see this message
    public Message getContent(@RequestBody Message message)
    {
        try
        {
            Thread.sleep(2);
        }
        catch (InterruptedException e)
        {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        return message;
    }
}
