package com.moloco.sdk.internal.ilrd;

import android.content.Context;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.bidtoken.providers.C6909OooO0oO;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.o0o00oo0.o000oOoO;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.o0ooOOo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: com.moloco.sdk.internal.ilrd.OooO0Oo  reason: case insensitive filesystem */
public final class C6862OooO0Oo {
    public o0ooOOo BsUTWEAMAI;
    public final Set DxDJysLV5r = Collections.synchronizedSet(new LinkedHashSet());
    public final C8365OooOo0 HISPj7KHQ7;
    public final HISPj7KHQ7 Wja3o2vx62;
    public final C8218SJowARcXwM eyd3OXAZgV;

    public C6862OooO0Oo(C8577R7N8DF4OVS r7n8df4ovs, Context context, HISPj7KHQ7 hISPj7KHQ7, o000oOoO o000oooo) {
        this.HISPj7KHQ7 = r7n8df4ovs;
        this.Wja3o2vx62 = hISPj7KHQ7;
        this.eyd3OXAZgV = HISPj7KHQ7.Wja3o2vx62(new e$b(o000oooo, context, this));
    }

    public final C6909OooO0oO HISPj7KHQ7() {
        HISPj7KHQ7 hISPj7KHQ7 = this.Wja3o2vx62;
        synchronized (hISPj7KHQ7) {
            hISPj7KHQ7.eyd3OXAZgV();
            hISPj7KHQ7.o0000oOO.HISPj7KHQ7(hISPj7KHQ7.o0000OOo, new IlrdEventsRepository$g(hISPj7KHQ7, (C9872eyd3OXAZgV<? super IlrdEventsRepository$g>) null));
        }
        R7N8DF4OVS r7n8df4ovs = hISPj7KHQ7.o000;
        if (r7n8df4ovs != null) {
            eyd3OXAZgV eyd3OXAZgV2 = r7n8df4ovs.eyd3OXAZgV();
            return new C6909OooO0oO(r7n8df4ovs.DxDJysLV5r(), r7n8df4ovs.BsUTWEAMAI(), eyd3OXAZgV2.HISPj7KHQ7, eyd3OXAZgV2.Wja3o2vx62, eyd3OXAZgV2.eyd3OXAZgV, eyd3OXAZgV2.DxDJysLV5r, eyd3OXAZgV2.BsUTWEAMAI, eyd3OXAZgV2.R7N8DF4OVS);
        }
        MolocoLogger.warn$default(MolocoLogger.INSTANCE, "IlrdService", "provideDataForBidToken() Session is null", (Throwable) null, false, 12, (Object) null);
        return null;
    }
}
