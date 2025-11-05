package com.example.bottonnav.ui.dashboard;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class DashboardViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public DashboardViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("Welcome back, Farmer \uD83D\uDC69\u200D\uD83C\uDF3E");
    }

    public LiveData<String> getText() {
        return mText;
    }
}