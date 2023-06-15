package com.oshiri.healthier.domain.vo;

import java.util.List;

public class ChatVO {

    private List<MessageVO> messages;

    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<MessageVO> getMessages() {
        return messages;
    }

    public void setMessages(List<MessageVO> messages) {
        this.messages = messages;
    }
}
