package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6955OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0OO;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0953OooO0o0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

public final class j$a extends Lambda implements Function7<C0953OooO0o0, Boolean, C6955OooO0oO, Function1<? super Boolean, ? extends Unit>, Function0<? extends Unit>, C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ Function5<C0953OooO0o0, Boolean, Function0<Unit>, C3061cWbN6pumKk, Integer, Unit> a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f6717b;

    public static final class a extends Lambda implements Function0<Unit> {
        public final /* synthetic */ C6955OooO0oO a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f6718b;
        public final /* synthetic */ Function1<Boolean, Unit> c;
        public final /* synthetic */ boolean d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(C6955OooO0oO oooO0oO, Function0<Unit> function0, Function1<? super Boolean, Unit> function1, boolean z) {
            super(0);
            this.a = oooO0oO;
            this.f6718b = function0;
            this.c = function1;
            this.d = z;
        }

        public final void a() {
            if (this.a instanceof OooO0OO) {
                this.f6718b.invoke();
            } else {
                this.c.invoke(Boolean.valueOf(!this.d));
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j$a(Function5<? super C0953OooO0o0, ? super Boolean, ? super Function0<Unit>, ? super C3061cWbN6pumKk, ? super Integer, Unit> function5, int i) {
        super(7);
        this.a = function5;
        this.f6717b = i;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: kotlin.jvm.functions.Function0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(@org.jetbrains.annotations.NotNull oOOO0O0O.OooooOo.C0953OooO0o0 r9, boolean r10, @org.jetbrains.annotations.NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6955OooO0oO r11, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r12, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r13, @org.jetbrains.annotations.Nullable oOOO0O0O.o00oO0o.C3061cWbN6pumKk r14, int r15) {
        /*
            r8 = this;
            java.lang.String r0 = "$this$null"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r0)
            java.lang.String r0 = "progress"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r0)
            java.lang.String r0 = "onShouldPlay"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)
            java.lang.String r0 = "onShouldReplay"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r0)
            r0 = r15 & 14
            r1 = 4
            if (r0 != 0) goto L_0x0027
            r0 = r14
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            boolean r0 = r0.OooO0oO(r9)
            if (r0 == 0) goto L_0x0024
            r0 = r1
            goto L_0x0025
        L_0x0024:
            r0 = 2
        L_0x0025:
            r0 = r0 | r15
            goto L_0x0028
        L_0x0027:
            r0 = r15
        L_0x0028:
            r2 = r15 & 112(0x70, float:1.57E-43)
            if (r2 != 0) goto L_0x003b
            r2 = r14
            androidx.compose.runtime.DxDJysLV5r r2 = (androidx.compose.runtime.DxDJysLV5r) r2
            boolean r2 = r2.OooO0oo(r10)
            if (r2 == 0) goto L_0x0038
            r2 = 32
            goto L_0x003a
        L_0x0038:
            r2 = 16
        L_0x003a:
            r0 = r0 | r2
        L_0x003b:
            r2 = r15 & 896(0x380, float:1.256E-42)
            if (r2 != 0) goto L_0x004e
            r2 = r14
            androidx.compose.runtime.DxDJysLV5r r2 = (androidx.compose.runtime.DxDJysLV5r) r2
            boolean r2 = r2.OooO0oO(r11)
            if (r2 == 0) goto L_0x004b
            r2 = 256(0x100, float:3.59E-43)
            goto L_0x004d
        L_0x004b:
            r2 = 128(0x80, float:1.794E-43)
        L_0x004d:
            r0 = r0 | r2
        L_0x004e:
            r2 = r15 & 7168(0x1c00, float:1.0045E-41)
            if (r2 != 0) goto L_0x0061
            r2 = r14
            androidx.compose.runtime.DxDJysLV5r r2 = (androidx.compose.runtime.DxDJysLV5r) r2
            boolean r2 = r2.OooO0oO(r12)
            if (r2 == 0) goto L_0x005e
            r2 = 2048(0x800, float:2.87E-42)
            goto L_0x0060
        L_0x005e:
            r2 = 1024(0x400, float:1.435E-42)
        L_0x0060:
            r0 = r0 | r2
        L_0x0061:
            r2 = 57344(0xe000, float:8.0356E-41)
            r15 = r15 & r2
            if (r15 != 0) goto L_0x0076
            r15 = r14
            androidx.compose.runtime.DxDJysLV5r r15 = (androidx.compose.runtime.DxDJysLV5r) r15
            boolean r15 = r15.OooO0oO(r13)
            if (r15 == 0) goto L_0x0073
            r15 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0075
        L_0x0073:
            r15 = 8192(0x2000, float:1.14794E-41)
        L_0x0075:
            r0 = r0 | r15
        L_0x0076:
            r15 = 374491(0x5b6db, float:5.24774E-40)
            r15 = r15 & r0
            r2 = 74898(0x12492, float:1.04954E-40)
            if (r15 != r2) goto L_0x008d
            r15 = r14
            androidx.compose.runtime.DxDJysLV5r r15 = (androidx.compose.runtime.DxDJysLV5r) r15
            boolean r2 = r15.OoooO0()
            if (r2 != 0) goto L_0x0089
            goto L_0x008d
        L_0x0089:
            r15.o0OoOo0()
            goto L_0x00de
        L_0x008d:
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r10)
            java.lang.Object[] r15 = new java.lang.Object[]{r11, r13, r12, r15}
            r6 = r14
            androidx.compose.runtime.DxDJysLV5r r6 = (androidx.compose.runtime.DxDJysLV5r) r6
            r14 = -568225417(0xffffffffde219177, float:-2.91055434E18)
            r6.o0ooOO0(r14)
            r14 = 0
            r2 = r14
            r3 = r2
        L_0x00a1:
            if (r2 >= r1) goto L_0x00ad
            r4 = r15[r2]
            boolean r4 = r6.OooO0oO(r4)
            r3 = r3 | r4
            int r2 = r2 + 1
            goto L_0x00a1
        L_0x00ad:
            java.lang.Object r15 = r6.OooooOo()
            if (r3 != 0) goto L_0x00b9
            java.lang.Object r1 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r15 != r1) goto L_0x00c1
        L_0x00b9:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.j$a$a r15 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.j$a$a
            r15.<init>(r11, r13, r12, r10)
            r6.o000000(r15)
        L_0x00c1:
            r6.OooOo(r14)
            r5 = r15
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            kotlin.jvm.functions.Function5<oOOO0O0O.OooooOo.OooO0o0, java.lang.Boolean, kotlin.jvm.functions.Function0<kotlin.Unit>, oOOO0O0O.o00oO0o.cWbN6pumKk, java.lang.Integer, kotlin.Unit> r2 = r8.a
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r10)
            r10 = r0 & 126(0x7e, float:1.77E-43)
            int r11 = r8.f6717b
            int r11 = r11 << 9
            r11 = r11 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r11
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)
            r3 = r9
            r2.invoke(r3, r4, r5, r6, r7)
        L_0x00de:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.j$a.a(oOOO0O0O.OooooOo.OooO0o0, boolean, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0oO, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, oOOO0O0O.o00oO0o.cWbN6pumKk, int):void");
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        a((C0953OooO0o0) obj, ((Boolean) obj2).booleanValue(), (C6955OooO0oO) obj3, (Function1) obj4, (Function0) obj5, (C3061cWbN6pumKk) obj6, ((Number) obj7).intValue());
        return Unit.INSTANCE;
    }
}
