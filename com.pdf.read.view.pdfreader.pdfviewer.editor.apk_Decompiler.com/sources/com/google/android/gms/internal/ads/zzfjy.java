package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.zzu;
import com.google.android.gms.ads.internal.util.client.zzv;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzfjy {
    private final Context zza;
    private final Executor zzb;
    private final zzgdz zzc;
    /* access modifiers changed from: private */
    public final zzu zzd;
    private final zzfjq zze;
    /* access modifiers changed from: private */
    public final zzfhx zzf;

    public zzfjy(Context context, Executor executor, zzgdz zzgdz, zzu zzu, zzfjq zzfjq, zzfhx zzfhx) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzgdz;
        this.zzd = zzu;
        this.zze = zzfjq;
        this.zzf = zzfhx;
    }

    public final void zzd(String str, @Nullable zzv zzv, @Nullable zzfhu zzfhu, @Nullable zzcyi zzcyi) {
        C5537OooOoOO oooOoOO;
        zzfhj zzfhj = null;
        if (zzfhx.zza() && ((Boolean) zzbex.zzd.zze()).booleanValue()) {
            zzfhj = zzfhi.zza(this.zza, 14);
            zzfhj.zzi();
        }
        if (zzv != null) {
            oooOoOO = new zzfjp(zzv.zzb(), this.zzd, this.zzc, this.zze).zzd(str);
        } else {
            oooOoOO = this.zzc.zzb(new zzfjw(this, str));
        }
        zzgdn.zzr(oooOoOO, new zzfjx(this, zzfhj, zzfhu, zzcyi), this.zzb);
    }

    public final void zze(List list, @Nullable zzv zzv) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            zzd((String) it2.next(), zzv, (zzfhu) null, (zzcyi) null);
        }
    }
}
