package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzez {
    public final String zza;

    private zzez(int i, int i2, String str) {
        this.zza = str;
    }

    @Nullable
    public static zzez zza(zzen zzen) {
        String str;
        zzen.zzM(2);
        int zzm = zzen.zzm();
        int i = zzm >> 1;
        int i2 = zzm & 1;
        int zzm2 = zzen.zzm() >> 3;
        if (i == 4 || i == 5 || i == 7 || i == 8) {
            str = "dvhe";
        } else if (i == 9) {
            str = "dvav";
        } else if (i != 10) {
            return null;
        } else {
            str = "dav1";
        }
        int i3 = zzm2 | (i2 << 5);
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
        String str2 = ".";
        OooOO0O.append(i < 10 ? ".0" : str2);
        OooOO0O.append(i);
        if (i3 < 10) {
            str2 = ".0";
        }
        OooOO0O.append(str2);
        OooOO0O.append(i3);
        return new zzez(i, i3, OooOO0O.toString());
    }
}
