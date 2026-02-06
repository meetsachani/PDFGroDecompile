package oOOO0O0O.oO00OoOo;

import java.io.IOException;
import java.util.Arrays;
import oOOO0O0O.oOOoOOO0.C9555BsUTWEAMAI;
import oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9566OooO0oo;
import oOOO0O0O.oOOoOOO0.C9571OyIbF7L6XB;

/* renamed from: oOOO0O0O.oO00OoOo.OooO0O0  reason: case insensitive filesystem */
public final class C7367OooO0O0 extends C7365HISPj7KHQ7 {
    private C7366OooO00o objectNumbers = null;
    private final int[] w = new int[3];
    private final C7370OooO0o xrefTrailerResolver;

    public C7367OooO0O0(C9566OooO0oo oooO0oo, C9555BsUTWEAMAI bsUTWEAMAI, C7370OooO0o oooO0o) {
        super(new C7364DxDJysLV5r(oooO0oo.o0000Oo()));
        this.Wja3o2vx62 = bsUTWEAMAI;
        this.xrefTrailerResolver = oooO0o;
        try {
            OooOOO0(oooO0oo);
        } catch (IOException e) {
            C7369OooO0Oo oooO0Oo = this.HISPj7KHQ7;
            if (oooO0Oo != null) {
                oooO0Oo.close();
            }
            this.Wja3o2vx62 = null;
            throw e;
        }
    }

    public static long OooOOOO(int i, int i2, byte[] bArr) {
        long j = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j += (((long) bArr[i3 + i]) & 255) << (((i2 - i3) - 1) * 8);
        }
        return j;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x006e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOO() {
        /*
            r12 = this;
            int[] r0 = r12.w
            r1 = 0
            r2 = r0[r1]
            r3 = 1
            r4 = r0[r3]
            int r2 = r2 + r4
            r4 = 2
            r0 = r0[r4]
            int r2 = r2 + r0
            byte[] r0 = new byte[r2]
        L_0x000f:
            oOOO0O0O.oO00OoOo.OooO0Oo r2 = r12.HISPj7KHQ7
            boolean r5 = r2.R7N8DF4OVS()
            if (r5 != 0) goto L_0x006c
            oOOO0O0O.oO00OoOo.OooO00o r5 = r12.objectNumbers
            boolean r5 = r5.hasNext()
            if (r5 == 0) goto L_0x006c
            r2.read(r0)
            oOOO0O0O.oO00OoOo.OooO00o r2 = r12.objectNumbers
            java.lang.Long r2 = r2.next()
            long r5 = r2.longValue()
            int[] r2 = r12.w
            r2 = r2[r1]
            if (r2 != 0) goto L_0x0034
            r2 = r3
            goto L_0x0039
        L_0x0034:
            long r7 = OooOOOO(r1, r2, r0)
            int r2 = (int) r7
        L_0x0039:
            if (r2 != 0) goto L_0x003c
            goto L_0x000f
        L_0x003c:
            int[] r7 = r12.w
            r8 = r7[r1]
            r7 = r7[r3]
            long r7 = OooOOOO(r8, r7, r0)
            if (r2 != r3) goto L_0x0057
            int[] r9 = r12.w
            r10 = r9[r1]
            r11 = r9[r3]
            int r10 = r10 + r11
            r9 = r9[r4]
            long r9 = OooOOOO(r10, r9, r0)
            int r9 = (int) r9
            goto L_0x0058
        L_0x0057:
            r9 = r1
        L_0x0058:
            oOOO0O0O.oOOoOOO0.OooO0o0 r10 = new oOOO0O0O.oOOoOOO0.OooO0o0
            r10.<init>(r5, r9)
            if (r2 != r3) goto L_0x0065
            oOOO0O0O.oO00OoOo.OooO0o r2 = r12.xrefTrailerResolver
            r2.OyIbF7L6XB(r10, r7)
            goto L_0x000f
        L_0x0065:
            oOOO0O0O.oO00OoOo.OooO0o r2 = r12.xrefTrailerResolver
            long r5 = -r7
            r2.OyIbF7L6XB(r10, r5)
            goto L_0x000f
        L_0x006c:
            if (r2 == 0) goto L_0x0071
            r2.close()
        L_0x0071:
            r0 = 0
            r12.Wja3o2vx62 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00OoOo.C7367OooO0O0.OooOOO():void");
    }

    public final void OooOOO0(C9566OooO0oo oooO0oo) {
        C9557HISPj7KHQ7 Oooo000 = oooO0oo.Oooo000(C9559OooO00o.o00OO0oO);
        if (Oooo000 == null) {
            throw new IOException("/W array is missing in Xref stream");
        } else if (Oooo000.size() == 3) {
            for (int i = 0; i < 3; i++) {
                this.w[i] = Oooo000.OoooO00(i, 0);
            }
            int[] iArr = this.w;
            if (iArr[0] < 0 || iArr[1] < 0 || iArr[2] < 0) {
                throw new IOException("Incorrect /W array in XRef: " + Arrays.toString(this.w));
            }
            C9557HISPj7KHQ7 Oooo0002 = oooO0oo.Oooo000(C9559OooO00o.o000oo0);
            if (Oooo0002 == null) {
                Oooo0002 = new C9557HISPj7KHQ7();
                Oooo0002.OooOoOO(C9571OyIbF7L6XB.o0000OO0);
                Oooo0002.OooOoOO(C9571OyIbF7L6XB.Oooo00O((long) oooO0oo.o0OOO0o(C9559OooO00o.o00O0oO, (C9559OooO00o) null, 0)));
            }
            if (Oooo0002.size() == 0 || Oooo0002.size() % 2 == 1) {
                throw new IOException("Wrong number of values for /Index array in XRef: " + Arrays.toString(this.w));
            }
            this.objectNumbers = new C7366OooO00o(Oooo0002);
        } else {
            throw new IOException("Wrong number of values for /W array in XRef: " + Arrays.toString(this.w));
        }
    }
}
