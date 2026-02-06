package com.moloco.sdk.internal.publisher.nativead.ui;

import androidx.compose.animation.HISPj7KHQ7;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.semantics.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0844OooOO0O;
import oOOO0O0O.OooooOo.C0953OooO0o0;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0000OoO.C1273DxDJysLV5r;
import oOOO0O0O.o0000o0.C1295OooO0Oo;
import oOOO0O0O.o0000o0.OooO0OO;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class a$a extends Lambda implements Function5<C0953OooO0o0, Boolean, Function0<? extends Unit>, C3061cWbN6pumKk, Integer, Unit> {
    public static final a$a a = new a$a();

    public static final class a extends Lambda implements Function1<C1295OooO0Oo, Unit> {
        public final /* synthetic */ String a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(1);
            this.a = str;
        }

        public final void a(@NotNull C1295OooO0Oo oooO0Oo) {
            C8255OooO0o0.OooOOO0(oooO0Oo, "$this$semantics");
            String str = this.a;
            OooO0OO.OooO00o(oooO0Oo, str);
            OooO0OO.OooOO0O(oooO0Oo, str);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((C1295OooO0Oo) obj);
            return Unit.INSTANCE;
        }
    }

    public static final class b extends Lambda implements Function3<Boolean, C3061cWbN6pumKk, Integer, Unit> {
        public final /* synthetic */ Function0<Unit> a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f6342b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(Function0<Unit> function0, int i) {
            super(3);
            this.a = function0;
            this.f6342b = i;
        }

        public final void a(boolean z, @Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
            int i2;
            boolean z2 = z;
            C3061cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
            if ((i & 14) == 0) {
                i2 = i | (((DxDJysLV5r) cwbn6pumkk2).OooO0oo(z2) ? 4 : 2);
            } else {
                i2 = i;
            }
            if ((i2 & 91) == 18) {
                DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk2;
                if (dxDJysLV5r.OoooO0()) {
                    dxDJysLV5r.o0OoOo0();
                    return;
                }
            }
            C4651Wja3o2vx62.R7N8DF4OVS(C1273DxDJysLV5r.HISPj7KHQ7(cwbn6pumkk2, z2 ? R.drawable.moloco_twotone_pause_24 : R.drawable.moloco_twotone_play_arrow_24), this.a, (OooO0O0) null, false, "play/pause", OooOO0O.White, 0, 0, (C1113Oooo0o) null, 0, cwbn6pumkk, ((this.f6342b >> 3) & 112) | 221192, 972);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a(((Boolean) obj).booleanValue(), (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public a$a() {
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
        OooO0O0 Oooo0oO = C8368OooOo0o.Oooo0oO(oooO0o0.HISPj7KHQ7(OyIbF7L6XB.o0000OO0, C1079HISPj7KHQ7.Wja3o2vx62()), (float) 4);
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r2.o0ooOO0(1157296644);
        boolean OooO0oO = dxDJysLV5r2.OooO0oO("playback_control_button");
        Object OooooOo = dxDJysLV5r2.OooooOo();
        if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = new a("playback_control_button");
            dxDJysLV5r2.o000000(OooooOo);
        }
        dxDJysLV5r2.OooOo(false);
        HISPj7KHQ7.cWbN6pumKk(Boolean.valueOf(z), eyd3OXAZgV.Wja3o2vx62(Oooo0oO, false, (Function1) OooooOo), (C0844OooOO0O) null, oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r2, 1776469658, new b(function0, i2)), dxDJysLV5r2, ((i2 >> 3) & 14) | 3072, 4);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        a((C0953OooO0o0) obj, ((Boolean) obj2).booleanValue(), (Function0) obj3, (C3061cWbN6pumKk) obj4, ((Number) obj5).intValue());
        return Unit.INSTANCE;
    }
}
