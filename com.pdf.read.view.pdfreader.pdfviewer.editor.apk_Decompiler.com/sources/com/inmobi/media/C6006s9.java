package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.s9  reason: case insensitive filesystem */
public final class C6006s9 extends Lambda implements Function1 {
    public final /* synthetic */ C6020t9 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6006s9(C6020t9 t9Var) {
        super(1);
        this.a = t9Var;
    }

    public final Object invoke(Object obj) {
        C8255OooO0o0.OooOOO0((C5919m9) obj, "it");
        C5810f5 f5Var = this.a.f4571b;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("NovatiqDataHandler", "Novatiq hyper id synced");
        }
        return Unit.INSTANCE;
    }
}
