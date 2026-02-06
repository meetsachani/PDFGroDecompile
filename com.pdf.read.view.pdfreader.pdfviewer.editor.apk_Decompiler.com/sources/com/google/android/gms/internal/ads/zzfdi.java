package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbb;
import com.google.android.gms.ads.internal.client.zzbd;
import java.util.Iterator;
import java.util.List;

public final class zzfdi {
    private final zzfca zza;
    private final zzfcd zzb;
    private final zzfjy zzc;
    private final zzfjq zzd;
    private final zzfhu zze;
    private final zzcmq zzf;

    public zzfdi(zzfjy zzfjy, zzfjq zzfjq, zzfca zzfca, zzfcd zzfcd, zzcmq zzcmq, zzfhu zzfhu) {
        this.zza = zzfca;
        this.zzb = zzfcd;
        this.zzc = zzfjy;
        this.zzd = zzfjq;
        this.zzf = zzcmq;
        this.zze = zzfhu;
    }

    public final void zza(List list, @Nullable zzcyi zzcyi) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            zzb((String) it2.next(), 2, zzcyi);
        }
    }

    public final void zzb(String str, int i, @Nullable zzcyi zzcyi) {
        zzfca zzfca = this.zza;
        if (!zzfca.zzai) {
            this.zzc.zzd(str, zzfca.zzax, this.zze, zzcyi);
            return;
        }
        this.zzd.zza(str, this.zzb.zzb, i);
    }

    public final void zzc(List list, int i) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            zzgdn.zzr((!((Boolean) zzbd.zzc().zzb(zzbde.zzkx)).booleanValue() || !zzcmq.zzj(str)) ? zzgdn.zzh(str) : this.zzf.zze(str, zzbb.zze()), new zzfdh(this, i), zzcaf.zza);
        }
    }
}
