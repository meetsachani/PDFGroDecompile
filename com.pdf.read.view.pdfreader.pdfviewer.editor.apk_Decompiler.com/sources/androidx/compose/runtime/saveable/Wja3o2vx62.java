package androidx.compose.runtime.saveable;

public abstract class Wja3o2vx62 {
    private static final int MaxSupportedRadix = 36;

    public static final String HISPj7KHQ7(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00a2, code lost:
        if (r0 == oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()) goto L_0x00a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0038, code lost:
        r0 = r6.DxDJysLV5r(r13);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object Wja3o2vx62(java.lang.Object[] r8, oOOO0O0O.o000OOo.C1439BsUTWEAMAI r9, kotlin.jvm.functions.Function0 r10, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r11, int r12, int r13) {
        /*
            r13 = r13 & 2
            if (r13 == 0) goto L_0x0008
            oOOO0O0O.o000OOo.BsUTWEAMAI r9 = androidx.compose.runtime.saveable.cWbN6pumKk.HISPj7KHQ7()
        L_0x0008:
            androidx.compose.runtime.DxDJysLV5r r11 = (androidx.compose.runtime.DxDJysLV5r) r11
            int r13 = r11.Oooo0o0()
            int r0 = MaxSupportedRadix
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOO0o(r0)
            java.lang.String r13 = java.lang.Integer.toString(r13, r0)
            java.lang.String r0 = "toString(this, checkRadix(radix))"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r13, r0)
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r9, r0)
            oOOO0O0O.o00oO0o.OoooOo0 r0 = androidx.compose.runtime.saveable.R7N8DF4OVS.HISPj7KHQ7()
            java.lang.Object r0 = r11.OooOOOO(r0)
            r6 = r0
            oOOO0O0O.o000OOo.eyd3OXAZgV r6 = (oOOO0O0O.o000OOo.C1444eyd3OXAZgV) r6
            java.lang.Object r0 = r11.OooooOo()
            java.lang.Object r1 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r0 != r1) goto L_0x005f
            if (r6 == 0) goto L_0x004a
            java.lang.Object r0 = r6.DxDJysLV5r(r13)
            if (r0 == 0) goto L_0x004a
            r1 = r9
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r1 = (com.moloco.sdk.acm.eventprocessing.Wja3o2vx62) r1
            java.lang.Object r1 = r1.o0000OOO
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Object r0 = r1.invoke(r0)
            goto L_0x004b
        L_0x004a:
            r0 = 0
        L_0x004b:
            if (r0 != 0) goto L_0x0051
            java.lang.Object r0 = r10.invoke()
        L_0x0051:
            r4 = r0
            androidx.compose.runtime.saveable.eyd3OXAZgV r7 = new androidx.compose.runtime.saveable.eyd3OXAZgV
            r0 = r7
            r1 = r9
            r2 = r6
            r3 = r13
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r11.o000000(r7)
        L_0x005f:
            r1 = r0
            androidx.compose.runtime.saveable.eyd3OXAZgV r1 = (androidx.compose.runtime.saveable.eyd3OXAZgV) r1
            java.lang.Object r0 = r1.cWbN6pumKk(r8)
            if (r0 != 0) goto L_0x006c
            java.lang.Object r0 = r10.invoke()
        L_0x006c:
            r10 = r0
            boolean r0 = r11.OooO(r1)
            r12 = r12 & 112(0x70, float:1.57E-43)
            r12 = r12 ^ 48
            r2 = 32
            if (r12 <= r2) goto L_0x0082
            boolean r12 = r11.OooO(r9)
            if (r12 != 0) goto L_0x0080
            goto L_0x0082
        L_0x0080:
            r12 = 1
            goto L_0x0083
        L_0x0082:
            r12 = 0
        L_0x0083:
            r12 = r12 | r0
            boolean r0 = r11.OooO(r6)
            r12 = r12 | r0
            boolean r0 = r11.OooO0oO(r13)
            r12 = r12 | r0
            boolean r0 = r11.OooO(r10)
            r12 = r12 | r0
            boolean r0 = r11.OooO(r8)
            r12 = r12 | r0
            java.lang.Object r0 = r11.OooooOo()
            if (r12 != 0) goto L_0x00a4
            java.lang.Object r12 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r0 != r12) goto L_0x00b2
        L_0x00a4:
            androidx.compose.runtime.saveable.RememberSaveableKt$rememberSaveable$1$1 r12 = new androidx.compose.runtime.saveable.RememberSaveableKt$rememberSaveable$1$1
            r0 = r12
            r2 = r9
            r3 = r6
            r4 = r13
            r5 = r10
            r6 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r11.o000000(r12)
        L_0x00b2:
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r11.OooooO0(r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.saveable.Wja3o2vx62.Wja3o2vx62(java.lang.Object[], oOOO0O0O.o000OOo.BsUTWEAMAI, kotlin.jvm.functions.Function0, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):java.lang.Object");
    }
}
