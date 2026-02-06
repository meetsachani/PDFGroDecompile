package com.ironsource;

import org.jetbrains.annotations.Nullable;

public interface dd {
    void a(@Nullable String str);

    void onAdInstanceDidBecomeVisible();

    void onAdInstanceDidClick();

    void onAdInstanceDidDismiss();

    void onAdInstanceDidReward(@Nullable String str, int i);

    void onAdInstanceDidShow();
}
