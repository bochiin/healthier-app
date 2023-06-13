package com.oshiri.healthier.data.health;

import com.oshiri.healthier.domain.vo.health.SleepPeriodVO;
import com.oshiri.healthier.domain.vo.health.WeightVO;

import java.util.List;

public interface WeightCallback {

    void onSuccess(List<WeightVO> sleepPeriod);
}
