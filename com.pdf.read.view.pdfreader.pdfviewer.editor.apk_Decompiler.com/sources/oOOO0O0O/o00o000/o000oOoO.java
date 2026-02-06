package oOOO0O0O.o00O000;

import androidx.media3.common.Wja3o2vx62;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Arrays;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class o000oOoO {
    private static final String FIELD_FORMATS = Integer.toString(0, 36);
    private static final String FIELD_ID = Integer.toString(1, 36);
    private static final String TAG = "TrackGroup";
    public final int HISPj7KHQ7;
    public final String Wja3o2vx62;
    public final int eyd3OXAZgV;
    private final Wja3o2vx62[] formats;
    private int hashCode;

    static {
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public o000oOoO(String str, Wja3o2vx62... wja3o2vx62Arr) {
        int i = 1;
        C8253OooO0Oo.OooO0oo(wja3o2vx62Arr.length > 0);
        this.Wja3o2vx62 = str;
        this.formats = wja3o2vx62Arr;
        this.HISPj7KHQ7 = wja3o2vx62Arr.length;
        int BsUTWEAMAI = C1886Oooo00O.BsUTWEAMAI(wja3o2vx62Arr[0].OooO0o0);
        this.eyd3OXAZgV = BsUTWEAMAI == -1 ? C1886Oooo00O.BsUTWEAMAI(wja3o2vx62Arr[0].OooO0Oo) : BsUTWEAMAI;
        String str2 = wja3o2vx62Arr[0].DxDJysLV5r;
        str2 = (str2 == null || str2.equals(C.LANGUAGE_UNDETERMINED)) ? "" : str2;
        int i2 = wja3o2vx62Arr[0].R7N8DF4OVS | 16384;
        while (true) {
            Wja3o2vx62[] wja3o2vx62Arr2 = this.formats;
            if (i < wja3o2vx62Arr2.length) {
                String str3 = wja3o2vx62Arr2[i].DxDJysLV5r;
                if (!str2.equals((str3 == null || str3.equals(C.LANGUAGE_UNDETERMINED)) ? "" : str3)) {
                    Wja3o2vx62[] wja3o2vx62Arr3 = this.formats;
                    eyd3OXAZgV(i, "languages", wja3o2vx62Arr3[0].DxDJysLV5r, wja3o2vx62Arr3[i].DxDJysLV5r);
                    return;
                }
                Wja3o2vx62[] wja3o2vx62Arr4 = this.formats;
                if (i2 != (wja3o2vx62Arr4[i].R7N8DF4OVS | 16384)) {
                    eyd3OXAZgV(i, "role flags", Integer.toBinaryString(wja3o2vx62Arr4[0].R7N8DF4OVS), Integer.toBinaryString(this.formats[i].R7N8DF4OVS));
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public static void eyd3OXAZgV(int i, String str, String str2, String str3) {
        StringBuilder OooO0oo = OooOOO0.OooO0oo("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        OooO0oo.append(str3);
        OooO0oo.append("' (track ");
        OooO0oo.append(i);
        OooO0oo.append(")");
        OooO.DxDJysLV5r(TAG, "", new IllegalStateException(OooO0oo.toString()));
    }

    public final Wja3o2vx62 HISPj7KHQ7(int i) {
        return this.formats[i];
    }

    public final int Wja3o2vx62(Wja3o2vx62 wja3o2vx62) {
        int i = 0;
        while (true) {
            Wja3o2vx62[] wja3o2vx62Arr = this.formats;
            if (i >= wja3o2vx62Arr.length) {
                return -1;
            }
            if (wja3o2vx62 == wja3o2vx62Arr[i]) {
                return i;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o000oOoO.class != obj.getClass()) {
            return false;
        }
        o000oOoO o000oooo = (o000oOoO) obj;
        return this.Wja3o2vx62.equals(o000oooo.Wja3o2vx62) && Arrays.equals(this.formats, o000oooo.formats);
    }

    public final int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = Arrays.hashCode(this.formats) + OooOOO0.HISPj7KHQ7(IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31, this.Wja3o2vx62);
        }
        return this.hashCode;
    }
}
