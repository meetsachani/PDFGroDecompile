package oOOO0O0O.oOO0OOo;

import oOOO0O0O.o00O00O.HISPj7KHQ7;

public final class BsUTWEAMAI extends HISPj7KHQ7 {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ long[] o0000OOO;
    public final /* synthetic */ int[] o0000OOo;
    public final /* synthetic */ R7N8DF4OVS o0000Oo0;

    public BsUTWEAMAI(R7N8DF4OVS r7n8df4ovs, int i, int i2, long[] jArr, int[] iArr) {
        this.o0000Oo0 = r7n8df4ovs;
        this.o0000OO0 = i;
        this.o0000OO = i2;
        this.o0000OOO = jArr;
        this.o0000OOo = iArr;
    }

    public final int OooOOo0() {
        return this.o0000OO0;
    }

    public final OooO OooOo0(int i) {
        int i2 = this.o0000OO;
        long[] jArr = new long[i2];
        long[] jArr2 = new long[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < this.o0000OO0; i4++) {
            long j = (long) (((i4 ^ i) - 1) >> 31);
            for (int i5 = 0; i5 < i2; i5++) {
                long j2 = jArr[i5];
                long[] jArr3 = this.o0000OOO;
                jArr[i5] = j2 ^ (jArr3[i3 + i5] & j);
                jArr2[i5] = jArr2[i5] ^ (jArr3[(i3 + i2) + i5] & j);
            }
            i3 += i2 * 2;
        }
        R7N8DF4OVS r7n8df4ovs = this.o0000Oo0;
        int OooO = r7n8df4ovs.m;
        OooOO0O oooOO0O = new OooOO0O(jArr);
        int[] iArr = this.o0000OOo;
        return new OooO0o(r7n8df4ovs, new OooO0O0(OooO, oooOO0O, iArr), new OooO0O0(r7n8df4ovs.m, new OooOO0O(jArr2), iArr), 0);
    }
}
