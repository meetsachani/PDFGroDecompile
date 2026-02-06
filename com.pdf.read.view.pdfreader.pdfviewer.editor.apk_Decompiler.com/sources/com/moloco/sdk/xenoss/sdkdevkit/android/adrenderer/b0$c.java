package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000Oo.C1087DxDJysLV5r;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o00000Oo.C1096OooOOo0;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class b0$c extends Lambda implements Function1<C1286SJowARcXwM, Unit> {
    public final /* synthetic */ C1096OooOOo0 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b0$c(C1096OooOOo0 oooOOo0) {
        super(1);
        this.a = oooOOo0;
    }

    public final void a(@NotNull C1286SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "$this$Canvas");
        float DxDJysLV5r = (float) ((C1087DxDJysLV5r) this.a).DxDJysLV5r();
        float eyd3OXAZgV = (float) ((C1087DxDJysLV5r) this.a).eyd3OXAZgV();
        float cWbN6pumKk = R7N8DF4OVS.cWbN6pumKk(sJowARcXwM.SJowARcXwM());
        float BsUTWEAMAI = R7N8DF4OVS.BsUTWEAMAI(sJowARcXwM.SJowARcXwM());
        for (float f = 0.0f; f < cWbN6pumKk; f += DxDJysLV5r) {
            for (float f2 = 0.0f; f2 < BsUTWEAMAI; f2 += eyd3OXAZgV) {
                C1286SJowARcXwM.OooOOO0(sJowARcXwM, this.a, Wja3o2vx62.BsUTWEAMAI(f, f2), (C1093OooOO0o) null, 60);
            }
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((C1286SJowARcXwM) obj);
        return Unit.INSTANCE;
    }
}
