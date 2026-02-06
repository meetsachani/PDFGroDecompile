package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final /* synthetic */ class zzaj {
    public static zzap zza(zzal zzal, zzap zzap, zzg zzg, List list) {
        if (zzal.zzt(zzap.zzi())) {
            zzap zzf = zzal.zzf(zzap.zzi());
            if (zzf instanceof zzai) {
                return ((zzai) zzf).zza(zzg, list);
            }
            throw new IllegalArgumentException(C2371HISPj7KHQ7.OyIbF7L6XB(zzap.zzi(), " is not a function"));
        } else if ("hasOwnProperty".equals(zzap.zzi())) {
            zzh.zzh("hasOwnProperty", 1, list);
            return zzal.zzt(zzg.zzb((zzap) list.get(0)).zzi()) ? zzap.zzk : zzap.zzl;
        } else {
            throw new IllegalArgumentException(C0810OooO0o.OooO0o("Object has no function ", zzap.zzi()));
        }
    }

    public static Iterator zzb(Map map) {
        return new zzak(map.keySet().iterator());
    }
}
