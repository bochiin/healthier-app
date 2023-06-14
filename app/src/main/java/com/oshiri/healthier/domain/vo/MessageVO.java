package com.oshiri.healthier.domain.vo;

public class MessageVO {

    private String content;
    private String timeSent;

    private UserVO userSent;

    public MessageVO(String content, String timeSent, UserVO userSent) {
        this.content = content;
        this.timeSent = timeSent;
        this.userSent = userSent;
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
