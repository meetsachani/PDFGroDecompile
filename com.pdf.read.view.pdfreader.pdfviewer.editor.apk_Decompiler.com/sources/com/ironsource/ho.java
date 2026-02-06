package com.ironsource;

import android.text.TextUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.c2;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.n1;
import java.util.Arrays;
import oOOO0O0O.o0o000OO.C4762BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class ho extends n1 {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ho(@NotNull m1 m1Var, @NotNull io ioVar, @NotNull jo joVar) {
        super(m1Var, ioVar, joVar, (te) null, 8, (C8263OyIbF7L6XB) null);
        int i;
        String str;
        C8255OooO0o0.OooOOO0(m1Var, "adTools");
        C8255OooO0o0.OooOOO0(ioVar, "adUnitData");
        C8255OooO0o0.OooOOO0(joVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Placement g = g();
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("placement = " + g);
        if (g == null || TextUtils.isEmpty(g.getPlacementName())) {
            str = String.format("can't load native ad - %s", Arrays.copyOf(new Object[]{g == null ? "placement is null" : "placement name is empty"}, 1));
            i = y1.b(ioVar.b().a());
        } else {
            str = null;
            i = 510;
        }
        if (str != null) {
            IronLog.API.error(a(str));
            a(i, str);
        }
    }

    @NotNull
    public c0 a() {
        return new C4762BsUTWEAMAI(this, 14);
    }

    /* access modifiers changed from: private */
    public static final z a(ho hoVar, a0 a0Var, g0 g0Var) {
        C8255OooO0o0.OooOOO0(hoVar, "this$0");
        C8255OooO0o0.OooOOO0(a0Var, "adInstanceData");
        C8255OooO0o0.OooOOO0(g0Var, "adInstancePayload");
        return new zn(new u2(hoVar.f(), c2.b.PROVIDER), a0Var, g0Var, new n1.a());
    }
}
