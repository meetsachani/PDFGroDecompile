package com.ironsource.mediationsdk.adunit.adapter.listener;

import org.jetbrains.annotations.Nullable;

public interface NetworkInitializationListener {
    void onInitFailed(int i, @Nullable String str);

    void onInitSuccess();
}
