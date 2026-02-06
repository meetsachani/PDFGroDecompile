package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import androidx.compose.animation.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooOO0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0802BsUTWEAMAI;
import oOOO0O0O.OoooOoo.C0807OooO0O0;
import oOOO0O0O.OoooOoo.C0825OyIbF7L6XB;
import oOOO0O0O.OooooOo.C0953OooO0o0;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class h$m extends Lambda implements Function6<C0953OooO0o0, OooOO0, Function0<? extends Unit>, Function0<? extends Unit>, C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ DxDJysLV5r a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0971OooOoO f6715b;

    public static final class a extends Lambda implements Function3<C0802BsUTWEAMAI, C3061cWbN6pumKk, Integer, Unit> {
        public final /* synthetic */ OooOO0 a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f6716b;
        public final /* synthetic */ Function0<Unit> c;
        public final /* synthetic */ int d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(OooOO0 oooOO0, Function0<Unit> function0, Function0<Unit> function02, int i) {
            super(3);
            this.a = oooOO0;
            this.f6716b = function0;
            this.c = function02;
            this.d = i;
        }

        public final void a(@NotNull C0802BsUTWEAMAI bsUTWEAMAI, @Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
            C8255OooO0o0.OooOOO0(bsUTWEAMAI, "$this$AnimatedVisibility");
            OooOO0 oooOO0 = this.a;
            if (oooOO0 != null) {
                OyIbF7L6XB.HISPj7KHQ7(oooOO0, this.f6716b, this.c, (OooO0O0) null, cwbn6pumkk, (this.d >> 3) & 1008, 8);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((C0802BsUTWEAMAI) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h$m(DxDJysLV5r dxDJysLV5r, C0971OooOoO oooOoO) {
        super(6);
        this.a = dxDJysLV5r;
        this.f6715b = oooOoO;
    }

    public final void a(@NotNull C0953OooO0o0 oooO0o0, @Nullable OooOO0 oooOO0, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function02, @Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        C0953OooO0o0 oooO0o02 = oooO0o0;
        OooOO0 oooOO02 = oooOO0;
        Function0<Unit> function03 = function0;
        Function0<Unit> function04 = function02;
        C3061cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        int i3 = i;
        C8255OooO0o0.OooOOO0(oooO0o0, "$this$null");
        C8255OooO0o0.OooOOO0(function0, "onDisplayed");
        C8255OooO0o0.OooOOO0(function04, "onClick");
        if ((i3 & 14) == 0) {
            i2 = (((androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk2).OooO0oO(oooO0o0) ? 4 : 2) | i3;
        } else {
            i2 = i3;
        }
        if ((i3 & 112) == 0) {
            i2 |= ((androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk2).OooO0oO(oooOO0) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i2 |= ((androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk2).OooO0oO(function0) ? 256 : 128;
        }
        if ((i3 & 7168) == 0) {
            i2 |= ((androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk2).OooO0oO(function04) ? 2048 : 1024;
        }
        if ((46811 & i2) == 9362) {
            androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk2;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        HISPj7KHQ7.BsUTWEAMAI(oooOO02 != null, C8368OooOo0o.Oooo0o(oooO0o0.HISPj7KHQ7(OyIbF7L6XB.o0000OO0, this.a), this.f6715b), (C0825OyIbF7L6XB) null, (C0807OooO0O0) null, (String) null, oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk2, 366008667, new a(oooOO0, function0, function04, i2)), cwbn6pumkk, 196608, 28);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        a((C0953OooO0o0) obj, (OooOO0) obj2, (Function0) obj3, (Function0) obj4, (C3061cWbN6pumKk) obj5, ((Number) obj6).intValue());
        return Unit.INSTANCE;
    }
}
