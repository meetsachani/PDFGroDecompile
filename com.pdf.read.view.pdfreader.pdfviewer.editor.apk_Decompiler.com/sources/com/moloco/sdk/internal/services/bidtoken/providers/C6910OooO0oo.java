package com.moloco.sdk.internal.services.bidtoken.providers;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.ilrd.C6862OooO0Oo;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.moloco.sdk.internal.services.bidtoken.providers.OooO0oo  reason: case insensitive filesystem */
public final class C6910OooO0oo implements OooO00o {
    public final Function0 HISPj7KHQ7;
    public C6909OooO0oO Wja3o2vx62 = HISPj7KHQ7();

    public C6910OooO0oo(Function0 function0) {
        C8255OooO0o0.OooOOO0(function0, "_ilrdService");
        this.HISPj7KHQ7 = function0;
    }

    public final C6909OooO0oO HISPj7KHQ7() {
        try {
            C6862OooO0Oo oooO0Oo = (C6862OooO0Oo) this.HISPj7KHQ7.invoke();
            if (oooO0Oo != null) {
                C6909OooO0oO HISPj7KHQ72 = oooO0Oo.HISPj7KHQ7();
                if (HISPj7KHQ72 != null) {
                    return HISPj7KHQ72;
                }
            }
            return new C6909OooO0oO("", -1, -1, -1, -1, -1, -1, -1);
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "IlrdSignalProvider", "Error retrieving ILRD signal", e, false, 8, (Object) null);
            return new C6909OooO0oO("", -1, -1, -1, -1, -1, -1, -1);
        }
    }

    public final void a() {
        this.Wja3o2vx62 = HISPj7KHQ7();
    }

    public final boolean b() {
        C6909OooO0oO HISPj7KHQ72 = HISPj7KHQ7();
        boolean z = !HISPj7KHQ72.equals(this.Wja3o2vx62);
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "IlrdSignalProvider", "[Ilrd] needsRefresh: " + z + ", with current: " + HISPj7KHQ72 + ", cached: " + this.Wja3o2vx62, false, 4, (Object) null);
        return z;
    }

    public final String c() {
        return "IlrdSignalProvider";
    }
}
