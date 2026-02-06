package androidx.compose.foundation.relocation;

import oOOO0O0O.Ooooooo.C1061BsUTWEAMAI;
import oOOO0O0O.Ooooooo.C1062DxDJysLV5r;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;

public final class Wja3o2vx62 implements C1062DxDJysLV5r {
    private final BsUTWEAMAI modifiers = new BsUTWEAMAI(new C1061BsUTWEAMAI[16]);

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0091, code lost:
        if (r13 >= r2) goto L_0x0093;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x008f A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7(oOOO0O0O.o00000OO.DxDJysLV5r r13, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1
            if (r0 == 0) goto L_0x0013
            r0 = r14
            androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1 r0 = (androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1 r0 = new androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1
            r0.<init>(r12, r14)
        L_0x0018:
            java.lang.Object r14 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            int r13 = r0.I$1
            int r2 = r0.I$0
            java.lang.Object r4 = r0.L$1
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            java.lang.Object r5 = r0.L$0
            oOOO0O0O.o00000OO.DxDJysLV5r r5 = (oOOO0O0O.o00000OO.DxDJysLV5r) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            r14 = r5
            goto L_0x0090
        L_0x0034:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x003c:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r14 = r12.modifiers
            int r2 = r14.OooO0Oo()
            if (r2 <= 0) goto L_0x0093
            java.lang.Object[] r14 = r14.OooO0OO()
            r4 = 0
            r11 = r14
            r14 = r13
            r13 = r4
            r4 = r11
        L_0x0050:
            r5 = r4[r13]
            oOOO0O0O.Ooooooo.BsUTWEAMAI r5 = (oOOO0O0O.Ooooooo.C1061BsUTWEAMAI) r5
            r0.L$0 = r14
            r0.L$1 = r4
            r0.I$0 = r2
            r0.I$1 = r13
            r0.label = r3
            oOOO0O0O.o0000OO.OooO0Oo r6 = r5.SJowARcXwM()
            if (r6 != 0) goto L_0x0067
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            goto L_0x008d
        L_0x0067:
            if (r14 != 0) goto L_0x007d
            r7 = r6
            androidx.compose.ui.node.R7N8DF4OVS r7 = (androidx.compose.ui.node.R7N8DF4OVS) r7
            long r7 = r7.OooOO0O()
            long r7 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.Oooo0oo(r7)
            long r9 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
            oOOO0O0O.o00000OO.DxDJysLV5r r7 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.Wja3o2vx62(r9, r7)
            goto L_0x007e
        L_0x007d:
            r7 = r14
        L_0x007e:
            oOOO0O0O.Ooooooo.eyd3OXAZgV r5 = r5.OooO0O0()
            java.lang.Object r5 = r5.R7N8DF4OVS(r7, r6, r0)
            kotlin.coroutines.intrinsics.CoroutineSingletons r6 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r5 != r6) goto L_0x008b
            goto L_0x008d
        L_0x008b:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
        L_0x008d:
            if (r5 != r1) goto L_0x0090
            return r1
        L_0x0090:
            int r13 = r13 + r3
            if (r13 < r2) goto L_0x0050
        L_0x0093:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.relocation.Wja3o2vx62.HISPj7KHQ7(oOOO0O0O.o00000OO.DxDJysLV5r, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final BsUTWEAMAI Wja3o2vx62() {
        return this.modifiers;
    }
}
