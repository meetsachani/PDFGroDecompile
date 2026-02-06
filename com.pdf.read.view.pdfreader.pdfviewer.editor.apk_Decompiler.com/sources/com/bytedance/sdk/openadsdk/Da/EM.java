package com.bytedance.sdk.openadsdk.Da;

import android.text.TextUtils;
import com.bytedance.sdk.component.bTR.vDE.Eq;
import com.bytedance.sdk.openadsdk.utils.JB;
import java.util.Map;

public final class EM extends Is {
    public static Eq Is;

    public static String Is(Eq eq, String str) {
        Eq Is2;
        Map map;
        if (!JB.Eq() || (Is2 = vDE.Is("net")) == null || (map = (Map) Is2.Is(1, str)) == null) {
            return str;
        }
        String str2 = (String) map.get("url");
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        Map map2 = (Map) map.get("header");
        if (map2 != null) {
            for (String str3 : map2.keySet()) {
                eq.vDE(str3, (String) map2.get(str3));
            }
        }
        return str;
    }
}
