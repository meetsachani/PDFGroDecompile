package com.bytedance.sdk.openadsdk.api;

import com.bytedance.sdk.openadsdk.common.rJU;

public interface PAGLoadListener<Ad> extends rJU {
    void onAdLoaded(Ad ad);

    void onError(int i, String str);
}
