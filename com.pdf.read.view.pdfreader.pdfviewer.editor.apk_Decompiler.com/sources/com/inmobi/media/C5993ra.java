package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0O;

/* renamed from: com.inmobi.media.ra  reason: case insensitive filesystem */
public final class C5993ra extends Lambda implements Function1 {
    public final /* synthetic */ C6063wa a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5993ra(C6063wa waVar) {
        super(1);
        this.a = waVar;
    }

    public final Object invoke(Object obj) {
        C5830ga gaVar = (C5830ga) obj;
        C8255OooO0o0.OooOOO0(gaVar, "data");
        int incrementAndGet = this.a.c.incrementAndGet();
        C6063wa waVar = this.a;
        if (incrementAndGet == waVar.e) {
            if (gaVar.a == 0 && gaVar.f4501b == 0) {
                waVar.a((C5905la) new C5860ia(2234), (C5830ga) null);
            } else {
                OooOO0O.Oooooo("No of In-App Purchases: " + gaVar.a + "\n                                    | and No of Subscriptions: " + gaVar.f4501b);
                this.a.a((C5905la) C5875ja.a, gaVar);
            }
        }
        return Unit.INSTANCE;
    }
}
