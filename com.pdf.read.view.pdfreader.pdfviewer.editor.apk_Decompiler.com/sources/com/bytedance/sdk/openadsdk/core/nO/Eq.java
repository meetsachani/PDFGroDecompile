package com.bytedance.sdk.openadsdk.core.nO;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.google.firebase.sessions.settings.RemoteSettings;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class Eq {
    public static String Is(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return Is(vZ.eC().AE(), str);
    }

    public static String Is(String str, String str2) {
        if (TextUtils.isEmpty(str2) || str2.startsWith("http://") || str2.startsWith("https://")) {
            return str2;
        }
        if (TextUtils.isEmpty(str) || str.endsWith(RemoteSettings.FORWARD_SLASH_STRING)) {
            return C0810OooO0o.OooO0oo(str, "static/", str2);
        }
        return C0810OooO0o.OooO0oo(str, "/static/", str2);
    }
}
