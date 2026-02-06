package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.zzac;

public final class zzcpu implements zzcws {
    @Nullable
    private final zzcfg zza;
    private final zzdsj zzb;
    private final zzfca zzc;

    public zzcpu(@Nullable zzcfg zzcfg, zzdsj zzdsj, zzfca zzfca) {
        this.zza = zzcfg;
        this.zzb = zzdsj;
        this.zzc = zzfca;
    }

    public final void zzt() {
        zzcfg zzcfg;
        if (((Boolean) zzbd.zzc().zzb(zzbde.zznn)).booleanValue() && (zzcfg = this.zza) != null) {
            String str = true != zzac.zza(zzcfg.zzF()) ? "0" : "1";
            zzdsi zza2 = this.zzb.zza();
            zza2.zzb("action", "hcp");
            zza2.zzb("hcp", str);
            zza2.zzc(this.zzc);
            zza2.zzj();
        }
    }
}
