package com.moloco.sdk.internal;

import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.runtime.internal.HISPj7KHQ7;
import com.moloco.sdk.internal.ortb.model.C6874OooOOoo;
import com.moloco.sdk.internal.ortb.model.C6875OooOo0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6955OooO0oO;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.OooooOo.C0953OooO0o0;
import oOOO0O0O.OooooOo.C0973OooOoOO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import org.jetbrains.annotations.Nullable;

public final class d$g extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Function5<? super C0953OooO0o0, ? super Boolean, ? super C6955OooO0oO, ? super C3061cWbN6pumKk, ? super Integer, ? extends Unit>> {
    public final /* synthetic */ boolean a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C6874OooOOoo f6276b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d$g(boolean z, C6874OooOOoo oooOOoo) {
        super(2);
        this.a = z;
        this.f6276b = oooOOoo;
    }

    @Nullable
    public final Function5<C0953OooO0o0, Boolean, C6955OooO0oO, C3061cWbN6pumKk, Integer, Unit> a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        HISPj7KHQ7 hISPj7KHQ7;
        C6875OooOo0 oooOo0;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-590534265);
        if (!this.a && (oooOo0 = this.f6276b.eyd3OXAZgV) != null) {
            oOOO0O0O.o000000o.DxDJysLV5r eyd3OXAZgV = OyIbF7L6XB.eyd3OXAZgV(oooOo0.Wja3o2vx62, oooOo0.eyd3OXAZgV);
            float f = (float) oooOo0.HISPj7KHQ7;
            hISPj7KHQ7 = Wja3o2vx62.cWbN6pumKk(eyd3OXAZgV, new C0973OooOoOO(f, f, f, f), oooOo0.DxDJysLV5r, dxDJysLV5r, 0);
        } else {
            hISPj7KHQ7 = null;
        }
        dxDJysLV5r.OooOo(false);
        return hISPj7KHQ7;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
    }
}
