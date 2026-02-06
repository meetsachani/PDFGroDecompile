package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.google.android.gms.appset.AppSet;

public class EM {
    /* access modifiers changed from: private */
    public static volatile int EM = 0;
    private static String Eq = null;
    /* access modifiers changed from: private */
    public static volatile String Is = "";
    /* access modifiers changed from: private */
    public static volatile String vDE = "";

    public static String EM() {
        if (TextUtils.isEmpty(Eq)) {
            Eq = uQ.Is().getPackageManager().getInstallerPackageName(sp.rJU());
        }
        if (Eq == null) {
            Eq = "";
        }
        return Eq;
    }

    public static String Eq() {
        if (EM != 0) {
            return vDE;
        }
        Is();
        return vDE;
    }

    public static String vDE() {
        if (EM != 0) {
            return Is;
        }
        Is();
        return Is;
    }

    public static void Is() {
        try {
            AppSet.getClient(uQ.Is()).getAppSetIdInfo().addOnSuccessListener(new AppSetIdAndScope$1());
        } catch (Throwable unused) {
            EM = 2;
        }
    }
}
