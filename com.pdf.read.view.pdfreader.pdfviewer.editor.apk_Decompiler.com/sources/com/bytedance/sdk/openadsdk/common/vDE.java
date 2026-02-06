package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.Eq;
import com.bytedance.sdk.component.utils.ID;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.eAq;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.sp;

public class vDE {
    private static String Is;

    public static String EM() {
        return sp.Da();
    }

    public static String Eq() {
        return BuildConfig.VERSION_NAME;
    }

    public static String Is() {
        return "open_news";
    }

    public static String bTR() {
        try {
            if (!TextUtils.isEmpty(Is)) {
                return Is;
            }
            String Is2 = VH.Is("sdk_app_sha1", 259200000);
            Is = Is2;
            if (Is(Is2)) {
                return Is;
            }
            String Is3 = Eq.Is(uQ.Is());
            Is = Is3;
            if (!Is(Is3)) {
                return "";
            }
            String upperCase = Is.toUpperCase();
            Is = upperCase;
            VH.Is("sdk_app_sha1", upperCase);
            return Is;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String eV() {
        return VH.vDE().Da();
    }

    public static String rJU() {
        return ID.bTR(uQ.Is());
    }

    public static String vDE() {
        return "1371";
    }

    public static String Is(Context context) {
        return eAq.Is(context);
    }

    private static boolean Is(String str) {
        String[] split;
        if (TextUtils.isEmpty(str) || (split = str.split(":")) == null || split.length < 20) {
            return false;
        }
        for (String equals : split) {
            if (!"00".equals(equals)) {
                return true;
            }
        }
        return false;
    }
}
