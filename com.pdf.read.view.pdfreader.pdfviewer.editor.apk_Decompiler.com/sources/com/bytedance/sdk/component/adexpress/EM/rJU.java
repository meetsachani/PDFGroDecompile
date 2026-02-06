package com.bytedance.sdk.component.adexpress.EM;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.EM;

public class rJU {
    public static boolean Is(String str) {
        return TextUtils.equals(str, "fullscreen_interstitial_ad") || TextUtils.equals(str, "rewarded_video");
    }

    public static boolean vDE(String str) {
        return EM.vDE() && Is(str);
    }
}
