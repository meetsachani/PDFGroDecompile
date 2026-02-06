package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import androidx.compose.material.C0341Ooooo00;
import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0974OooOoo;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o0000oOo.C1338OooO00o;
import oOOO0O0O.o0000oOo.C1342OooO0o;
import oOOO0O0O.o0000oOo.C1345OooO0oo;
import oOOO0O0O.o000O0o.C1406OooO0Oo;
import oOOO0O0O.o000O0o.SJowARcXwM;
import oOOO0O0O.o000O0o.cWbN6pumKk;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class p$a extends Lambda implements Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ String a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public p$a(String str) {
        super(3);
        this.a = str;
    }

    public final void a(@NotNull C0974OooOoo oooOoo, @Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooOoo, "$this$Button");
        if ((i & 81) == 16) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j = OooO0o.Wja3o2vx62;
        int i2 = C1345OooO0oo.o0000OO0;
        C0341Ooooo00.eyd3OXAZgV(str2, (OooO0O0) null, j, 0, (C1342OooO0o) null, C1345OooO0oo.Bold, (C1338OooO00o) null, 0, (SJowARcXwM) null, (cWbN6pumKk) null, 0, C1406OooO0Oo.Ellipsis, false, 1, (Function1) null, (OooOOO) null, cwbn6pumkk, 196992, 3120, 55258);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        a((C0974OooOoo) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }
}
