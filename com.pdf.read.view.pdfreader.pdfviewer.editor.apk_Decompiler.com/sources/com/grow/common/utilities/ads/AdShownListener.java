package com.grow.common.utilities.ads;

import androidx.annotation.Keep;

@Keep
public interface AdShownListener extends BaseListener {
    void onAdDismissed();

    void onAdFailToShow();

    void onAdShow();
}
