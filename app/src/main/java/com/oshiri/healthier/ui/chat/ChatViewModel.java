package com.oshiri.healthier.ui.chat;

import android.content.Context;
import android.view.View;
import android.widget.EditText;

import androidx.lifecycle.ViewModel;

import com.oshiri.healthier.domain.useCases.GetCreateChat;
import com.oshiri.healthier.domain.useCases.SendMessageUseCase;
import com.oshiri.healthier.domain.vo.MessageVO;
import com.oshiri.healthier.domain.vo.UserVO;

import org.json.JSONException;

import java.util.List;

public class ChatViewModel extends ViewModel {

    private final SendMessageUseCase sendMessageUseCase = new SendMessageUseCase();
    private final GetCreateChat getCreateChat = new GetCreateChat();

    public void loadOldMessages(Context context, View view, UserVO userVO, UserVO doctorVO, List<MessageVO> messages){
        getCreateChat.invoke(context, view, userVO, doctorVO, messages::addAll);
    }

    public View.OnClickListener sendMessage(EditText messageBox, UserVO user, ChatAdapter adapter,
                                            View view, Context context, List<MessageVO> messages) {
        return v -> {
            try {

                String contentMessage = messageBox.getText().toString();
                if (!contentMessage.isEmpty()) {
                    sendMessageUseCase.invoke(contentMessage, user, view, context, callback -> {
                        messages.add(callback.get(0));
                        adapter.notifyDataSetChanged();
                    });
                }
                messageBox.setText(null);

            } catch (JSONException e) {
                System.out.println(e.getMessage());
            }
        };
    }
}