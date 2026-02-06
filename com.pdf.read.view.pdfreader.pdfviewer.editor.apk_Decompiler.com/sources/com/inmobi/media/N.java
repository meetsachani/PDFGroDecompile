package com.inmobi.media;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;

public final class N {
    public final WeakReference a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4387b;
    public final boolean c;
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final String e = String.valueOf(C8256OooO0oO.Wja3o2vx62(N.class).getSimpleName());
    public C5810f5 f;

    public N(WeakReference weakReference, String str, boolean z) {
        C8255OooO0o0.OooOOO0(weakReference, "adUnitEventListener");
        C8255OooO0o0.OooOOO0(str, "adtype");
        this.a = weakReference;
        this.f4387b = str;
        this.c = z;
    }

    public final void a(C5995rc rcVar) {
        C6009sc scVar;
        AtomicBoolean atomicBoolean;
        if (this.d.getAndSet(true)) {
            C5810f5 f5Var = this.f;
            if (f5Var != null) {
                ((C5825g5) f5Var).c(this.e, "skipping as Impression is already Called");
            }
            if (rcVar != null) {
                S0 s0 = rcVar.a;
                if (s0 == null || (scVar = s0.f4419b) == null || (atomicBoolean = scVar.a) == null || !atomicBoolean.getAndSet(true)) {
                    rcVar.a().put("networkType", E3.q());
                    rcVar.a().put(IronSourceConstants.EVENTS_ERROR_CODE, (short) 2179);
                    LinkedHashMap a2 = rcVar.a();
                    C5862ic icVar = C5862ic.a;
                    C5862ic.b("AdImpressionSuccessful", a2, C5922mc.SDK);
                    return;
                }
                return;
            }
            return;
        }
        Pb pb = Pb.a;
        String str = this.f4387b;
        Boolean valueOf = Boolean.valueOf(this.c);
        pb.getClass();
        Pb.a(str, valueOf);
        E0 e0 = (E0) this.a.get();
        if (e0 != null) {
            e0.a(rcVar);
        } else if (rcVar != null) {
            rcVar.c();
        }
        C5810f5 f5Var2 = this.f;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).a(this.e, "==== CHECKPOINT REACHED - IMPRESSION FIRED ====");
        }
        C5810f5 f5Var3 = this.f;
        if (f5Var3 != null) {
            ((C5825g5) f5Var3).b();
        }
    }
}
