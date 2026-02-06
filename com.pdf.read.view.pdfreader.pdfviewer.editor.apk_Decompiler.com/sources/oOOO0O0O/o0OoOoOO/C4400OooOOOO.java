package oOOO0O0O.o0OOoOOO;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoOOO.OooOOOO  reason: case insensitive filesystem */
public final class C4400OooOOOO {
    public final int BsUTWEAMAI;
    public final int[] DxDJysLV5r;
    public final C4399OooOOO0 HISPj7KHQ7;
    public final long[] R7N8DF4OVS;
    public final long SJowARcXwM;
    public final int Wja3o2vx62;
    public final int[] cWbN6pumKk;
    public final long[] eyd3OXAZgV;

    public C4400OooOOOO(C4399OooOOO0 oooOOO0, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        boolean z = false;
        C3607eyd3OXAZgV.OooO00o(iArr.length == jArr2.length);
        C3607eyd3OXAZgV.OooO00o(jArr.length == jArr2.length);
        C3607eyd3OXAZgV.OooO00o(iArr2.length == jArr2.length ? true : z);
        this.HISPj7KHQ7 = oooOOO0;
        this.eyd3OXAZgV = jArr;
        this.DxDJysLV5r = iArr;
        this.BsUTWEAMAI = i;
        this.R7N8DF4OVS = jArr2;
        this.cWbN6pumKk = iArr2;
        this.SJowARcXwM = j;
        this.Wja3o2vx62 = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public final int HISPj7KHQ7(long j) {
        long[] jArr = this.R7N8DF4OVS;
        for (int Wja3o2vx622 = C4650Oooo0o0.Wja3o2vx62(jArr, j, true); Wja3o2vx622 < jArr.length; Wja3o2vx622++) {
            if ((this.cWbN6pumKk[Wja3o2vx622] & 1) != 0) {
                return Wja3o2vx622;
            }
        }
        return -1;
    }
}
