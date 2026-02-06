package com.bytedance.sdk.component.Is;

import android.text.TextUtils;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;

class Xfp {
    private static boolean Is;

    public static String Is(Throwable th) {
        return C2371HISPj7KHQ7.OooO0o0(new StringBuilder("{\"code\":"), th instanceof ID ? ((ID) th).Is : 0, "}");
    }

    public static String Is(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return "{\"code\":1}";
        }
        if (Is) {
            str2 = C0810OooO0o.SJowARcXwM(1, 1, str);
        } else {
            str2 = "";
        }
        String concat = "{\"code\":1,\"__data\":".concat(String.valueOf(str));
        if (!str2.isEmpty()) {
            return C3038OoooO.OooO0o(concat, ",", str2, "}");
        }
        return C2371HISPj7KHQ7.OyIbF7L6XB(concat, "}");
    }

    public static String Is() {
        return "";
    }

    public static void Is(boolean z) {
        Is = z;
    }
}
