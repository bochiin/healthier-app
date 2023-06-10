package com.oshiri.healthier.ui.chat;

import android.view.View;
import android.widget.EditText;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.oshiri.healthier.domain.useCases.SendMessageUseCase;
import com.oshiri.healthier.domain.vo.MessageVO;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.UserVO;

import java.time.LocalDateTime;

public class ChatViewModel extends ViewModel {

    private final MutableLiveData<String> mText;
    private SendMessageUseCase sendMessageUseCase = new SendMessageUseCase();

    public ChatViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("Chat fragment");
    }
    
    public View.OnClickListener sendMessage(EditText messageBox, UserVO user) {
        return view -> {
            String contentMessage = messageBox.getText().toString();
            if (!contentMessage.isEmpty()) {
                sendMessageUseCase.invoke(contentMessage, user);
                messageBox.setText(null);
            }
        };
    }

    public LiveData<String> getText() {
        return mText;
    }
}