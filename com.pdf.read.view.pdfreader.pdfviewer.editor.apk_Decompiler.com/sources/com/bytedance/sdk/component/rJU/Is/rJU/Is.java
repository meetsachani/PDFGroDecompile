package com.bytedance.sdk.component.rJU.Is.rJU;

import com.bytedance.sdk.component.rJU.Is.Da;

public class Is {
    private static volatile vDE Is;

    public static vDE Is() {
        if (Is == null) {
            synchronized (vDE.class) {
                try {
                    if (Is == null) {
                        Is = new Eq(Da.bTR().rJU(), new rJU(Da.bTR().rJU()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }
}
