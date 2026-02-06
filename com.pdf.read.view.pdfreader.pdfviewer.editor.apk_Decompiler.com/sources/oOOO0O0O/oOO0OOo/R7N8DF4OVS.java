package oOOO0O0O.oOO0OOo;

import java.math.BigInteger;
import oOOO0O0O.o00O00O.HISPj7KHQ7;

public final class R7N8DF4OVS extends C8989eyd3OXAZgV {
    private static final int F2M_DEFAULT_COORDS = 6;
    private C8984OooO0oO infinity;
    private int k1;
    private int k2;
    private int k3;
    /* access modifiers changed from: private */
    public int m;

    public R7N8DF4OVS(int i, int i2, int i3, int i4, BigInteger bigInteger, BigInteger bigInteger2) {
        this(i, i2, i3, i4, bigInteger, bigInteger2, (BigInteger) null, (BigInteger) null);
    }

    public final OooO DxDJysLV5r(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        return new OooO0o(this, oooO0Oo, oooO0Oo2, 0);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oOO0OOo.eyd3OXAZgV, oOOO0O0O.oOO0OOo.R7N8DF4OVS, oOOO0O0O.oOO0OOo.SJowARcXwM] */
    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oOO0OOo.OooO0oO, oOOO0O0O.oOO0OOo.OooO0o] */
    public final SJowARcXwM HISPj7KHQ7() {
        int i = this.m;
        int i2 = this.k1;
        int i3 = this.k2;
        int i4 = this.k3;
        C8982OooO0Oo oooO0Oo = this.Wja3o2vx62;
        C8982OooO0Oo oooO0Oo2 = this.eyd3OXAZgV;
        BigInteger bigInteger = this.DxDJysLV5r;
        BigInteger bigInteger2 = this.BsUTWEAMAI;
        ? eyd3oxazgv = new C8989eyd3OXAZgV(i, i2, i3, i4);
        eyd3oxazgv.m = i;
        eyd3oxazgv.k1 = i2;
        eyd3oxazgv.k2 = i3;
        eyd3oxazgv.k3 = i4;
        eyd3oxazgv.DxDJysLV5r = bigInteger;
        eyd3oxazgv.BsUTWEAMAI = bigInteger2;
        eyd3oxazgv.infinity = new OooO0o(eyd3oxazgv, (C8982OooO0Oo) null, (C8982OooO0Oo) null, 0);
        eyd3oxazgv.Wja3o2vx62 = oooO0Oo;
        eyd3oxazgv.eyd3OXAZgV = oooO0Oo2;
        eyd3oxazgv.R7N8DF4OVS = 6;
        return eyd3oxazgv;
    }

    public final OooO OooO00o() {
        return this.infinity;
    }

    public final boolean OooO0o(int i) {
        return i == 0 || i == 1 || i == 6;
    }

    public final int OyIbF7L6XB() {
        return this.m;
    }

    public final C8982OooO0Oo SJowARcXwM(BigInteger bigInteger) {
        int i;
        int[] iArr;
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > (i = this.m)) {
            throw new IllegalArgumentException("x value invalid in F2m field element");
        }
        int i2 = this.k2;
        int i3 = this.k3;
        if ((i2 | i3) == 0) {
            iArr = new int[]{this.k1};
        } else {
            iArr = new int[]{this.k1, i2, i3};
        }
        return new OooO0O0(i, new OooOO0O(bigInteger), iArr);
    }

    public final HISPj7KHQ7 Wja3o2vx62(OooO[] oooOArr, int i) {
        int[] iArr;
        int i2 = (this.m + 63) >>> 6;
        int i3 = this.k2;
        if (i3 == 0 && this.k3 == 0) {
            iArr = new int[]{this.k1};
        } else {
            iArr = new int[]{this.k1, i3, this.k3};
        }
        long[] jArr = new long[(i * i2 * 2)];
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            OooO oooO = oooOArr[i5];
            ((OooO0O0) oooO.Wja3o2vx62).R7N8DF4OVS.cWbN6pumKk(jArr, i4);
            int i6 = i4 + i2;
            ((OooO0O0) oooO.eyd3OXAZgV).R7N8DF4OVS.cWbN6pumKk(jArr, i6);
            i4 = i6 + i2;
        }
        return new BsUTWEAMAI(this, i, i2, jArr, iArr);
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oOO0OOo.OooO0oO, oOOO0O0O.oOO0OOo.OooO0o] */
    public R7N8DF4OVS(int i, int i2, int i3, int i4, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        super(i, i2, i3, i4);
        this.m = i;
        this.k1 = i2;
        this.k2 = i3;
        this.k3 = i4;
        this.DxDJysLV5r = bigInteger3;
        this.BsUTWEAMAI = bigInteger4;
        this.infinity = new OooO0o(this, (C8982OooO0Oo) null, (C8982OooO0Oo) null, 0);
        this.Wja3o2vx62 = SJowARcXwM(bigInteger);
        this.eyd3OXAZgV = SJowARcXwM(bigInteger2);
        this.R7N8DF4OVS = 6;
    }

    public R7N8DF4OVS(int i, int i2, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this(i, i2, 0, 0, bigInteger, bigInteger2, bigInteger3, bigInteger4);
    }
}
