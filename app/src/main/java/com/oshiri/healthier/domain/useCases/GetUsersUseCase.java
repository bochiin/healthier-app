package com.oshiri.healthier.domain.useCases;

import android.content.Context;
import android.view.View;

import com.oshiri.healthier.data.cadastro.UserDataSource;
import com.oshiri.healthier.domain.vo.UserVO;

public class GetUsersUseCase {
    private final UserDataSource userDataSource = new UserDataSource();

    public void invoke(Context context, View view, UserVO userVO, UsersCallback callback) {
        userDataSource.getUsers(context, view, userVO, callback);
    }

}
