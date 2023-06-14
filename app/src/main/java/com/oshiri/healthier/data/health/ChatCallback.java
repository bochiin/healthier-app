package com.oshiri.healthier.data.health;

import com.oshiri.healthier.domain.vo.MessageVO;
import com.oshiri.healthier.domain.vo.health.SleepPeriodVO;

import java.util.List;

public interface ChatCallback {

    void onSuccess(List<MessageVO> sleepPeriod);

}
