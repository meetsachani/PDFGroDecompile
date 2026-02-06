package oOOO0O0O.OoooOo0;

import oOOO0O0O.OoooOoO.C0799HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooOo0.OooOo00  reason: case insensitive filesystem */
public abstract class C0791OooOo00 {
    /* access modifiers changed from: private */
    public static final Object DELETED = new Object();

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000f, code lost:
        r0 = r3.o0000OOO;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void DxDJysLV5r(oOOO0O0O.OoooOo0.C0789OooOOoo r3, int r4) {
        /*
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            int[] r0 = r3.o0000OO
            int r1 = r3.o0000OOo
            int r4 = oOOO0O0O.OoooOoO.C0799HISPj7KHQ7.HISPj7KHQ7(r1, r4, r0)
            if (r4 < 0) goto L_0x001c
            java.lang.Object[] r0 = r3.o0000OOO
            r1 = r0[r4]
            java.lang.Object r2 = DELETED
            if (r1 == r2) goto L_0x001c
            r0[r4] = r2
            r4 = 1
            r3.o0000OO0 = r4
        L_0x001c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooOo0.C0791OooOo00.DxDJysLV5r(oOOO0O0O.OoooOo0.OooOOoo, int):void");
    }

    public static final void HISPj7KHQ7(C0789OooOOoo oooOOoo) {
        int i = oooOOoo.o0000OOo;
        int[] iArr = oooOOoo.o0000OO;
        Object[] objArr = oooOOoo.o0000OOO;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != DELETED) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        oooOOoo.o0000OO0 = false;
        oooOOoo.o0000OOo = i2;
    }

    public static final Object eyd3OXAZgV(C0789OooOOoo oooOOoo, int i) {
        Object obj;
        C8255OooO0o0.OooOOO0(oooOOoo, "<this>");
        int HISPj7KHQ7 = C0799HISPj7KHQ7.HISPj7KHQ7(oooOOoo.o0000OOo, i, oooOOoo.o0000OO);
        if (HISPj7KHQ7 < 0 || (obj = oooOOoo.o0000OOO[HISPj7KHQ7]) == DELETED) {
            return null;
        }
        return obj;
    }
}
