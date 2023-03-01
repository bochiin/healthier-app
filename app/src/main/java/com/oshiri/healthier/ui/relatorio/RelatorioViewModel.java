package com.oshiri.healthier.ui.relatorio;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class RelatorioViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public RelatorioViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("Relatório fragment");
    }

    public LiveData<String> getText() {
        return mText;
    }
}