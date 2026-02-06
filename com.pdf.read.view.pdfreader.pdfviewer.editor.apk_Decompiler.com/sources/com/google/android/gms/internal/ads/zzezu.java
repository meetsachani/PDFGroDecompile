package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.zzv;

public final class zzezu implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzezu(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        this.zza = zzhha;
        this.zzb = zzhha2;
        this.zzc = zzhha3;
    }

    public static zzezu zzc(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        return new zzezu(zzhha, zzhha2, zzhha3);
    }

    /* renamed from: zza */
    public final zzezr zzb() {
        Context context = (Context) this.zza.zzb();
        zzfef zzfef = (zzfef) this.zzb.zzb();
        zzfex zzfex = (zzfex) this.zzc.zzb();
        zzbzm zzg = ((Boolean) zzbd.zzc().zzb(zzbde.zzgA)).booleanValue() ? zzv.zzp().zzi().zzg() : zzv.zzp().zzi().zzh();
        boolean z = false;
        if (zzg != null && zzg.zzh()) {
            z = true;
        }
        if (((Integer) zzbd.zzc().zzb(zzbde.zzgC)).intValue() > 0) {
            if (!((Boolean) zzbd.zzc().zzb(zzbde.zzgz)).booleanValue() || z) {
                zzfew zza2 = zzfex.zza(zzfen.Rewarded, context, zzfef, new zzeyv(new zzeys()));
                zzezh zzezh = new zzezh(new zzezg());
                zzfej zzfej = zza2.zza;
                zzgdy zzgdy = zzcaf.zza;
                return new zzeyx(zzezh, new zzezd(zzfej, zzgdy), zza2.zzb, zzfej.zza().zzf, zzgdy);
            }
        }
        return new zzezg();
    }
}
