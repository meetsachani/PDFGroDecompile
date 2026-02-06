package oOOO0O0O.o00O000;

import android.net.Uri;
import java.util.Arrays;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class HISPj7KHQ7 {
    private static final String FIELD_CONTENT_RESUME_OFFSET_US = Integer.toString(5, 36);
    private static final String FIELD_COUNT = Integer.toString(1, 36);
    private static final String FIELD_DURATIONS_US = Integer.toString(4, 36);
    private static final String FIELD_IS_SERVER_SIDE_INSERTED = Integer.toString(6, 36);
    private static final String FIELD_ORIGINAL_COUNT = Integer.toString(7, 36);
    private static final String FIELD_STATES = Integer.toString(3, 36);
    private static final String FIELD_TIME_US = Integer.toString(0, 36);
    private static final String FIELD_URIS = Integer.toString(2, 36);
    public final C1881OooOoo[] BsUTWEAMAI;
    public final Uri[] DxDJysLV5r;
    public final long HISPj7KHQ7;
    public final boolean OyIbF7L6XB;
    public final int[] R7N8DF4OVS;
    public final long SJowARcXwM;
    public final int Wja3o2vx62;
    public final long[] cWbN6pumKk;
    public final int eyd3OXAZgV;

    static {
        int i = C1919OooOo0o.HISPj7KHQ7;
        C1919OooOo0o.OooOOo(8);
    }

    public HISPj7KHQ7(int i, int i2, int[] iArr, C1881OooOoo[] oooOooArr, long[] jArr) {
        Uri uri;
        int i3 = 0;
        C8253OooO0Oo.OooO0oo(iArr.length == oooOooArr.length);
        this.HISPj7KHQ7 = 0;
        this.Wja3o2vx62 = i;
        this.eyd3OXAZgV = i2;
        this.R7N8DF4OVS = iArr;
        this.BsUTWEAMAI = oooOooArr;
        this.cWbN6pumKk = jArr;
        this.SJowARcXwM = 0;
        this.OyIbF7L6XB = false;
        this.DxDJysLV5r = new Uri[oooOooArr.length];
        while (true) {
            Uri[] uriArr = this.DxDJysLV5r;
            if (i3 < uriArr.length) {
                C1881OooOoo oooOoo = oooOooArr[i3];
                if (oooOoo == null) {
                    uri = null;
                } else {
                    C1877OooOo0o oooOo0o = oooOoo.Wja3o2vx62;
                    oooOo0o.getClass();
                    uri = oooOo0o.HISPj7KHQ7;
                }
                uriArr[i3] = uri;
                i3++;
            } else {
                return;
            }
        }
    }

    public final int HISPj7KHQ7(int i) {
        int i2;
        int i3 = i + 1;
        while (true) {
            int[] iArr = this.R7N8DF4OVS;
            if (i3 >= iArr.length || this.OyIbF7L6XB || (i2 = iArr[i3]) == 0 || i2 == 1) {
                return i3;
            }
            i3++;
        }
        return i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || HISPj7KHQ7.class != obj.getClass()) {
            return false;
        }
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
        return this.HISPj7KHQ7 == hISPj7KHQ7.HISPj7KHQ7 && this.Wja3o2vx62 == hISPj7KHQ7.Wja3o2vx62 && this.eyd3OXAZgV == hISPj7KHQ7.eyd3OXAZgV && Arrays.equals(this.BsUTWEAMAI, hISPj7KHQ7.BsUTWEAMAI) && Arrays.equals(this.R7N8DF4OVS, hISPj7KHQ7.R7N8DF4OVS) && Arrays.equals(this.cWbN6pumKk, hISPj7KHQ7.cWbN6pumKk) && this.SJowARcXwM == hISPj7KHQ7.SJowARcXwM && this.OyIbF7L6XB == hISPj7KHQ7.OyIbF7L6XB;
    }

    public final int hashCode() {
        long j = this.HISPj7KHQ7;
        int hashCode = Arrays.hashCode(this.BsUTWEAMAI);
        int hashCode2 = Arrays.hashCode(this.R7N8DF4OVS);
        int hashCode3 = Arrays.hashCode(this.cWbN6pumKk);
        long j2 = this.SJowARcXwM;
        return ((((hashCode3 + ((hashCode2 + ((hashCode + (((((this.Wja3o2vx62 * 31) + this.eyd3OXAZgV) * 31) + ((int) (j ^ (j >>> 32)))) * 31)) * 31)) * 31)) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.OyIbF7L6XB ? 1 : 0);
    }
}
