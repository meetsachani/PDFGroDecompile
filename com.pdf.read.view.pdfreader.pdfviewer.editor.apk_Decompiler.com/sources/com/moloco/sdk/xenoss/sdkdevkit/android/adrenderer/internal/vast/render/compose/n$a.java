package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import androidx.compose.foundation.layout.OooO;
import androidx.compose.runtime.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6919OooOO0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6955OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooOO0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.C6958OooO0Oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.C6959OooO0o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.C6960OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OooO0O0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OooO0OO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OooO0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OooO00o;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0953OooO0o0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.Nullable;

public final class n$a extends Lambda implements Function3<OooO0o, C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ R7N8DF4OVS a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function7<C0953OooO0o0, Boolean, Boolean, Function2<? super eyd3OXAZgV, ? super a$a$c$a, Unit>, Function1<? super Boolean, Unit>, C3061cWbN6pumKk, Integer, Unit> f6727b;
    public final /* synthetic */ Function5<C0953OooO0o0, Boolean, C6955OooO0oO, C3061cWbN6pumKk, Integer, Unit> c;
    public final /* synthetic */ Function6<C0953OooO0o0, OooOO0, Function0<Unit>, Function0<Unit>, C3061cWbN6pumKk, Integer, Unit> d;
    public final /* synthetic */ Function7<C0953OooO0o0, Boolean, C6955OooO0oO, Function1<? super Boolean, Unit>, Function0<Unit>, C3061cWbN6pumKk, Integer, Unit> e;
    public final /* synthetic */ C6919OooOO0o f;
    public final /* synthetic */ C6960OooO0oO g;
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;

    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        public a(Object obj) {
            super(0, obj, C6960OooO0oO.class, "onReplay", "onReplay()V", 0);
        }

        public final void a() {
            ((C6960OooO0oO) this.receiver).B();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n$a(R7N8DF4OVS r7n8df4ovs, Function7<? super C0953OooO0o0, ? super Boolean, ? super Boolean, ? super Function2<? super eyd3OXAZgV, ? super a$a$c$a, Unit>, ? super Function1<? super Boolean, Unit>, ? super C3061cWbN6pumKk, ? super Integer, Unit> function7, Function5<? super C0953OooO0o0, ? super Boolean, ? super C6955OooO0oO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function5, Function6<? super C0953OooO0o0, ? super OooOO0, ? super Function0<Unit>, ? super Function0<Unit>, ? super C3061cWbN6pumKk, ? super Integer, Unit> function6, Function7<? super C0953OooO0o0, ? super Boolean, ? super C6955OooO0oO, ? super Function1<? super Boolean, Unit>, ? super Function0<Unit>, ? super C3061cWbN6pumKk, ? super Integer, Unit> function72, C6919OooOO0o oooOO0o, C6960OooO0oO oooO0oO, int i2, int i3) {
        super(3);
        this.a = r7n8df4ovs;
        this.f6727b = function7;
        this.c = function5;
        this.d = function6;
        this.e = function72;
        this.f = oooOO0o;
        this.g = oooO0oO;
        this.h = i2;
        this.i = i3;
    }

    public final void a(@Nullable OooO0o oooO0o, @Nullable C3061cWbN6pumKk cwbn6pumkk, int i2) {
        int i3;
        OooO0o oooO0o2 = oooO0o;
        if ((i2 & 14) == 0) {
            i3 = i2 | (((DxDJysLV5r) cwbn6pumkk).OooO0oO(oooO0o2) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i3 & 91) == 18) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        boolean z = oooO0o2 instanceof OooO0O0;
        OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
        Function0 function0 = null;
        if (z) {
            DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r2.o0ooOO0(1861252962);
            OooO00o oooO00o = ((OooO0O0) oooO0o2).HISPj7KHQ7;
            R7N8DF4OVS r7n8df4ovs = this.a;
            if (r7n8df4ovs != null) {
                function0 = r7n8df4ovs.Wja3o2vx62;
            }
            C8275HISPj7KHQ7.R7N8DF4OVS(oooO00o, function0, OooO.BsUTWEAMAI(oyIbF7L6XB), dxDJysLV5r2, 384, 0);
            dxDJysLV5r2.OooOo(false);
        } else if (oooO0o2 instanceof C6958OooO0Oo) {
            DxDJysLV5r dxDJysLV5r3 = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r3.o0ooOO0(1861253196);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.OyIbF7L6XB oyIbF7L6XB2 = ((C6958OooO0Oo) oooO0o2).HISPj7KHQ7;
            R7N8DF4OVS r7n8df4ovs2 = this.a;
            if (r7n8df4ovs2 != null) {
                function0 = r7n8df4ovs2.HISPj7KHQ7;
            }
            oOOO0O0O.o000000o.OooO0O0 BsUTWEAMAI = OooO.BsUTWEAMAI(oyIbF7L6XB);
            Function7<C0953OooO0o0, Boolean, Boolean, Function2<? super eyd3OXAZgV, ? super a$a$c$a, Unit>, Function1<? super Boolean, Unit>, C3061cWbN6pumKk, Integer, Unit> function7 = this.f6727b;
            Function5<C0953OooO0o0, Boolean, C6955OooO0oO, C3061cWbN6pumKk, Integer, Unit> function5 = this.c;
            Function6<C0953OooO0o0, OooOO0, Function0<Unit>, Function0<Unit>, C3061cWbN6pumKk, Integer, Unit> function6 = this.d;
            Function7<C0953OooO0o0, Boolean, C6955OooO0oO, Function1<? super Boolean, Unit>, Function0<Unit>, C3061cWbN6pumKk, Integer, Unit> function72 = this.e;
            C6919OooOO0o oooOO0o = this.f;
            a aVar = new a(this.g);
            int i4 = this.h;
            int i5 = i4 >> 12;
            int i6 = this.i << 18;
            C9591OooOO0o.R7N8DF4OVS(oyIbF7L6XB2, function0, BsUTWEAMAI, function7, function5, function6, function72, oooOO0o, aVar, dxDJysLV5r3, (i5 & 458752) | (i4 & 7168) | 384 | (57344 & i5) | (3670016 & i6) | (i6 & 29360128), 0);
            dxDJysLV5r3.OooOo(false);
        } else if (oooO0o2 instanceof OooO0OO) {
            DxDJysLV5r dxDJysLV5r4 = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r4.o0ooOO0(1861253656);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.eyd3OXAZgV eyd3oxazgv = ((OooO0OO) oooO0o2).HISPj7KHQ7;
            R7N8DF4OVS r7n8df4ovs3 = this.a;
            if (r7n8df4ovs3 != null) {
                function0 = r7n8df4ovs3.eyd3OXAZgV;
            }
            C8368OooOo0o.OooO0oO(eyd3oxazgv, function0, this.d, OooO.BsUTWEAMAI(oyIbF7L6XB), dxDJysLV5r4, ((this.h >> 21) & 896) | 3072, 0);
            dxDJysLV5r4.OooOo(false);
        } else if (oooO0o2 instanceof C6959OooO0o0) {
            DxDJysLV5r dxDJysLV5r5 = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r5.o0ooOO0(1861253940);
            dxDJysLV5r5.OooOo(false);
        } else if (oooO0o2 == null) {
            DxDJysLV5r dxDJysLV5r6 = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r6.o0ooOO0(1861253979);
            dxDJysLV5r6.OooOo(false);
        } else {
            DxDJysLV5r dxDJysLV5r7 = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r7.o0ooOO0(1861253995);
            dxDJysLV5r7.OooOo(false);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        a((OooO0o) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }
}
