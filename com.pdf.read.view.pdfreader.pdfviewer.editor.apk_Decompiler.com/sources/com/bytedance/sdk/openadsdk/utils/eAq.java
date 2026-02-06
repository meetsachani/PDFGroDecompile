package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.multipro.EM.EM;

public class eAq {
    public static void Is(String str) {
        Is("any_door_id", str);
    }

    private static String vDE(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return EM.vDE((String) null, str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public static String Is() {
        return vDE("any_door_id", (String) null);
    }

    private static void Is(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            try {
                EM.Is((String) null, str, str2);
            } catch (Throwable unused) {
            }
        }
    }
}
