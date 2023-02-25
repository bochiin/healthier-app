package com.oshiri.healthier.ui.resumo;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class ResumoViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public ResumoViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("Resumo Diário fragment");
    }

    public LiveData<String> getText() {
        return mText;
    }
}