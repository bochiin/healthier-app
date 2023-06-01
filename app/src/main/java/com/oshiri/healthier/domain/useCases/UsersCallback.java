package com.oshiri.healthier.domain.useCases;

import com.oshiri.healthier.domain.vo.UserVO;

import java.util.List;

public interface UsersCallback {
    void onSuccess(List<UserVO> users);
}
