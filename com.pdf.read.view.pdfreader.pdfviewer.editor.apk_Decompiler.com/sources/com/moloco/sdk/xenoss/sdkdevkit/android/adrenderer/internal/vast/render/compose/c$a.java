package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import androidx.compose.material.C0341Ooooo00;
import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0844OooOO0O;
import oOOO0O0O.OooooOo.C0953OooO0o0;
import oOOO0O0O.OooooOo.C0974OooOoo;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o0000oOo.C1338OooO00o;
import oOOO0O0O.o0000oOo.C1342OooO0o;
import oOOO0O0O.o0000oOo.C1345OooO0oo;
import oOOO0O0O.o000O0o.SJowARcXwM;
import oOOO0O0O.o000O0o.cWbN6pumKk;
import oOOO0O0O.o00Ooo.C2553OooOO0o;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0O0O00.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class c$a extends Lambda implements Function5<C0953OooO0o0, Boolean, Function0<? extends Unit>, C3061cWbN6pumKk, Integer, Unit> {
    public static final c$a a = new c$a();

    public static final class a extends Lambda implements Function3<Boolean, C3061cWbN6pumKk, Integer, Unit> {
        public final /* synthetic */ Function0<Unit> a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f6702b;

        /* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c$a$a$a  reason: collision with other inner class name */
        public static final class C0275a extends Lambda implements Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> {
            public final /* synthetic */ boolean a;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0275a(boolean z) {
                super(3);
                this.a = z;
            }

            public final void a(@NotNull C0974OooOoo oooOoo, @Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
                C8255OooO0o0.OooOOO0(oooOoo, "$this$TextButton");
                if ((i & 81) == 16) {
                    DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
                    if (dxDJysLV5r.OoooO0()) {
                        dxDJysLV5r.o0OoOo0();
                        return;
                    }
                }
                C0341Ooooo00.eyd3OXAZgV(this.a ? "Pause" : "Play", (OooO0O0) null, 0, 0, (C1342OooO0o) null, (C1345OooO0oo) null, (C1338OooO00o) null, 0, (SJowARcXwM) null, (cWbN6pumKk) null, 0, 0, false, 0, (Function1) null, (OooOOO) null, cwbn6pumkk, 0, 0, 65534);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((C0974OooOoo) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0, int i) {
            super(3);
            this.a = function0;
            this.f6702b = i;
        }

        public final void a(boolean z, @Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
            if ((i & 14) == 0) {
                i |= ((DxDJysLV5r) cwbn6pumkk).OooO0oo(z) ? 4 : 2;
            }
            if ((i & 91) == 18) {
                DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
                if (dxDJysLV5r.OoooO0()) {
                    dxDJysLV5r.o0OoOo0();
                    return;
                }
            }
            androidx.compose.material.DxDJysLV5r.SJowARcXwM(this.a, (C2553OooOO0o) null, HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk, -919554769, new C0275a(z)), cwbn6pumkk, ((this.f6702b >> 6) & 14) | 805306368, 510);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a(((Boolean) obj).booleanValue(), (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public c$a() {
        super(5);
    }

    public final void a(@NotNull C0953OooO0o0 oooO0o0, boolean z, @NotNull Function0<Unit> function0, @Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        C8255OooO0o0.OooOOO0(oooO0o0, "$this$null");
        C8255OooO0o0.OooOOO0(function0, "onClick");
        if ((i & 14) == 0) {
            i2 = (((DxDJysLV5r) cwbn6pumkk).OooO0oO(oooO0o0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= ((DxDJysLV5r) cwbn6pumkk).OooO0oo(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= ((DxDJysLV5r) cwbn6pumkk).OooO0oO(function0) ? 256 : 128;
        }
        if ((i2 & 5851) == 1170) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        androidx.compose.animation.HISPj7KHQ7.cWbN6pumKk(Boolean.valueOf(z), C8368OooOo0o.Oooo0oO(oooO0o0.HISPj7KHQ7(OyIbF7L6XB.o0000OO0, C1079HISPj7KHQ7.Wja3o2vx62()), (float) 4), (C0844OooOO0O) null, HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk, 170935244, new a(function0, i2)), cwbn6pumkk, ((i2 >> 3) & 14) | 3072, 4);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        a((C0953OooO0o0) obj, ((Boolean) obj2).booleanValue(), (Function0) obj3, (C3061cWbN6pumKk) obj4, ((Number) obj5).intValue());
        return Unit.INSTANCE;
    }
}
