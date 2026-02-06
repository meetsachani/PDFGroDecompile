package com.bytedance.sdk.component.rJU.Is.Is.Is;

import android.text.TextUtils;
import android.util.Base64;

public class rJU {
    public static String Is(String str) {
        return TextUtils.isEmpty(str) ? "" : Base64.encodeToString(str.getBytes(), 10);
    }

    public static String vDE(String str) {
        return TextUtils.isEmpty(str) ? "" : new String(Base64.decode(str, 10));
    }
}
