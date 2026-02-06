package com.google.android.gms.internal.ads;

import android.util.Base64;
import oOOO0O0O.o00OoO0.C2455DxDJysLV5r;
import oOOO0O0O.o00OoO0.C2460eyd3OXAZgV;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final /* synthetic */ class zzeuu implements zzgcu {
    public final C5537OooOoOO zza(Object obj) {
        C2460eyd3OXAZgV eyd3oxazgv = (C2460eyd3OXAZgV) obj;
        if (eyd3oxazgv == null) {
            return zzgdn.zzh(new zzeuy("", 1, (zzeux) null));
        }
        zzhcy zzc = zzhcz.zzc();
        for (C2455DxDJysLV5r dxDJysLV5r : eyd3oxazgv.HISPj7KHQ7()) {
            zzhcw zzc2 = zzhcx.zzc();
            zzc2.zzc(dxDJysLV5r.eyd3OXAZgV());
            zzc2.zza(dxDJysLV5r.HISPj7KHQ7());
            zzc2.zzb(dxDJysLV5r.Wja3o2vx62());
            zzc.zza((zzhcx) zzc2.zzbr());
        }
        return zzgdn.zzh(new zzeuy(Base64.encodeToString(((zzhcz) zzc.zzbr()).zzaV(), 1), 1, (zzeux) null));
    }
}
