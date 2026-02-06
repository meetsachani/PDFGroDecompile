package com.bytedance.sdk.component.utils;

import android.os.HandlerThread;
import com.bytedance.sdk.component.Da.VH;

public class Da {
    private static HandlerThread Is;

    public static void Is(HandlerThread handlerThread) {
        Is = handlerThread;
    }

    public static HandlerThread Is(String str) {
        return Is(str, 0);
    }

    public static HandlerThread Is(String str, int i) {
        if (VH.sCrashHappened) {
            return Is;
        }
        try {
            AnonymousClass1 r0 = new HandlerThread(str, i) {
                boolean Is = false;

                public synchronized void start() {
                    if (!this.Is) {
                        this.Is = true;
                        super.start();
                    }
                }
            };
            r0.start();
            return r0;
        } catch (Throwable th) {
            ySz.Is("HandlerThreadUtils", "new handlerThread error", th);
            return Is;
        }
    }
}
