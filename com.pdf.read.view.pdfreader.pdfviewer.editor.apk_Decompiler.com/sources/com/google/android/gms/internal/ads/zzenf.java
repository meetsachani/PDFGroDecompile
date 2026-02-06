package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import com.google.android.gms.ads.internal.client.zzbd;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzenf implements zzeuc {
    private final Context zza;
    private final zzgdy zzb;

    public zzenf(zzgdy zzgdy, Context context) {
        this.zzb = zzgdy;
        this.zza = context;
    }

    public final int zza() {
        return 61;
    }

    public final C5537OooOoOO zzb() {
        if (!((Boolean) zzbd.zzc().zzb(zzbde.zznm)).booleanValue()) {
            return zzgdn.zzh(new zzeng((String) null, false));
        }
        ContentResolver contentResolver = this.zza.getContentResolver();
        return contentResolver == null ? zzgdn.zzh(new zzeng((String) null, false)) : this.zzb.zzb(new zzene(contentResolver));
    }
}
