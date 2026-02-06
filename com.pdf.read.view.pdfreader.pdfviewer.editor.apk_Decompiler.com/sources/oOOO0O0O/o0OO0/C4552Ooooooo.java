package oOOO0O0O.o0Oo0;

import android.os.Bundle;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4143OooO0O0;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOoOo.C4430OooOo0;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.OooOo00;

/* renamed from: oOOO0O0O.o0Oo0.Ooooooo  reason: case insensitive filesystem */
public final class C4552Ooooooo implements C4143OooO0O0 {
    private static final int FIELD_FORMATS = 0;
    private static final int FIELD_ID = 1;
    private static final String TAG = "TrackGroup";
    public static final C4430OooOo0 o0000OOo = new C4430OooOo0(9);
    private final Oooo000[] formats;
    private int hashCode;
    public final String o0000OO;
    public final int o0000OO0;
    public final int o0000OOO;

    public C4552Ooooooo(String str, Oooo000... oooo000Arr) {
        int i = 1;
        C3607eyd3OXAZgV.OooO00o(oooo000Arr.length > 0);
        this.o0000OO = str;
        this.formats = oooo000Arr;
        this.o0000OO0 = oooo000Arr.length;
        int R7N8DF4OVS = OooOo00.R7N8DF4OVS(oooo000Arr[0].o0000oO0);
        this.o0000OOO = R7N8DF4OVS == -1 ? OooOo00.R7N8DF4OVS(oooo000Arr[0].o0000o) : R7N8DF4OVS;
        String str2 = oooo000Arr[0].o0000OOO;
        str2 = (str2 == null || str2.equals(C.LANGUAGE_UNDETERMINED)) ? "" : str2;
        int i2 = oooo000Arr[0].o0000Oo0 | 16384;
        while (true) {
            Oooo000[] oooo000Arr2 = this.formats;
            if (i < oooo000Arr2.length) {
                String str3 = oooo000Arr2[i].o0000OOO;
                if (!str2.equals((str3 == null || str3.equals(C.LANGUAGE_UNDETERMINED)) ? "" : str3)) {
                    Oooo000[] oooo000Arr3 = this.formats;
                    DxDJysLV5r(i, "languages", oooo000Arr3[0].o0000OOO, oooo000Arr3[i].o0000OOO);
                    return;
                }
                Oooo000[] oooo000Arr4 = this.formats;
                if (i2 != (oooo000Arr4[i].o0000Oo0 | 16384)) {
                    DxDJysLV5r(i, "role flags", Integer.toBinaryString(oooo000Arr4[0].o0000Oo0), Integer.toBinaryString(this.formats[i].o0000Oo0));
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public static void DxDJysLV5r(int i, String str, String str2, String str3) {
        StringBuilder OooO0oo = OooOOO0.OooO0oo("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        OooO0oo.append(str3);
        OooO0oo.append("' (track ");
        OooO0oo.append(i);
        OooO0oo.append(")");
        C4632OooOOOo.DxDJysLV5r(TAG, "", new IllegalStateException(OooO0oo.toString()));
    }

    public final C4552Ooooooo HISPj7KHQ7(String str) {
        return new C4552Ooooooo(str, this.formats);
    }

    public final Oooo000 Wja3o2vx62(int i) {
        return this.formats[i];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4552Ooooooo.class != obj.getClass()) {
            return false;
        }
        C4552Ooooooo ooooooo = (C4552Ooooooo) obj;
        return this.o0000OO.equals(ooooooo.o0000OO) && Arrays.equals(this.formats, ooooooo.formats);
    }

    public final int eyd3OXAZgV(Oooo000 oooo000) {
        int i = 0;
        while (true) {
            Oooo000[] oooo000Arr = this.formats;
            if (i >= oooo000Arr.length) {
                return -1;
            }
            if (oooo000 == oooo000Arr[i]) {
                return i;
            }
            i++;
        }
    }

    public final int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = OooOOO0.HISPj7KHQ7(IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31, this.o0000OO) + Arrays.hashCode(this.formats);
        }
        return this.hashCode;
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList(this.formats.length);
        for (Oooo000 BsUTWEAMAI : this.formats) {
            arrayList.add(BsUTWEAMAI.BsUTWEAMAI(true));
        }
        bundle.putParcelableArrayList(Integer.toString(0, 36), arrayList);
        bundle.putString(Integer.toString(1, 36), this.o0000OO);
        return bundle;
    }
}
