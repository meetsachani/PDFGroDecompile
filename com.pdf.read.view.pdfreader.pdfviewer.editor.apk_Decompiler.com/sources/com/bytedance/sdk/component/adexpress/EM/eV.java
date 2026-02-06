package com.bytedance.sdk.component.adexpress.EM;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.EM;

public class eV {
    public static boolean Is(String str) {
        if (EM.vDE()) {
            return TextUtils.equals(str, "embeded_ad") || TextUtils.equals(str, "banner_ad");
        }
        return false;
    }
}
