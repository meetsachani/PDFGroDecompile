package com.facebook;

import org.jetbrains.annotations.NotNull;

public interface FacebookCallback<RESULT> {
    void onCancel();

    void onError(@NotNull FacebookException facebookException);

    void onSuccess(RESULT result);
}
