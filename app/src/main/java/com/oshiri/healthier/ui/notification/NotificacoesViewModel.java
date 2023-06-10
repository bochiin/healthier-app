package com.oshiri.healthier.ui.notification;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class NotificacoesViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public NotificacoesViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("Notificações fragment");
    }

    public LiveData<String> getText() {
        return mText;
    }
}