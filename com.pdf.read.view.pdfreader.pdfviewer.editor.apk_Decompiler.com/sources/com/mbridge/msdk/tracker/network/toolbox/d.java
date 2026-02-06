package com.mbridge.msdk.tracker.network.toolbox;

import android.text.TextUtils;
import com.mbridge.msdk.tracker.network.t;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class d {
    public static String a(String str, t<?> tVar) {
        if (TextUtils.isEmpty(str) || tVar == null) {
            return "";
        }
        byte[] b2 = tVar.b();
        if (b2 == null || b2.length == 0) {
            return str;
        }
        if (str.endsWith("?")) {
            return str.concat(new String(b2));
        }
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, "?");
        OooOO0o.append(new String(b2));
        return OooOO0o.toString();
    }
}
