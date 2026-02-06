package com.facebook.share.internal;

import android.os.Bundle;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.internal.AppCall;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class ResultProcessor {
    @Nullable
    private final FacebookCallback<?> appCallback;

    public ResultProcessor(@Nullable FacebookCallback<?> facebookCallback) {
        this.appCallback = facebookCallback;
    }

    public void onCancel(@NotNull AppCall appCall) {
        C8255OooO0o0.OooOOO0(appCall, "appCall");
        FacebookCallback<?> facebookCallback = this.appCallback;
        if (facebookCallback != null) {
            facebookCallback.onCancel();
        }
    }

    public void onError(@NotNull AppCall appCall, @NotNull FacebookException facebookException) {
        C8255OooO0o0.OooOOO0(appCall, "appCall");
        C8255OooO0o0.OooOOO0(facebookException, "error");
        FacebookCallback<?> facebookCallback = this.appCallback;
        if (facebookCallback != null) {
            facebookCallback.onError(facebookException);
        }
    }

    public abstract void onSuccess(@NotNull AppCall appCall, @Nullable Bundle bundle);
}
