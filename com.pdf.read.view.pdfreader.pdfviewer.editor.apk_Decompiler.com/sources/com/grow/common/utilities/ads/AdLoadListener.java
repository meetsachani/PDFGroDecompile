package com.grow.common.utilities.ads;

import androidx.annotation.Keep;

@Keep
public interface AdLoadListener extends BaseListener {
    void onAdFailToLoad();

    void onAdLoad();

    void onAdNoIDFound();
}
