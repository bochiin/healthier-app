package com.oshiri.healthier.ui.chat;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.EditText;

import androidx.lifecycle.ViewModel;

import com.google.gson.Gson;
import com.oshiri.healthier.domain.useCases.GetCreateChat;
import com.oshiri.healthier.domain.useCases.SendMessageUseCase;
import com.oshiri.healthier.domain.vo.MessageVO;
import com.oshiri.healthier.domain.vo.UserVO;


import java.time.LocalDateTime;
import java.util.List;

import ua.naiksoftware.stomp.StompClient;

public class ChatViewModel extends ViewModel {

    private final SendMessageUseCase sendMessageUseCase = new SendMessageUseCase();
    private final GetCreateChat getCreateChat = new GetCreateChat();

    public void loadOldMessages(Context context, View view, UserVO userVO, UserVO doctorVO, List<MessageVO> messages){
        getCreateChat.invoke(context, view, userVO, doctorVO, messages::addAll);
    }

    public View.OnClickListener sendMessage(EditText messageBox,
                                            UserVO user,
                                            ChatAdapter adapter,
                                            List<MessageVO> messages,
                                            StompClient stompClient,
                                            UserVO doctorVO) {
        return v -> {

            String contentMessage = messageBox.getText().toString();
            if (!contentMessage.isEmpty()) {

                MessageVO message = new MessageVO(contentMessage, LocalDateTime.now().toString(), user);

                user.setType("patient");

                messages.add(message);
                adapter.notifyDataSetChanged();
                String json = new Gson().toJson(message);
                Log.i("TESTE", json);

                stompClient.send("/app/sendMessage/" + doctorVO.getEmail(), json).subscribe();
            }

            messageBox.setText(null);
        };
    }
}