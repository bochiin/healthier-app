package com.oshiri.healthier.ui.chat;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.oshiri.healthier.databinding.ActivityChatMessageBinding;
import com.oshiri.healthier.domain.vo.UserVO;

public class ChatMessageActivity extends AppCompatActivity {


    private ActivityChatMessageBinding binding;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getSupportActionBar().hide();

        ActivityChatMessageBinding binding = ActivityChatMessageBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        UserVO user = (UserVO) getIntent().getExtras().getSerializable(UserVO.ID_KEY);
        UserVO doctor = (UserVO) getIntent().getExtras().getSerializable("DOCTOR");

        binding.doctorName.setText(doctor.getName());
    }
}
