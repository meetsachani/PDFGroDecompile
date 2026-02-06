package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$IntRef;
import oOOO0O0O.OooooOO.C0931OooO00o;
import oOOO0O0O.OooooOO.C0935OooO0o;
import oOOO0O0O.OooooOO.C0936OooO0o0;
import oOOO0O0O.OooooOO.C0937OooO0oO;
import oOOO0O0O.oO0oO00o.C8207OooO0oO;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oo000o.SJowARcXwM;

/* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0oo  reason: case insensitive filesystem */
public final class C6918OooO0oo implements C8510cWbN6pumKk {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ C6918OooO0oo(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
    }

    public final Object emit(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        switch (this.o0000OO0) {
            case 0:
                int HISPj7KHQ7 = ((C8207OooO0oO) obj).HISPj7KHQ7();
                ((Ref$IntRef) this.o0000OO).element = HISPj7KHQ7;
                Object emit = ((C8510cWbN6pumKk) this.o0000OOO).emit(new C8207OooO0oO(HISPj7KHQ7), eyd3oxazgv);
                return emit == CoroutineSingletons.COROUTINE_SUSPENDED ? emit : Unit.INSTANCE;
            default:
                C0931OooO00o oooO00o = (C0931OooO00o) obj;
                boolean z = oooO00o instanceof C0935OooO0o;
                C8365OooOo0 oooOo0 = (C8365OooOo0) this.o0000OOO;
                SJowARcXwM sJowARcXwM = (SJowARcXwM) this.o0000OO;
                if (z) {
                    sJowARcXwM.BsUTWEAMAI((C0935OooO0o) oooO00o, oooOo0);
                } else if (oooO00o instanceof C0937OooO0oO) {
                    sJowARcXwM.cWbN6pumKk(((C0937OooO0oO) oooO00o).HISPj7KHQ7());
                } else if (oooO00o instanceof C0936OooO0o0) {
                    sJowARcXwM.cWbN6pumKk(((C0936OooO0o0) oooO00o).HISPj7KHQ7());
                } else {
                    sJowARcXwM.SJowARcXwM(oooO00o, oooOo0);
                }
                return Unit.INSTANCE;
        }
    }
}
