package oOOO0O0O.o0OOo0oO;

import java.util.Arrays;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0oO.SJowARcXwM  reason: case insensitive filesystem */
public final class C4343SJowARcXwM implements C4333OooOo0O {
    public final long[] BsUTWEAMAI;
    public final long[] DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final int[] Wja3o2vx62;
    private final long durationUs;
    public final long[] eyd3OXAZgV;

    public C4343SJowARcXwM(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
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

    public final C4332OooOo00 getSeekPoints(long j) {
        long[] jArr = this.BsUTWEAMAI;
        int R7N8DF4OVS = C4650Oooo0o0.R7N8DF4OVS(jArr, j, true);
        long j2 = jArr[R7N8DF4OVS];
        long[] jArr2 = this.eyd3OXAZgV;
        C4334OooOo0o oooOo0o = new C4334OooOo0o(j2, jArr2[R7N8DF4OVS]);
        if (j2 >= j || R7N8DF4OVS == this.HISPj7KHQ7 - 1) {
            return new C4332OooOo00(oooOo0o, oooOo0o);
        }
        int i = R7N8DF4OVS + 1;
        return new C4332OooOo00(oooOo0o, new C4334OooOo0o(jArr[i], jArr2[i]));
    }

    public final boolean isSeekable() {
        return true;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.HISPj7KHQ7 + ", sizes=" + Arrays.toString(this.Wja3o2vx62) + ", offsets=" + Arrays.toString(this.eyd3OXAZgV) + ", timeUs=" + Arrays.toString(this.BsUTWEAMAI) + ", durationsUs=" + Arrays.toString(this.DxDJysLV5r) + ")";
    }
}
