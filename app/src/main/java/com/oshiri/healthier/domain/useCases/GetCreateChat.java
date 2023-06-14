package com.oshiri.healthier.domain.useCases;

import android.content.Context;
import android.view.View;

import com.oshiri.healthier.data.chat.ChatDataSource;
import com.oshiri.healthier.data.health.ChatCallback;
import com.oshiri.healthier.domain.vo.DoctorVO;
import com.oshiri.healthier.domain.vo.MessageVO;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.UserVO;

import java.util.List;

public class GetCreateChat {

    private final ChatDataSource chatDataSource = new ChatDataSource();

    public void invoke(Context context, View view, UserVO userVO, UserVO doctorVO, ChatCallback callback)  {
        chatDataSource.getCreateChat(context, view, userVO, doctorVO, callback);
    }

}
