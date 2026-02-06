package com.grow.common.utilities.ads;

import androidx.annotation.Keep;

@Keep
public interface AdBaseListener {
    void onAdClick();

    void onAdImpression();
}
