package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.modifiers;

import android.content.res.Resources;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.cWbN6pumKk;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

public final class a$a extends Lambda implements Function1<C1174OooO0Oo, Unit> {
    public final /* synthetic */ eyd3OXAZgV a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function1<eyd3OXAZgV, Unit> f6571b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$a(eyd3OXAZgV eyd3oxazgv, Function1<? super eyd3OXAZgV, Unit> function1) {
        super(1);
        this.a = eyd3oxazgv;
        this.f6571b = function1;
    }

    public final void a(@NotNull C1174OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "it");
        a$a$c$a a_a_c_a = this.a.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(a_a_c_a, "buttonType");
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(((float) ((int) oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(Wja3o2vx62.Oooo0OO(oooO0Oo)))) / Resources.getSystem().getDisplayMetrics().density, ((float) ((int) oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(Wja3o2vx62.Oooo0OO(oooO0Oo)))) / Resources.getSystem().getDisplayMetrics().density);
        androidx.compose.ui.node.R7N8DF4OVS r7n8df4ovs2 = (androidx.compose.ui.node.R7N8DF4OVS) oooO0Oo;
        float OooOO0O = ((float) ((int) (r7n8df4ovs2.OooOO0O() & 4294967295L))) / Resources.getSystem().getDisplayMetrics().density;
        float OooOO0O2 = ((float) ((int) (r7n8df4ovs2.OooOO0O() >> 32))) / Resources.getSystem().getDisplayMetrics().density;
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(a_a_c_a, r7n8df4ovs, new cWbN6pumKk(OooOO0O2, OooOO0O));
        if (OooOO0O > 0.0f && OooOO0O2 > 0.0f && !eyd3oxazgv.equals(this.a)) {
            this.f6571b.invoke(eyd3oxazgv);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((C1174OooO0Oo) obj);
        return Unit.INSTANCE;
    }
}
