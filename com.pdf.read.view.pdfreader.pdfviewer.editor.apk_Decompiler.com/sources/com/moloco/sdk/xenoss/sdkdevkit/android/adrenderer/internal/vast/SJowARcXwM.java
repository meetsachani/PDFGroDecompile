package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import com.moloco.sdk.common_adapter_internal.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.oO0oOoo0.C8444HISPj7KHQ7;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class SJowARcXwM implements C8507R7N8DF4OVS {
    public final /* synthetic */ OooO0OO o0000OO;
    public final /* synthetic */ C8507R7N8DF4OVS o0000OO0;
    public final /* synthetic */ R7N8DF4OVS o0000OOO;
    public final /* synthetic */ double o0000OOo;
    public final /* synthetic */ boolean o0000Oo;
    public final /* synthetic */ HISPj7KHQ7 o0000Oo0;
    public final /* synthetic */ String o0000OoO;
    public final /* synthetic */ Ref$ObjectRef o0000o0;

    public SJowARcXwM(C8444HISPj7KHQ7 hISPj7KHQ7, OooO0OO oooO0OO, R7N8DF4OVS r7n8df4ovs, double d, HISPj7KHQ7 hISPj7KHQ72, boolean z, String str, Ref$ObjectRef ref$ObjectRef) {
        this.o0000OO0 = hISPj7KHQ7;
        this.o0000OO = oooO0OO;
        this.o0000OOO = r7n8df4ovs;
        this.o0000OOo = d;
        this.o0000Oo0 = hISPj7KHQ72;
        this.o0000Oo = z;
        this.o0000OoO = str;
        this.o0000o0 = ref$ObjectRef;
    }

    public final Object collect(C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV eyd3oxazgv) {
        Object collect = this.o0000OO0.collect(new cWbN6pumKk(cwbn6pumkk, this.o0000OO, this.o0000OOO, this.o0000OOo, this.o0000Oo0, this.o0000Oo, this.o0000OoO, this.o0000o0), eyd3oxazgv);
        return collect == CoroutineSingletons.COROUTINE_SUSPENDED ? collect : Unit.INSTANCE;
    }
}
