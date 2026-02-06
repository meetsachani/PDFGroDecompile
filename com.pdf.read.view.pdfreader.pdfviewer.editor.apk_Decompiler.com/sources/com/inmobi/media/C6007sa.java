package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.sa  reason: case insensitive filesystem */
public final class C6007sa extends Lambda implements Function1 {
    public final /* synthetic */ C6063wa a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6007sa(C6063wa waVar) {
        super(1);
        this.a = waVar;
    }

    public final Object invoke(Object obj) {
        C5965pa paVar = (C5965pa) obj;
        C8255OooO0o0.OooOOO0(paVar, "result");
        if (paVar instanceof C5935na) {
            this.a.a((C5905la) new C5845ha(String.valueOf(((C5935na) paVar).a)), (C5830ga) null);
        } else {
            C6063wa waVar = this.a;
            waVar.a(new C5993ra(waVar));
        }
        return Unit.INSTANCE;
    }
}
