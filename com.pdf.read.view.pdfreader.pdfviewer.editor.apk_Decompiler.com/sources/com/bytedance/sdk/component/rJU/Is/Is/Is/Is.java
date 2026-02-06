package com.bytedance.sdk.component.rJU.Is.Is.Is;

import android.content.Context;
import com.bytedance.sdk.component.rJU.Is.Is.Is.vDE;

public class Is extends vDE {
    private static volatile Is Is;

    private Is(Context context) {
        super(context);
    }

    public /* bridge */ /* synthetic */ vDE.C0057vDE Is() {
        return super.Is();
    }

    public static Is Is(Context context) {
        if (Is == null) {
            synchronized (Is.class) {
                try {
                    if (Is == null) {
                        Is = new Is(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }
}
