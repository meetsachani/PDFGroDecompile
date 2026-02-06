package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import androidx.compose.runtime.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0953OooO0o0;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0O0O00.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class a$j extends Lambda implements Function4<C0953OooO0o0, Function1<? super eyd3OXAZgV, ? extends Unit>, C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ OooO0O0 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f6560b;
    public final /* synthetic */ Function1<String, Unit> c;
    public final /* synthetic */ int d;

    public static final class a extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, Unit> {
        public final /* synthetic */ OooO0O0 a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f6561b;
        public final /* synthetic */ Function1<String, Unit> c;
        public final /* synthetic */ int d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(OooO0O0 oooO0O0, String str, Function1<? super String, Unit> function1, int i) {
            super(3);
            this.a = oooO0O0;
            this.f6561b = str;
            this.c = function1;
            this.d = i;
        }

        public final void a(@NotNull OooO0O0 oooO0O0, @Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
            C8255OooO0o0.OooOOO0(oooO0O0, "trackableModifier");
            if ((i & 14) == 0) {
                i |= ((DxDJysLV5r) cwbn6pumkk).OooO0oO(oooO0O0) ? 4 : 2;
            }
            if ((i & 91) == 18) {
                DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
                if (dxDJysLV5r.OoooO0()) {
                    dxDJysLV5r.o0OoOo0();
                    return;
                }
            }
            OooO0O0 OoooO0O = this.a.OoooO0O(oooO0O0);
            String str = this.f6561b;
            Function1<String, Unit> function1 = this.c;
            int i2 = this.d;
            SJowARcXwM.SJowARcXwM(OoooO0O, str, function1, cwbn6pumkk, (i2 & 112) | ((i2 >> 3) & 896), 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$j(OooO0O0 oooO0O0, String str, Function1<? super String, Unit> function1, int i) {
        super(4);
        this.a = oooO0O0;
        this.f6560b = str;
        this.c = function1;
        this.d = i;
    }

    public final void a(@NotNull C0953OooO0o0 oooO0o0, @NotNull Function1<? super eyd3OXAZgV, Unit> function1, @Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0o0, "$this$null");
        C8255OooO0o0.OooOOO0(function1, "onButtonRendered");
        if ((i & 112) == 0) {
            i |= ((DxDJysLV5r) cwbn6pumkk).OooO0oO(function1) ? 32 : 16;
        }
        if ((i & 721) == 144) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        C8258OooOO0.R7N8DF4OVS((OooO0O0) null, a$a$c$a.AD_BADGE, function1, HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk, 2083907100, new a(this.a, this.f6560b, this.c, this.d)), cwbn6pumkk, ((i << 3) & 896) | 3120, 1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        a((C0953OooO0o0) obj, (Function1) obj2, (C3061cWbN6pumKk) obj3, ((Number) obj4).intValue());
        return Unit.INSTANCE;
    }
}
