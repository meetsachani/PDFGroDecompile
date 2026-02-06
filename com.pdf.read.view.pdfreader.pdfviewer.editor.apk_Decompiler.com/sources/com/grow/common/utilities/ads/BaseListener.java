package com.grow.common.utilities.ads;

import androidx.annotation.Keep;

@Keep
public interface BaseListener {
    void onAdDisable();

    void onAdException();

    void onAdFree();

    void onAdNoInternet();
}
