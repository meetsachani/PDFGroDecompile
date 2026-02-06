package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;

public final class zzcvf {
    /* access modifiers changed from: private */
    public Context zza;
    /* access modifiers changed from: private */
    public zzfcw zzb;
    /* access modifiers changed from: private */
    public Bundle zzc;
    /* access modifiers changed from: private */
    @Nullable
    public zzfco zzd;
    /* access modifiers changed from: private */
    @Nullable
    public zzcuy zze;
    /* access modifiers changed from: private */
    @Nullable
    public zzedr zzf;
    /* access modifiers changed from: private */
    public int zzg = 0;

    public final zzcvf zze(@Nullable zzedr zzedr) {
        this.zzf = zzedr;
        return this;
    }

    public final zzcvf zzf(Context context) {
        this.zza = context;
        return this;
    }

    public final zzcvf zzg(Bundle bundle) {
        this.zzc = bundle;
        return this;
    }

    public final zzcvf zzh(@Nullable zzcuy zzcuy) {
        this.zze = zzcuy;
        return this;
    }

    public final zzcvf zzi(int i) {
        this.zzg = i;
        return this;
    }

    public final zzcvf zzj(zzfco zzfco) {
        this.zzd = zzfco;
        return this;
    }

    public final zzcvf zzk(zzfcw zzfcw) {
        this.zzb = zzfcw;
        return this;
    }

    public final zzcvh zzl() {
        return new zzcvh(this, (zzcvg) null);
    }
}
