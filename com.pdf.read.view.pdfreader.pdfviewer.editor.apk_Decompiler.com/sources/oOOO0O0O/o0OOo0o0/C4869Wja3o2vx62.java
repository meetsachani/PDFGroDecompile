package oOOO0O0O.o0ooO0O0;

import android.net.Uri;
import android.os.Bundle;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import oOOO0O0O.o0OOo0O.C4143OooO0O0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0o00OOO.C4776OooO00o;

/* renamed from: oOOO0O0O.o0ooO0O0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4869Wja3o2vx62 implements C4143OooO0O0 {
    private static final int FIELD_AD_GROUPS = 1;
    private static final int FIELD_AD_RESUME_POSITION_US = 2;
    private static final int FIELD_CONTENT_DURATION_US = 3;
    private static final int FIELD_REMOVED_AD_GROUP_COUNT = 4;
    private static final C4868HISPj7KHQ7 REMOVED_AD_GROUP;
    public static final C4869Wja3o2vx62 o0000Oo = new C4869Wja3o2vx62((Object) null, new C4868HISPj7KHQ7[0], 0, C.TIME_UNSET, 0);
    public static final C4776OooO00o o0000OoO = new C4776OooO00o(27);
    private final C4868HISPj7KHQ7[] adGroups;
    public final int o0000OO;
    public final Object o0000OO0;
    public final long o0000OOO;
    public final long o0000OOo;
    public final int o0000Oo0;

    static {
        int max = Math.max(0, 0);
        int[] copyOf = Arrays.copyOf(new int[0], max);
        Arrays.fill(copyOf, 0, max, 0);
        int max2 = Math.max(0, 0);
        long[] copyOf2 = Arrays.copyOf(new long[0], max2);
        Arrays.fill(copyOf2, 0, max2, C.TIME_UNSET);
        REMOVED_AD_GROUP = new C4868HISPj7KHQ7(0, 0, -1, copyOf, (Uri[]) Arrays.copyOf(new Uri[0], 0), copyOf2, 0, false);
    }

    public C4869Wja3o2vx62(Object obj, C4868HISPj7KHQ7[] hISPj7KHQ7Arr, long j, long j2, int i) {
        this.o0000OO0 = obj;
        this.o0000OOO = j;
        this.o0000OOo = j2;
        this.o0000OO = hISPj7KHQ7Arr.length + i;
        this.adGroups = hISPj7KHQ7Arr;
        this.o0000Oo0 = i;
    }

    public final C4868HISPj7KHQ7 HISPj7KHQ7(int i) {
        int i2 = this.o0000Oo0;
        return i < i2 ? REMOVED_AD_GROUP : this.adGroups[i - i2];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4869Wja3o2vx62.class != obj.getClass()) {
            return false;
        }
        C4869Wja3o2vx62 wja3o2vx62 = (C4869Wja3o2vx62) obj;
        return C4650Oooo0o0.HISPj7KHQ7(this.o0000OO0, wja3o2vx62.o0000OO0) && this.o0000OO == wja3o2vx62.o0000OO && this.o0000OOO == wja3o2vx62.o0000OOO && this.o0000OOo == wja3o2vx62.o0000OOo && this.o0000Oo0 == wja3o2vx62.o0000Oo0 && Arrays.equals(this.adGroups, wja3o2vx62.adGroups);
    }

    public final int hashCode() {
        int i = this.o0000OO * 31;
        Object obj = this.o0000OO0;
        return ((((((((i + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.o0000OOO)) * 31) + ((int) this.o0000OOo)) * 31) + this.o0000Oo0) * 31) + Arrays.hashCode(this.adGroups);
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        for (C4868HISPj7KHQ7 bundle2 : this.adGroups) {
            arrayList.add(bundle2.toBundle());
        }
        bundle.putParcelableArrayList(Integer.toString(1, 36), arrayList);
        bundle.putLong(Integer.toString(2, 36), this.o0000OOO);
        bundle.putLong(Integer.toString(3, 36), this.o0000OOo);
        bundle.putInt(Integer.toString(4, 36), this.o0000Oo0);
        return bundle;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=");
        sb.append(this.o0000OO0);
        sb.append(", adResumePositionUs=");
        sb.append(this.o0000OOO);
        sb.append(", adGroups=[");
        for (int i = 0; i < this.adGroups.length; i++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.adGroups[i].o0000OO0);
            sb.append(", ads=[");
            for (int i2 = 0; i2 < this.adGroups[i].o0000Oo0.length; i2++) {
                sb.append("ad(state=");
                int i3 = this.adGroups[i].o0000Oo0[i2];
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
                sb.append(this.adGroups[i].o0000Oo[i2]);
                sb.append(')');
                if (i2 < this.adGroups[i].o0000Oo0.length - 1) {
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
