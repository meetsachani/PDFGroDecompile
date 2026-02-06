package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import androidx.compose.animation.HISPj7KHQ7;
import androidx.compose.foundation.layout.OooO;
import androidx.core.app.NotificationCompat;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6954OooO0o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6955OooO0oO;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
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

public final class n$h extends Lambda implements Function5<C0953OooO0o0, Boolean, C6955OooO0oO, C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ DxDJysLV5r a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0971OooOoO f6739b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public static final class a extends Lambda implements Function3<C0802BsUTWEAMAI, C3061cWbN6pumKk, Integer, Unit> {
        public final /* synthetic */ boolean a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ C6955OooO0oO f6740b;
        public final /* synthetic */ long c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(boolean z, C6955OooO0oO oooO0oO, long j, int i, int i2) {
            super(3);
            this.a = z;
            this.f6740b = oooO0oO;
            this.c = j;
            this.d = i;
            this.e = i2;
        }

        public final void a(@NotNull C0802BsUTWEAMAI bsUTWEAMAI, @Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
            C8255OooO0o0.OooOOO0(bsUTWEAMAI, "$this$AnimatedVisibility");
            C6887OooO0oo.SJowARcXwM(this.a, this.f6740b, (OooO0O0) null, this.c, cwbn6pumkk, ((this.d >> 3) & 126) | ((this.e << 3) & 7168), 4);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((C0802BsUTWEAMAI) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n$h(DxDJysLV5r dxDJysLV5r, C0971OooOoO oooOoO, long j, int i) {
        super(5);
        this.a = dxDJysLV5r;
        this.f6739b = oooOoO;
        this.c = j;
        this.d = i;
    }

    public final void a(@NotNull C0953OooO0o0 oooO0o0, boolean z, @NotNull C6955OooO0oO oooO0oO, @Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        int i3;
        C0953OooO0o0 oooO0o02 = oooO0o0;
        boolean z2 = z;
        C6955OooO0oO oooO0oO2 = oooO0oO;
        C3061cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        int i4 = i;
        C8255OooO0o0.OooOOO0(oooO0o0, "$this$null");
        C8255OooO0o0.OooOOO0(oooO0oO2, NotificationCompat.CATEGORY_PROGRESS);
        if ((i4 & 14) == 0) {
            i2 = (((androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk2).OooO0oO(oooO0o0) ? 4 : 2) | i4;
        } else {
            i2 = i4;
        }
        if ((i4 & 112) == 0) {
            i2 |= ((androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk2).OooO0oo(z) ? 32 : 16;
        }
        if ((i4 & 896) == 0) {
            i3 = (((androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk2).OooO0oO(oooO0oO2) ? 256 : 128) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 5851) == 1170) {
            androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk2;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        HISPj7KHQ7.BsUTWEAMAI(z2 || ((oooO0oO2 instanceof C6954OooO0o0) && ((C6954OooO0o0) oooO0oO2).HISPj7KHQ7 > 0), C8368OooOo0o.Oooo0o(oooO0o0.HISPj7KHQ7(OooO.R7N8DF4OVS(OyIbF7L6XB.o0000OO0), this.a), this.f6739b), (C0825OyIbF7L6XB) null, (C0807OooO0O0) null, (String) null, oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk2, -429085079, new a(z, oooO0oO, this.c, i3, this.d)), cwbn6pumkk, 196608, 28);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        a((C0953OooO0o0) obj, ((Boolean) obj2).booleanValue(), (C6955OooO0oO) obj3, (C3061cWbN6pumKk) obj4, ((Number) obj5).intValue());
        return Unit.INSTANCE;
    }
}
