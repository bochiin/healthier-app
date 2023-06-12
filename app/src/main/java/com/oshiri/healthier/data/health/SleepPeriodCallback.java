package com.oshiri.healthier.data.health;

import com.oshiri.healthier.domain.vo.health.SleepPeriodVO;

import java.util.List;

public interface SleepPeriodCallback {

    void onSuccess(List<SleepPeriodVO> sleepPeriod);
}
