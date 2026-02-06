package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.uQ;
import java.util.HashMap;
import java.util.Map;

public class Tf {
    private static final Map<String, Tf> Is = new HashMap();
    private SharedPreferences vDE;

    private Tf(String str, Context context) {
        if (context != null) {
            this.vDE = context.getSharedPreferences(str, 0);
        }
    }

    public static Tf Is(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_ad_sdk_sp";
        }
        Map<String, Tf> map = Is;
        Tf tf = map.get(str);
        if (tf == null) {
            synchronized (Tf.class) {
                if (tf == null) {
                    try {
                        tf = new Tf(str, uQ.Is());
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                map.put(str, tf);
            }
        }
        return tf;
    }

    public String Is(String str, String str2) {
        try {
            return this.vDE.getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public void Is(String str) {
        try {
            this.vDE.edit().remove(str).apply();
        } catch (Throwable unused) {
        }
    }
}
