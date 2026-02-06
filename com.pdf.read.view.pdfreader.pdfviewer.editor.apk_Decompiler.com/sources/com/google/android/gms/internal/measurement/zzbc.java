package com.google.android.gms.internal.measurement;

import java.util.List;
import oOOO0O0O.o00oO0o.C3038OoooO;

public final class zzbc extends zzaw {
    public zzbc() {
        this.zza.add(zzbl.AND);
        this.zza.add(zzbl.NOT);
        this.zza.add(zzbl.OR);
    }

    public final zzap zza(String str, zzg zzg, List list) {
        zzbl zzbl = zzbl.ADD;
        int ordinal = zzh.zze(str).ordinal();
        if (ordinal == 1) {
            zzap zzb = zzg.zzb((zzap) C3038OoooO.OooO0O0(zzbl.AND, 2, list, 0));
            return !zzb.zzg().booleanValue() ? zzb : zzg.zzb((zzap) list.get(1));
        } else if (ordinal == 47) {
            return new zzaf(Boolean.valueOf(!zzg.zzb((zzap) C3038OoooO.OooO0O0(zzbl.NOT, 1, list, 0)).zzg().booleanValue()));
        } else {
            if (ordinal != 50) {
                return zzb(str);
            }
            zzap zzb2 = zzg.zzb((zzap) C3038OoooO.OooO0O0(zzbl.OR, 2, list, 0));
            return zzb2.zzg().booleanValue() ? zzb2 : zzg.zzb((zzap) list.get(1));
        }
    }
}
