package com.bytedance.sdk.openadsdk.multipro.EM;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.component.Is;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.vDE;

public class EM {
    private static boolean Is() {
        return uQ.Is() == null;
    }

    private static String vDE(String str) {
        return TextUtils.isEmpty(str) ? "tt_sp" : str;
    }

    public static void Is(String str, String str2, Boolean bool) {
        if (!Is()) {
            if (vDE.Eq()) {
                Is.Is(vDE(str), str2, bool);
            } else {
                Is(vDE(str), str2, bool);
            }
        }
    }

    public static String vDE(String str, String str2, String str3) {
        if (Is()) {
            return str3;
        }
        if (vDE.Eq()) {
            return Is.vDE(vDE(str), str2, str3);
        }
        return Is.Is(uQ.Is(), vDE(str), str2, str3);
    }

    public static void Is(String str, String str2, Long l) {
        if (!Is()) {
            if (vDE.Eq()) {
                Is.Is(vDE(str), str2, l);
            } else {
                Is(vDE(str), str2, l);
            }
        }
    }

    public static void Is(String str, String str2, String str3) {
        if (!Is()) {
            if (vDE.Eq()) {
                Is.Is(vDE(str), str2, str3);
            } else {
                Is(vDE(str), str2, str3);
            }
        }
    }

    public static void Is(String str, String str2, Integer num) {
        if (!Is()) {
            if (vDE.Eq()) {
                Is.Is(vDE(str), str2, num);
            } else {
                Is(vDE(str), str2, num);
            }
        }
    }

    public static int Is(String str, String str2, int i) {
        if (Is()) {
            return i;
        }
        if (vDE.Eq()) {
            return Is.Is(vDE(str), str2, i);
        }
        return Is.Is(uQ.Is(), vDE(str), str2, i);
    }

    public static boolean Is(String str, String str2, boolean z) {
        if (Is()) {
            return z;
        }
        if (vDE.Eq()) {
            return Is.Is(vDE(str), str2, z);
        }
        return Is.Is(uQ.Is(), vDE(str), str2, z);
    }

    public static long Is(String str, String str2, long j) {
        if (Is()) {
            return j;
        }
        if (vDE.Eq()) {
            return Is.Is(vDE(str), str2, j);
        }
        return Is.Is(uQ.Is(), vDE(str), str2, j);
    }

    public static void Is(String str, String str2) {
        if (!Is()) {
            try {
                if (vDE.Eq()) {
                    Is.vDE(vDE(str), str2);
                } else {
                    vDE.vDE(uQ.Is(), vDE(str), str2);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void Is(String str) {
        if (!Is()) {
            if (vDE.Eq()) {
                Is.Is(vDE(str));
            } else {
                vDE.vDE(uQ.Is(), vDE(str));
            }
        }
    }

    private static <T> void Is(String str, String str2, T t) {
        String Is = Is.Is(str, str2);
        if (VH.bTR(Is)) {
            Is.Eq vDE = Is.Is(uQ.Is(), vDE(Is)).vDE();
            vDE.Is(vDE, str2, t);
            vDE.apply();
            return;
        }
        SharedPreferences Is2 = vDE.Is(uQ.Is(), vDE(Is));
        if (Is2 != null) {
            SharedPreferences.Editor edit = Is2.edit();
            vDE.Is(edit, str2, t);
            edit.apply();
        }
    }
}
