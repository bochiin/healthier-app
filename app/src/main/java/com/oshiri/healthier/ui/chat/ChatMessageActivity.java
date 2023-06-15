package com.oshiri.healthier.ui.chat;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.oshiri.healthier.R;
import com.oshiri.healthier.databinding.ActivityChatMessageBinding;
import com.oshiri.healthier.domain.vo.ChatVO;
import com.oshiri.healthier.domain.vo.DoctorVO;
import com.oshiri.healthier.domain.vo.MessageVO;
import com.oshiri.healthier.domain.vo.UserVO;

import org.json.JSONException;
import org.json.JSONObject;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import ua.naiksoftware.stomp.Stomp;
import ua.naiksoftware.stomp.StompClient;

public class ChatMessageActivity extends AppCompatActivity {


    private ActivityChatMessageBinding binding;

    private RecyclerView messagesRecyclerView;
    private ChatAdapter adapter;

    private StompClient mStompClient;

    @SuppressLint("CheckResult")
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();

        ActivityChatMessageBinding binding = ActivityChatMessageBinding.inflate(getLayoutInflater());
        ChatViewModel chatViewModel = new ViewModelProvider(this).get(ChatViewModel.class);
        setContentView(binding.getRoot());

        messagesRecyclerView = findViewById(R.id.messages_recycler_view);

        ImageButton sendMessageButton = findViewById(R.id.button_send_message);
        ImageButton backButton = findViewById(R.id.back_button_chat);
        EditText messageBox = findViewById(R.id.message_box);

        Context context = getApplicationContext();
        UserVO user = (UserVO) getIntent().getExtras().getSerializable(UserVO.ID_KEY);
        UserVO doctor = (UserVO) getIntent().getExtras().getSerializable(DoctorVO.ID_KEY);
        binding.doctorName.setText(doctor.getName());
        backButton.setOnClickListener(view -> finish());

        List<MessageVO> messages = new ArrayList<>();

        adapter = new ChatAdapter(context, messages, user);
        messagesRecyclerView.setAdapter(adapter);
        messagesRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        chatViewModel.loadOldMessages(context, binding.getRoot(), user, doctor, chat -> {
            messages.addAll(chat.getMessages());
            messages.sort(Comparator.comparing(MessageVO::getId));
            adapter.notifyDataSetChanged();

            mStompClient = Stomp.over(Stomp.ConnectionProvider.OKHTTP, "ws://192.168.0.106:8080/ws");
            mStompClient.connect();

            mStompClient.topic("/chat/messages/" + user.getEmail()).subscribe(
                    topicMessage -> runOnUiThread(() -> {
                        Log.i("STOMP CLIENT", topicMessage.getPayload());
                        JSONObject jsonObject = null;
                        try {
                            jsonObject = new JSONObject(topicMessage.getPayload());
                            String content = jsonObject.getString("content");
                            String timeSent = jsonObject.getString("timeSent");

                            MessageVO message = new MessageVO(content, timeSent, doctor, chat);
                            updateChat(messages, message);

                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }
                    })
            );

            sendMessageButton.setOnClickListener(chatViewModel.sendMessage(messageBox, user, adapter, messages, mStompClient, doctor, chat));
        });

    }

    public void updateChat(List<MessageVO> messages, MessageVO newMessage){
        messages.add(newMessage);
        adapter.notifyDataSetChanged();
    }

    @Override
    public void onStart() {
        super.onStart();
        adapter.notifyDataSetChanged();
    }

    @Override
    public void onStop() {
        super.onStop();
        if(messagesRecyclerView!=null)
            adapter.notifyDataSetChanged();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        mStompClient.disconnect();
    }
}
