package com.bytedance.sdk.component.rJU.Is.vDE;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.rJU.Is.Da;
import com.bytedance.sdk.component.rJU.Is.Is.eV;

public class Is {
    public static boolean EM() {
        eV EM = Da.bTR().EM();
        return EM != null && !TextUtils.isEmpty(EM.eV());
    }

    public static boolean Eq() {
        eV EM = Da.bTR().EM();
        return EM != null && !TextUtils.isEmpty(EM.EM());
    }

    public static long Is(int i, Context context) {
        return vDE(i, context);
    }

    public static boolean eV() {
        eV EM = Da.bTR().EM();
        return EM != null && !TextUtils.isEmpty(EM.Eq());
    }

    public static boolean rJU() {
        eV EM = Da.bTR().EM();
        return EM != null && !TextUtils.isEmpty(EM.rJU());
    }

    private static long vDE(int i, Context context) {
        if (context == null) {
            return (long) i;
        }
        Runtime runtime = Runtime.getRuntime();
        long freeMemory = runtime.freeMemory() / 1048576;
        long maxMemory = (runtime.maxMemory() / 1048576) - (runtime.totalMemory() / 1048576);
        if (maxMemory > 0) {
            long j = ((freeMemory + maxMemory) - 10) / 2;
            if (j <= 2) {
                return 1;
            }
            if (j <= 10) {
                return (long) Math.min(i, 10);
            }
            return Math.min(j * 10, (long) i);
        } else if (freeMemory <= 2) {
            return 1;
        } else {
            if (freeMemory <= 10) {
                return (long) Math.min(i, 10);
            }
            return Math.min((freeMemory / 2) * 10, (long) i);
        }
    }

    public static boolean Is() {
        eV EM = Da.bTR().EM();
        return EM != null && !TextUtils.isEmpty(EM.Is());
    }

    public static boolean vDE() {
        eV EM = Da.bTR().EM();
        return EM != null && !TextUtils.isEmpty(EM.vDE());
    }
}
