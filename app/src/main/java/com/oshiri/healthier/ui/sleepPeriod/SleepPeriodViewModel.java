package com.oshiri.healthier.ui.sleepPeriod;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class SleepPeriodViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public SleepPeriodViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("Sleep Period fragment");
    }

    public LiveData<String> getText() {
        return mText;
    }
}