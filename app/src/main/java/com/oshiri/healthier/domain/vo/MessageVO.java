package com.oshiri.healthier.domain.vo;

public class MessageVO {

    private String content;
    private String timeSent;

    private UserVO userSent;

    private Long id;
    private ChatVO chat;

    public MessageVO(String content, String timeSent, UserVO userSent, ChatVO chat) {
        this.content = content;
        this.timeSent = timeSent;
        this.userSent = userSent;
        this.chat = chat;
    }

    public MessageVO(Long id, String content, String timeSent, UserVO userSent, ChatVO chat) {
        this.content = content;
        this.timeSent = timeSent;
        this.userSent = userSent;
        this.chat = chat;
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTimeSent() {
        return timeSent;
    }

    public void setTimeSent(String timeSent) {
        this.timeSent = timeSent;
    }

    public UserVO getUserSent() {
        return userSent;
    }

    public void setUserSent(UserVO userSent) {
        this.userSent = userSent;
    }
}
