package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzbd;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzetm implements zzeuc {
    private final zzbyo zza;
    private final zzgdy zzb;
    private final Context zzc;

    public zzetm(zzbyo zzbyo, zzgdy zzgdy, Context context) {
        this.zza = zzbyo;
        this.zzb = zzgdy;
        this.zzc = context;
    }

    public static /* synthetic */ zzetn zzc(zzetm zzetm) {
        zzbyo zzbyo = zzetm.zza;
        Context context = zzetm.zzc;
        if (!zzbyo.zzp(context)) {
            return new zzetn((String) null, (String) null, (String) null, (String) null, (Long) null);
        }
        String zze = zzbyo.zze(context);
        String str = zze == null ? "" : zze;
        String zzc2 = zzbyo.zzc(context);
        String str2 = zzc2 == null ? "" : zzc2;
        String zzb2 = zzbyo.zzb(context);
        String str3 = zzb2 == null ? "" : zzb2;
        boolean zzp = zzbyo.zzp(context);
        Long l = null;
        String str4 = true != zzp ? null : "fa";
        if ("TIME_OUT".equals(str2)) {
            l = (Long) zzbd.zzc().zzb(zzbde.zzaz);
        }
        return new zzetn(str, str2, str3, str4 == null ? "" : str4, l);
    }

    public final int zza() {
        return 34;
    }

    public final C5537OooOoOO zzb() {
        return this.zzb.zzb(new zzetl(this));
    }
}
