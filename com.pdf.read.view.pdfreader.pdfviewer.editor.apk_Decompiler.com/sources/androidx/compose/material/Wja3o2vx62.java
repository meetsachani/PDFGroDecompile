package androidx.compose.material;

import java.util.ArrayList;
import kotlin.jvm.internal.Ref$IntRef;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.oO0oO0.OooOO0;

public final class Wja3o2vx62 implements OooOOO0 {
    public final /* synthetic */ float HISPj7KHQ7;
    public final /* synthetic */ float Wja3o2vx62;

    public Wja3o2vx62(float f, float f2) {
        this.HISPj7KHQ7 = f;
        this.Wja3o2vx62 = f2;
    }

    public static final void R7N8DF4OVS(ArrayList arrayList, Ref$IntRef ref$IntRef, C1179OooOOOo oooOOOo, float f, ArrayList arrayList2, ArrayList arrayList3, Ref$IntRef ref$IntRef2, ArrayList arrayList4, Ref$IntRef ref$IntRef3, Ref$IntRef ref$IntRef4) {
        if (!arrayList.isEmpty()) {
            ref$IntRef.element = oooOOOo.OooOo00(f) + ref$IntRef.element;
        }
        arrayList.add(OooOO0.o0000oo0(arrayList2));
        arrayList3.add(Integer.valueOf(ref$IntRef2.element));
        arrayList4.add(Integer.valueOf(ref$IntRef.element));
        ref$IntRef.element += ref$IntRef2.element;
        ref$IntRef3.element = Math.max(ref$IntRef3.element, ref$IntRef4.element);
        arrayList2.clear();
        ref$IntRef4.element = 0;
        ref$IntRef2.element = 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00ad A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0000OO.OooOOO BsUTWEAMAI(oOOO0O0O.o0000OO.C1179OooOOOo r24, java.util.List r25, long r26) {
        /*
            r23 = this;
            r0 = r23
            r11 = r24
            java.lang.String r1 = "$this$Layout"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r1)
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            kotlin.jvm.internal.Ref$IntRef r15 = new kotlin.jvm.internal.Ref$IntRef
            r15.<init>()
            kotlin.jvm.internal.Ref$IntRef r10 = new kotlin.jvm.internal.Ref$IntRef
            r10.<init>()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            kotlin.jvm.internal.Ref$IntRef r8 = new kotlin.jvm.internal.Ref$IntRef
            r8.<init>()
            kotlin.jvm.internal.Ref$IntRef r7 = new kotlin.jvm.internal.Ref$IntRef
            r7.<init>()
            int r1 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OyIbF7L6XB(r26)
            r2 = 13
            r3 = 0
            long r5 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Wja3o2vx62(r1, r3, r2)
            java.util.Iterator r16 = r25.iterator()
        L_0x0040:
            boolean r1 = r16.hasNext()
            if (r1 == 0) goto L_0x00d5
            java.lang.Object r1 = r16.next()
            oOOO0O0O.o0000OO.OooOO0o r1 = (oOOO0O0O.o0000OO.C1178OooOO0o) r1
            oOOO0O0O.o0000OO.OooOoO r4 = r1.cWbN6pumKk(r5)
            boolean r1 = r9.isEmpty()
            float r3 = r0.HISPj7KHQ7
            if (r1 != 0) goto L_0x006a
            int r1 = r8.element
            int r2 = r11.OooOo00(r3)
            int r2 = r2 + r1
            int r1 = r4.OooOoOO()
            int r1 = r1 + r2
            int r2 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OyIbF7L6XB(r26)
            if (r1 > r2) goto L_0x0079
        L_0x006a:
            r0 = r4
            r19 = r5
            r25 = r7
            r17 = r8
            r21 = r9
            r22 = r10
            r18 = r12
            r12 = r3
            goto L_0x009a
        L_0x0079:
            float r2 = r0.Wja3o2vx62
            r1 = r12
            r17 = r2
            r2 = r10
            r18 = r12
            r12 = r3
            r3 = r24
            r0 = r4
            r4 = r17
            r19 = r5
            r5 = r9
            r6 = r13
            r25 = r7
            r17 = r8
            r8 = r14
            r21 = r9
            r9 = r15
            r22 = r10
            r10 = r17
            R7N8DF4OVS(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L_0x009a:
            boolean r1 = r21.isEmpty()
            r1 = r1 ^ 1
            r10 = r17
            if (r1 == 0) goto L_0x00ad
            int r1 = r10.element
            int r2 = r11.OooOo00(r12)
            int r2 = r2 + r1
            r10.element = r2
        L_0x00ad:
            r5 = r21
            r5.add(r0)
            int r1 = r10.element
            int r2 = r0.OooOoOO()
            int r2 = r2 + r1
            r10.element = r2
            r7 = r25
            int r1 = r7.element
            int r0 = r0.OooO0oO()
            int r0 = java.lang.Math.max(r1, r0)
            r7.element = r0
            r0 = r23
            r9 = r5
            r8 = r10
            r12 = r18
            r5 = r19
            r10 = r22
            goto L_0x0040
        L_0x00d5:
            r5 = r9
            r22 = r10
            r18 = r12
            r10 = r8
            boolean r0 = r5.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L_0x00f4
            r0 = r23
            float r4 = r0.Wja3o2vx62
            r1 = r18
            r2 = r22
            r3 = r24
            r6 = r13
            r8 = r14
            r9 = r15
            R7N8DF4OVS(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            goto L_0x00f6
        L_0x00f4:
            r0 = r23
        L_0x00f6:
            int r1 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OyIbF7L6XB(r26)
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r1 == r2) goto L_0x0107
            int r1 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OyIbF7L6XB(r26)
        L_0x0103:
            r7 = r1
            r1 = r22
            goto L_0x0112
        L_0x0107:
            int r1 = r15.element
            int r2 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OooO0O0(r26)
            int r1 = java.lang.Math.max(r1, r2)
            goto L_0x0103
        L_0x0112:
            int r1 = r1.element
            int r2 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OooO00o(r26)
            int r8 = java.lang.Math.max(r1, r2)
            androidx.compose.material.AlertDialogKt$AlertDialogFlowRow$1$measure$1 r9 = new androidx.compose.material.AlertDialogKt$AlertDialogFlowRow$1$measure$1
            float r4 = r0.HISPj7KHQ7
            r1 = r9
            r2 = r18
            r3 = r24
            r5 = r7
            r6 = r14
            r1.<init>(r2, r3, r4, r5, r6)
            oOOO0O0O.o0000OO.OooOOO r1 = r11.OooOooo(r7, r8, kotlin.collections.HISPj7KHQ7.BsUTWEAMAI(), r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.Wja3o2vx62.BsUTWEAMAI(oOOO0O0O.o0000OO.OooOOOo, java.util.List, long):oOOO0O0O.o0000OO.OooOOO");
    }
}
