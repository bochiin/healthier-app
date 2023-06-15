package com.oshiri.healthier.ui.chat;

import android.content.Context;
import android.view.View;
import android.widget.EditText;

import androidx.lifecycle.ViewModel;

import com.google.gson.Gson;
import com.oshiri.healthier.data.health.ChatCallback;
import com.oshiri.healthier.domain.useCases.GetCreateChat;
import com.oshiri.healthier.domain.useCases.SendMessageUseCase;
import com.oshiri.healthier.domain.vo.ChatVO;
import com.oshiri.healthier.domain.vo.MessageVO;
import com.oshiri.healthier.domain.vo.UserVO;


import java.time.LocalDateTime;
import java.util.List;

import ua.naiksoftware.stomp.StompClient;

public class ChatViewModel extends ViewModel {

    private final SendMessageUseCase sendMessageUseCase = new SendMessageUseCase();
    private final GetCreateChat getCreateChat = new GetCreateChat();

    public void loadOldMessages(Context context, View view, UserVO userVO, UserVO doctorVO, ChatCallback chatCallback){
        getCreateChat.invoke(context, view, userVO, doctorVO, chatCallback);
    }

    public View.OnClickListener sendMessage(EditText messageBox,
                                            UserVO user,
                                            ChatAdapter adapter,
                                            List<MessageVO> messages,
                                            StompClient stompClient,
                                            UserVO doctorVO, ChatVO chat) {
        return v -> {

            String contentMessage = messageBox.getText().toString();
            if (!contentMessage.isEmpty()) {

                ChatVO chatVO = new ChatVO();
                chatVO.setId(chat.getId());

                MessageVO message = new MessageVO(contentMessage, LocalDateTime.now().toString(), user, chatVO);

                messages.add(message);
                adapter.notifyDataSetChanged();

                String json = new Gson().toJson(message);

                stompClient.send("/app/sendMessage/" + doctorVO.getEmail(), json).subscribe();
            }

            messageBox.setText(null);
        };
    }
}