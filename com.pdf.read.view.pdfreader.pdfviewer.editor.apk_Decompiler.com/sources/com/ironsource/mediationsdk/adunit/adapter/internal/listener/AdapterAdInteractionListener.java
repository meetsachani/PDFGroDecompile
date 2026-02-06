package com.ironsource.mediationsdk.adunit.adapter.internal.listener;

import org.jetbrains.annotations.Nullable;

public interface AdapterAdInteractionListener extends AdapterAdListener {
    void onAdClosed();

    void onAdEnded();

    void onAdShowFailed(int i, @Nullable String str);

    void onAdShowSuccess();

    void onAdStarted();

    void onAdVisible();
}
