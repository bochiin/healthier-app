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
}
