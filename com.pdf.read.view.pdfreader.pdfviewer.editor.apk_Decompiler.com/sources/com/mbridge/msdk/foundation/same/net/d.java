package com.mbridge.msdk.foundation.same.net;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;

public class d {
    public static String a(String str) {
        String b2 = b(str);
        return TextUtils.isEmpty(b2) ? "" : z0.a(b2);
    }

    public static String b(String str) {
        g b2 = h.b().b(c.m().b());
        return com.mbridge.msdk.foundation.same.net.utils.d.h().a(str, TextUtils.isEmpty(str) ? b2.p0() : b2.B());
    }
}
