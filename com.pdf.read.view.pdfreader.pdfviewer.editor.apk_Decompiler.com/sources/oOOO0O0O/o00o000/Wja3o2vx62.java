package oOOO0O0O.o00O000;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Arrays;
import oOOO0O0O.o00O00O.C1919OooOo0o;

public final class Wja3o2vx62 {
    private static final String FIELD_AD_GROUPS = Integer.toString(1, 36);
    private static final String FIELD_AD_RESUME_POSITION_US = Integer.toString(2, 36);
    private static final String FIELD_CONTENT_DURATION_US = Integer.toString(3, 36);
    private static final String FIELD_REMOVED_AD_GROUP_COUNT = Integer.toString(4, 36);
    public static final Wja3o2vx62 R7N8DF4OVS = new Wja3o2vx62(new HISPj7KHQ7[0]);
    private static final HISPj7KHQ7 REMOVED_AD_GROUP;
    public final int BsUTWEAMAI;
    public final long DxDJysLV5r = C.TIME_UNSET;
    public final Object HISPj7KHQ7 = null;
    public final int Wja3o2vx62;
    private final HISPj7KHQ7[] adGroups;
    public final long eyd3OXAZgV = 0;

    static {
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(-1, -1, new int[0], new C1881OooOoo[0], new long[0]);
        int[] iArr = hISPj7KHQ7.R7N8DF4OVS;
        int length = iArr.length;
        int max = Math.max(0, length);
        int[] copyOf = Arrays.copyOf(iArr, max);
        Arrays.fill(copyOf, length, max, 0);
        long[] jArr = hISPj7KHQ7.cWbN6pumKk;
        int length2 = jArr.length;
        int max2 = Math.max(0, length2);
        long[] copyOf2 = Arrays.copyOf(jArr, max2);
        Arrays.fill(copyOf2, length2, max2, C.TIME_UNSET);
        REMOVED_AD_GROUP = new HISPj7KHQ7(0, hISPj7KHQ7.eyd3OXAZgV, copyOf, (C1881OooOoo[]) Arrays.copyOf(hISPj7KHQ7.BsUTWEAMAI, 0), copyOf2);
    }

    public Wja3o2vx62(HISPj7KHQ7[] hISPj7KHQ7Arr) {
        this.Wja3o2vx62 = hISPj7KHQ7Arr.length;
        this.adGroups = hISPj7KHQ7Arr;
        this.BsUTWEAMAI = 0;
    }

    public final HISPj7KHQ7 HISPj7KHQ7(int i) {
        int i2 = this.BsUTWEAMAI;
        return i < i2 ? REMOVED_AD_GROUP : this.adGroups[i - i2];
    }

    public final boolean Wja3o2vx62(int i) {
        if (i == this.Wja3o2vx62 - 1) {
            HISPj7KHQ7 HISPj7KHQ72 = HISPj7KHQ7(i);
            return HISPj7KHQ72.OyIbF7L6XB && HISPj7KHQ72.HISPj7KHQ7 == Long.MIN_VALUE && HISPj7KHQ72.Wja3o2vx62 == -1;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Wja3o2vx62.class != obj.getClass()) {
            return false;
        }
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
        return C1919OooOo0o.HISPj7KHQ7(this.HISPj7KHQ7, wja3o2vx62.HISPj7KHQ7) && this.Wja3o2vx62 == wja3o2vx62.Wja3o2vx62 && this.eyd3OXAZgV == wja3o2vx62.eyd3OXAZgV && this.DxDJysLV5r == wja3o2vx62.DxDJysLV5r && this.BsUTWEAMAI == wja3o2vx62.BsUTWEAMAI && Arrays.equals(this.adGroups, wja3o2vx62.adGroups);
    }

    public final int hashCode() {
        int i = this.Wja3o2vx62 * 31;
        Object obj = this.HISPj7KHQ7;
        return Arrays.hashCode(this.adGroups) + ((((((((i + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.eyd3OXAZgV)) * 31) + ((int) this.DxDJysLV5r)) * 31) + this.BsUTWEAMAI) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", adResumePositionUs=");
        sb.append(this.eyd3OXAZgV);
        sb.append(", adGroups=[");
        for (int i = 0; i < this.adGroups.length; i++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.adGroups[i].HISPj7KHQ7);
            sb.append(", ads=[");
            for (int i2 = 0; i2 < this.adGroups[i].R7N8DF4OVS.length; i2++) {
                sb.append("ad(state=");
                int i3 = this.adGroups[i].R7N8DF4OVS[i2];
                if (i3 == 0) {
                    sb.append('_');
                } else if (i3 == 1) {
                    sb.append('R');
                } else if (i3 == 2) {
                    sb.append('S');
                } else if (i3 == 3) {
                    sb.append('P');
                } else if (i3 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(this.adGroups[i].cWbN6pumKk[i2]);
                sb.append(')');
                if (i2 < this.adGroups[i].R7N8DF4OVS.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i < this.adGroups.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }
}
