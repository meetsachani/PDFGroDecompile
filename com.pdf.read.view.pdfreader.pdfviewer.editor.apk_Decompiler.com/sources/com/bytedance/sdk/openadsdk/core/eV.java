package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.rJU;

public class eV extends rJU {
    private static volatile eV Is;

    private eV(Context context) {
        super(context);
    }

    public /* bridge */ /* synthetic */ rJU.Eq Is() {
        return super.Is();
    }

    public static eV Is(Context context) {
        if (Is == null) {
            synchronized (eV.class) {
                try {
                    if (Is == null) {
                        Is = new eV(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }
}
