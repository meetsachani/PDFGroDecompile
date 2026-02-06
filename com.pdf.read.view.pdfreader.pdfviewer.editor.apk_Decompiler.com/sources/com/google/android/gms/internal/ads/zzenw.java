package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.zzg;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzv;
import com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadService;
import java.util.Map;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzenw implements zzeuc {
    final Context zza;
    private final String zzb;
    private final String zzc;
    private final long zzd;
    private final zzcsq zze;
    private final zzfed zzf;
    private final zzfcw zzg;
    private final zzg zzh = zzv.zzp().zzi();
    private final zzdsd zzi;
    private final zzcte zzj;

    public zzenw(Context context, String str, String str2, zzcsq zzcsq, zzfed zzfed, zzfcw zzfcw, zzdsd zzdsd, zzcte zzcte, long j) {
        this.zza = context;
        this.zzb = str;
        this.zzc = str2;
        this.zze = zzcsq;
        this.zzf = zzfed;
        this.zzg = zzfcw;
        this.zzi = zzdsd;
        this.zzj = zzcte;
        this.zzd = j;
    }

    public final int zza() {
        return 12;
    }

    public final C5537OooOoOO zzb() {
        Bundle bundle = new Bundle();
        zzdsd zzdsd = this.zzi;
        Map zzb2 = zzdsd.zzb();
        String str = this.zzb;
        zzb2.put("seq_num", str);
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzcq)).booleanValue()) {
            zzdsd.zzd("tsacc", String.valueOf(zzv.zzD().currentTimeMillis() - this.zzd));
            zzv.zzr();
            zzdsd.zzd(DownloadService.KEY_FOREGROUND, true != zzs.zzH(this.zza) ? "1" : "0");
        }
        zzcsq zzcsq = this.zze;
        zzfcw zzfcw = this.zzg;
        zzcsq.zzk(zzfcw.zzd);
        bundle.putAll(this.zzf.zzb());
        return zzgdn.zzh(new zzenx(this.zza, bundle, str, this.zzc, this.zzh, zzfcw.zzf, this.zzj));
    }
}
