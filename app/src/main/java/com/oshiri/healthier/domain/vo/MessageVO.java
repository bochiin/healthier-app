package com.oshiri.healthier.domain.vo;

import java.sql.Timestamp;
import java.time.LocalDateTime;

public class MessageVO {

    private String content;
    private LocalDateTime timeSent;

    private UserVO userSent;

    public MessageVO(String content, LocalDateTime timeSent, UserVO userSent) {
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

    public LocalDateTime getTimeSent() {
        return timeSent;
    }

    public void setTimeSent(LocalDateTime timeSent) {
        this.timeSent = timeSent;
    }

    public UserVO getUserSent() {
        return userSent;
    }

    public void setUserSent(UserVO userSent) {
        this.userSent = userSent;
    }
}
