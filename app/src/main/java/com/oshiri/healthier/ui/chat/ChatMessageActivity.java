package com.oshiri.healthier.ui.chat;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.oshiri.healthier.R;
import com.oshiri.healthier.databinding.ActivityChatMessageBinding;
import com.oshiri.healthier.domain.vo.DoctorVO;
import com.oshiri.healthier.domain.vo.MessageVO;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.UserVO;
import com.oshiri.healthier.ui.login.LoginViewModel;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;

public class ChatMessageActivity extends AppCompatActivity {


    private ActivityChatMessageBinding binding;

    private ChatViewModel chatViewModel = new ChatViewModel();

    private RecyclerView messagesRecyclerView;
    private ChatAdapter adapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getSupportActionBar().hide();

        ActivityChatMessageBinding binding = ActivityChatMessageBinding.inflate(getLayoutInflater());
        messagesRecyclerView = findViewById(R.id.messages_recycler_view);
        ImageButton sendMessageButton = findViewById(R.id.button_send_message);
        ImageButton backButton = findViewById(R.id.back_button_chat);
        EditText messageBox = findViewById(R.id.message_box);

        setContentView(binding.getRoot());

        UserVO user = (UserVO) getIntent().getExtras().getSerializable(UserVO.ID_KEY);
        UserVO doctor = (UserVO) getIntent().getExtras().getSerializable(DoctorVO.ID_KEY);

        adapter = new ChatAdapter(getApplicationContext(), new ArrayList<>(), user);
        messagesRecyclerView.setAdapter(adapter);
        backButton.setOnClickListener(view -> finish());
        sendMessageButton.setOnClickListener(chatViewModel.sendMessage(messageBox, user));

        binding.doctorName.setText(doctor.getName());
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

}
