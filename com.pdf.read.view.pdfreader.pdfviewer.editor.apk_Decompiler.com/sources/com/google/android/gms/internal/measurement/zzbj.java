package com.google.android.gms.internal.measurement;

import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;

public final class zzbj extends zzaw {
    public final zzap zza(String str, zzg zzg, List list) {
        if (str == null || str.isEmpty() || !zzg.zzh(str)) {
            throw new IllegalArgumentException(C0810OooO0o.OooO0o("Command not found: ", str));
        }
        zzap zzd = zzg.zzd(str);
        if (zzd instanceof zzai) {
            return ((zzai) zzd).zza(zzg, list);
        }
        throw new IllegalArgumentException(OooOOO0.OooO00o("Function ", str, " is not defined"));
    }
}
