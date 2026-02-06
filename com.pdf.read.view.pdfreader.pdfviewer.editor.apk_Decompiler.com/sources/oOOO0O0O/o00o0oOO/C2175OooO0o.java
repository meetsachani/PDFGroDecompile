package oOOO0O0O.o00O0OoO;

import java.util.Arrays;
import oOOO0O0O.o00O00O.C1919OooOo0o;

/* renamed from: oOOO0O0O.o00O0OoO.OooO0o  reason: case insensitive filesystem */
public final class C2175OooO0o implements C2203Oooo0OO {
    public final long[] BsUTWEAMAI;
    public final long[] DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final int[] Wja3o2vx62;
    private final long durationUs;
    public final long[] eyd3OXAZgV;

    public C2175OooO0o(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.Wja3o2vx62 = iArr;
        this.eyd3OXAZgV = jArr;
        this.DxDJysLV5r = jArr2;
        this.BsUTWEAMAI = jArr3;
        int length = iArr.length;
        this.HISPj7KHQ7 = length;
        if (length > 0) {
            this.durationUs = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.durationUs = 0;
        }
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final Oooo0 getSeekPoints(long j) {
        long[] jArr = this.BsUTWEAMAI;
        int BsUTWEAMAI2 = C1919OooOo0o.BsUTWEAMAI(jArr, j, true);
        long j2 = jArr[BsUTWEAMAI2];
        long[] jArr2 = this.eyd3OXAZgV;
        C2205Oooo0o0 oooo0o0 = new C2205Oooo0o0(j2, jArr2[BsUTWEAMAI2]);
        if (j2 >= j || BsUTWEAMAI2 == this.HISPj7KHQ7 - 1) {
            return new Oooo0(oooo0o0, oooo0o0);
        }
        int i = BsUTWEAMAI2 + 1;
        return new Oooo0(oooo0o0, new C2205Oooo0o0(jArr[i], jArr2[i]));
    }

    public final boolean isSeekable() {
        return true;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.HISPj7KHQ7 + ", sizes=" + Arrays.toString(this.Wja3o2vx62) + ", offsets=" + Arrays.toString(this.eyd3OXAZgV) + ", timeUs=" + Arrays.toString(this.BsUTWEAMAI) + ", durationsUs=" + Arrays.toString(this.DxDJysLV5r) + ")";
    }
}
