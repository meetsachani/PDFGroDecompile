package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOO;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

public final class a$f extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ OooO0O0 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f6554b;
    public final /* synthetic */ OooOOOO c;
    public final /* synthetic */ Function1<String, Unit> d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$f(OooO0O0 oooO0O0, String str, OooOOOO oooOOOO, Function1<? super String, Unit> function1, int i, int i2) {
        super(2);
        this.a = oooO0O0;
        this.f6554b = str;
        this.c = oooOOOO;
        this.d = function1;
        this.e = i;
        this.f = i2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00b7, code lost:
        if ((r12 & 8) != 0) goto L_0x00a9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(@org.jetbrains.annotations.Nullable oOOO0O0O.o00oO0o.C3061cWbN6pumKk r20, int r21) {
        /*
            r19 = this;
            r0 = r19
            oOOO0O0O.o000000o.OooO0O0 r1 = r0.a
            java.lang.String r2 = r0.f6554b
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOO r3 = r0.c
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r4 = r0.d
            int r5 = r0.e
            r11 = r5 | 1
            int r12 = r0.f
            r6 = r20
            androidx.compose.runtime.DxDJysLV5r r6 = (androidx.compose.runtime.DxDJysLV5r) r6
            r7 = -1950835232(0xffffffff8bb89de0, float:-7.1111766E-32)
            r6.o0ooOOo(r7)
            r7 = r12 & 1
            if (r7 == 0) goto L_0x0021
            r5 = r5 | 7
            goto L_0x0031
        L_0x0021:
            r5 = r11 & 14
            if (r5 != 0) goto L_0x0030
            boolean r5 = r6.OooO0oO(r1)
            if (r5 == 0) goto L_0x002d
            r5 = 4
            goto L_0x002e
        L_0x002d:
            r5 = 2
        L_0x002e:
            r5 = r5 | r11
            goto L_0x0031
        L_0x0030:
            r5 = r11
        L_0x0031:
            r8 = r12 & 2
            if (r8 == 0) goto L_0x0038
            r5 = r5 | 48
            goto L_0x0048
        L_0x0038:
            r9 = r11 & 112(0x70, float:1.57E-43)
            if (r9 != 0) goto L_0x0048
            boolean r9 = r6.OooO0oO(r2)
            if (r9 == 0) goto L_0x0045
            r9 = 32
            goto L_0x0047
        L_0x0045:
            r9 = 16
        L_0x0047:
            r5 = r5 | r9
        L_0x0048:
            r9 = r11 & 896(0x380, float:1.256E-42)
            if (r9 != 0) goto L_0x005c
            r9 = r12 & 4
            if (r9 != 0) goto L_0x0059
            boolean r9 = r6.OooO0oO(r3)
            if (r9 == 0) goto L_0x0059
            r9 = 256(0x100, float:3.59E-43)
            goto L_0x005b
        L_0x0059:
            r9 = 128(0x80, float:1.794E-43)
        L_0x005b:
            r5 = r5 | r9
        L_0x005c:
            r9 = r11 & 7168(0x1c00, float:1.0045E-41)
            if (r9 != 0) goto L_0x0070
            r9 = r12 & 8
            if (r9 != 0) goto L_0x006d
            boolean r9 = r6.OooO0oO(r4)
            if (r9 == 0) goto L_0x006d
            r9 = 2048(0x800, float:2.87E-42)
            goto L_0x006f
        L_0x006d:
            r9 = 1024(0x400, float:1.435E-42)
        L_0x006f:
            r5 = r5 | r9
        L_0x0070:
            r9 = r5 & 5851(0x16db, float:8.199E-42)
            r10 = 1170(0x492, float:1.64E-42)
            if (r9 != r10) goto L_0x0085
            boolean r9 = r6.OoooO0()
            if (r9 != 0) goto L_0x007d
            goto L_0x0085
        L_0x007d:
            r6.o0OoOo0()
        L_0x0080:
            r7 = r1
            r8 = r2
            r9 = r3
            r10 = r4
            goto L_0x00d0
        L_0x0085:
            r6.o00O0O()
            boolean r9 = r6.Oooo0oO()
            if (r9 == 0) goto L_0x00ac
            if (r7 == 0) goto L_0x0092
            oOOO0O0O.o000000o.OyIbF7L6XB r1 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
        L_0x0092:
            if (r8 == 0) goto L_0x0096
            java.lang.String r2 = "https://cdn-f.adsmoloco.com/moloco-cdn/privacy.html"
        L_0x0096:
            r7 = r12 & 4
            if (r7 == 0) goto L_0x00a0
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOo r3 = com.moloco.sdk.service_locator.SJowARcXwM.HISPj7KHQ7()
            r5 = r5 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x00a0:
            r7 = r12 & 8
            if (r7 == 0) goto L_0x00ba
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.a$e r4 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.a$e
            r4.<init>(r3, r2)
        L_0x00a9:
            r5 = r5 & -7169(0xffffffffffffe3ff, float:NaN)
            goto L_0x00ba
        L_0x00ac:
            r6.o0OoOo0()
            r7 = r12 & 4
            if (r7 == 0) goto L_0x00b5
            r5 = r5 & -897(0xfffffffffffffc7f, float:NaN)
        L_0x00b5:
            r7 = r12 & 8
            if (r7 == 0) goto L_0x00ba
            goto L_0x00a9
        L_0x00ba:
            r6.OooOoO0()
            r7 = r5 & 126(0x7e, float:1.77E-43)
            int r5 = r5 >> 3
            r5 = r5 & 896(0x380, float:1.256E-42)
            r17 = r7 | r5
            r18 = 0
            r13 = r1
            r14 = r2
            r15 = r4
            r16 = r6
            oOOO0O0O.o00O0O.SJowARcXwM.SJowARcXwM(r13, r14, r15, r16, r17, r18)
            goto L_0x0080
        L_0x00d0:
            androidx.compose.runtime.OooO0Oo r1 = r6.OooOoo0()
            if (r1 != 0) goto L_0x00d7
            goto L_0x00e0
        L_0x00d7:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.a$f r2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.a$f
            r6 = r2
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r1.OooOoO0(r2)
        L_0x00e0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.a$f.a(oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }
}
