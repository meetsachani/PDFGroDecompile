package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Map;

final class zzalv {
    @Nullable
    public static zzalw zza(@Nullable zzalw zzalw, @Nullable String[] strArr, Map map) {
        int length;
        int i = 0;
        if (zzalw == null) {
            if (strArr == null) {
                return null;
            }
            int length2 = strArr.length;
            if (length2 == 1) {
                return (zzalw) map.get(strArr[0]);
            }
            if (length2 > 1) {
                zzalw zzalw2 = new zzalw();
                while (i < length2) {
                    zzalw2.zzl((zzalw) map.get(strArr[i]));
                    i++;
                }
                return zzalw2;
            }
        } else if (strArr != null && strArr.length == 1) {
            zzalw.zzl((zzalw) map.get(strArr[0]));
            return zzalw;
        } else if (strArr != null && (length = strArr.length) > 1) {
            while (i < length) {
                zzalw.zzl((zzalw) map.get(strArr[i]));
                i++;
            }
        }
        return zzalw;
    }
}
