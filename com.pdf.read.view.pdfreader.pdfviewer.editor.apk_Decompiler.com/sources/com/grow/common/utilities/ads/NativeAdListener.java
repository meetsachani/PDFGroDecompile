package com.grow.common.utilities.ads;

import androidx.annotation.Keep;
import org.jetbrains.annotations.Nullable;

@Keep
public interface NativeAdListener extends AdLoadListener, CommonListener {
    void onAdClick();

    void onAdImpression(@Nullable Boolean bool);
}
