package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;

public final class OooO00o implements C8510cWbN6pumKk {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ C8510cWbN6pumKk o0000OO0;
    public final /* synthetic */ OooO0OO o0000OOO;
    public final /* synthetic */ String o0000OOo;
    public final /* synthetic */ Ref$ObjectRef o0000Oo0;

    public OooO00o(C8510cWbN6pumKk cwbn6pumkk, boolean z, OooO0OO oooO0OO, String str, Ref$ObjectRef ref$ObjectRef) {
        this.o0000OO0 = cwbn6pumkk;
        this.o0000OO = z;
        this.o0000OOO = oooO0OO;
        this.o0000OOo = str;
        this.o0000Oo0 = ref$ObjectRef;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00ef  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object emit(java.lang.Object r10, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.e$p$a$a
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.e$p$a$a r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.e$p$a$a) r0
            int r1 = r0.f6617b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f6617b = r1
            goto L_0x0018
        L_0x0013:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.e$p$a$a r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.e$p$a$a
            r0.<init>(r9, r11)
        L_0x0018:
            java.lang.Object r11 = r0.a
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f6617b
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L_0x0058
            if (r2 == r6) goto L_0x0048
            if (r2 == r5) goto L_0x0037
            if (r2 != r4) goto L_0x002f
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x010f
        L_0x002f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x0037:
            java.lang.Object r10 = r0.f
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOO0o r10 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6945OooOO0o) r10
            java.lang.Object r2 = r0.e
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r2 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r2
            java.lang.Object r5 = r0.c
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO00o r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO00o) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x00df
        L_0x0048:
            java.lang.Object r10 = r0.f
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOO0o r10 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6945OooOO0o) r10
            java.lang.Object r2 = r0.e
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r2 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r2
            java.lang.Object r5 = r0.c
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO00o r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO00o) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x0088
        L_0x0058:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOO0o r10 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6945OooOO0o) r10
            boolean r11 = r9.o0000OO
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0OO r2 = r9.o0000OOO
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r7 = r9.o0000OO0
            if (r11 == 0) goto L_0x00be
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.SJowARcXwM r11 = r2.eyd3OXAZgV
            java.lang.String r2 = r10.HISPj7KHQ7
            r0.c = r9
            r0.e = r7
            r0.f = r10
            r0.f6617b = r6
            r11.getClass()
            kotlinx.coroutines.eyd3OXAZgV r5 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j$d r6 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j$d
            java.lang.String r8 = r9.o0000OOo
            r6.<init>(r2, r11, r8, r3)
            java.lang.Object r11 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r5, r6, r0)
            if (r11 != r1) goto L_0x0086
            return r1
        L_0x0086:
            r5 = r9
            r2 = r7
        L_0x0088:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.cWbN6pumKk r11 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.cWbN6pumKk) r11
            boolean r6 = r11 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.eyd3OXAZgV
            if (r6 == 0) goto L_0x0098
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.eyd3OXAZgV r11 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.eyd3OXAZgV) r11
            java.io.File r11 = r11.HISPj7KHQ7
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r10, r11)
            goto L_0x00fe
        L_0x0098:
            boolean r6 = r11 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.BsUTWEAMAI
            if (r6 == 0) goto L_0x00a6
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.BsUTWEAMAI r11 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.BsUTWEAMAI) r11
            java.io.File r11 = r11.HISPj7KHQ7
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r10, r11)
            goto L_0x00fe
        L_0x00a6:
            boolean r10 = r11 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.DxDJysLV5r
            if (r10 == 0) goto L_0x00b8
            kotlin.jvm.internal.Ref$ObjectRef r10 = r5.o0000Oo0
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.DxDJysLV5r r11 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.DxDJysLV5r) r11
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.BsUTWEAMAI r11 = r11.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k r11 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6938OooO0o0.Wja3o2vx62(r11)
            r10.element = r11
        L_0x00b6:
            r5 = r3
            goto L_0x00fe
        L_0x00b8:
            kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException
            r10.<init>()
            throw r10
        L_0x00be:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.SJowARcXwM r11 = r2.eyd3OXAZgV
            java.lang.String r2 = r10.HISPj7KHQ7
            r0.c = r9
            r0.e = r7
            r0.f = r10
            r0.f6617b = r5
            r11.getClass()
            kotlinx.coroutines.eyd3OXAZgV r5 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j$b r6 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j$b
            r6.<init>(r2, r11, r3)
            java.lang.Object r11 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r5, r6, r0)
            if (r11 != r1) goto L_0x00dd
            return r1
        L_0x00dd:
            r5 = r9
            r2 = r7
        L_0x00df:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.cWbN6pumKk r11 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.cWbN6pumKk) r11
            boolean r6 = r11 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.R7N8DF4OVS
            if (r6 == 0) goto L_0x00ef
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.R7N8DF4OVS r11 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.R7N8DF4OVS) r11
            java.io.File r11 = r11.HISPj7KHQ7
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r10, r11)
            goto L_0x00fe
        L_0x00ef:
            boolean r10 = r11 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.BsUTWEAMAI
            if (r10 == 0) goto L_0x0112
            kotlin.jvm.internal.Ref$ObjectRef r10 = r5.o0000Oo0
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.BsUTWEAMAI r11 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.BsUTWEAMAI) r11
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k r11 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6938OooO0o0.Wja3o2vx62(r11)
            r10.element = r11
            goto L_0x00b6
        L_0x00fe:
            if (r5 == 0) goto L_0x010f
            r0.c = r3
            r0.e = r3
            r0.f = r3
            r0.f6617b = r4
            java.lang.Object r10 = r2.emit(r5, r0)
            if (r10 != r1) goto L_0x010f
            return r1
        L_0x010f:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L_0x0112:
            kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException
            r10.<init>()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO00o.emit(java.lang.Object, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
