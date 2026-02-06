package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.oO0oOoo0.C8444HISPj7KHQ7;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OooO0O0 implements C8507R7N8DF4OVS {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ C8507R7N8DF4OVS o0000OO0;
    public final /* synthetic */ OooO0OO o0000OOO;
    public final /* synthetic */ String o0000OOo;
    public final /* synthetic */ Ref$ObjectRef o0000Oo0;

    public OooO0O0(C8444HISPj7KHQ7 hISPj7KHQ7, boolean z, OooO0OO oooO0OO, String str, Ref$ObjectRef ref$ObjectRef) {
        this.o0000OO0 = hISPj7KHQ7;
        this.o0000OO = z;
        this.o0000OOO = oooO0OO;
        this.o0000OOo = str;
        this.o0000Oo0 = ref$ObjectRef;
    }

    public final Object collect(C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV eyd3oxazgv) {
        Object collect = this.o0000OO0.collect(new OooO00o(cwbn6pumkk, this.o0000OO, this.o0000OOO, this.o0000OOo, this.o0000Oo0), eyd3oxazgv);
        return collect == CoroutineSingletons.COROUTINE_SUSPENDED ? collect : Unit.INSTANCE;
    }
}
