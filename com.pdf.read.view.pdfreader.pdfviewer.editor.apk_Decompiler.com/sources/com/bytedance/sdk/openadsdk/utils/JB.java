package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.bytedance.sdk.component.utils.sWS;
import com.bytedance.sdk.openadsdk.core.VH;
import com.ironsource.fl;

public class JB {
    private static String Is;

    public static boolean Eq() {
        return false;
    }

    public static boolean Is() {
        if (sWS.EM() && VH.vDE().Dv() && VH.vDE().feP()) {
            return true;
        }
        return false;
    }

    public static String vDE() {
        if (TextUtils.isEmpty(Is)) {
            Is = new String(Base64.decode("ZGV2aWNlX2lk", 0));
        }
        return Is;
    }

    public static String Is(String str) {
        try {
            if (!Is()) {
                return str;
            }
            String HO = VH.vDE().HO();
            if (TextUtils.isEmpty(HO)) {
                return str;
            }
            Log.d("TestHelperUtils", "AnyDoorId=".concat(String.valueOf(HO)));
            return Uri.parse(str).buildUpon().appendQueryParameter(vDE(), HO).appendQueryParameter(fl.f4760b, "5001121").toString();
        } catch (Throwable unused) {
            return str;
        }
    }
}
