package com.oshiri.healthier.domain.useCases;

import android.content.Context;
import android.view.View;

import com.oshiri.healthier.data.chat.ChatDataSource;
import com.oshiri.healthier.data.health.ChatCallback;
import com.oshiri.healthier.domain.vo.MessageVO;
import com.oshiri.healthier.domain.vo.UserVO;

import org.json.JSONException;

import java.time.LocalDateTime;

public class SendMessageUseCase {

    private ChatDataSource chatDataSource = new ChatDataSource();

    public void invoke(String contentMessage, UserVO userVO, View view, Context context, ChatCallback chatCallback) throws JSONException {
        MessageVO message = new MessageVO(contentMessage, LocalDateTime.now(), userVO);

        chatDataSource.sendMessage(message, view, context, chatCallback);
    }
}
