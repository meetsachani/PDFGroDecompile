package com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport;

import android.content.Context;
import com.moloco.sdk.internal.MolocoLogger;
import oOOO0O0O.o00OO0o.C2264OooO0o0;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0Oo0.C2846Wja3o2vx62;

public final class SJowARcXwM {
    public final OooOOO0 HISPj7KHQ7;

    public SJowARcXwM(Context context) {
        OooOOO0 Ooooooo;
        try {
            Ooooooo = OooOOO0.Ooooooo(context);
        } catch (IllegalStateException e) {
            IllegalStateException illegalStateException = e;
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.error$default(molocoLogger, "MolocoWorkManager", "WorkManager not initialized already, performing initialization", illegalStateException, false, 8, (Object) null);
            C2846Wja3o2vx62 wja3o2vx62 = new C2846Wja3o2vx62(new C2264OooO0o0(false));
            try {
                MolocoLogger.info$default(molocoLogger, "MolocoWorkManager", "Trying to initialize work manager as one is not already available", (Throwable) null, false, 12, (Object) null);
                try {
                    OooOOO0.o00ooo(context, wja3o2vx62);
                } catch (IllegalStateException e2) {
                    e = e2;
                }
            } catch (IllegalStateException e3) {
                e = e3;
                Context context2 = context;
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "MolocoWorkManager", "WorkManager initialized already at this point, retrieving instance", e, false, 8, (Object) null);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "MolocoWorkManager", "Trying to retrieve work manager instance", (Throwable) null, false, 12, (Object) null);
                Ooooooo = OooOOO0.Ooooooo(context);
                this.HISPj7KHQ7 = Ooooooo;
            }
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "MolocoWorkManager", "Trying to retrieve work manager instance", (Throwable) null, false, 12, (Object) null);
            try {
                Ooooooo = OooOOO0.Ooooooo(context);
            } catch (IllegalStateException e4) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "MolocoWorkManager", "WorkManager instance couldn't be re-initialized, cannot provide WorkManager", (Throwable) null, false, 12, (Object) null);
                throw new IllegalStateException("Cannot provide MolocoWorkManager. Failed to re-initialize WorkManager", e4);
            }
        }
        this.HISPj7KHQ7 = Ooooooo;
    }
}
