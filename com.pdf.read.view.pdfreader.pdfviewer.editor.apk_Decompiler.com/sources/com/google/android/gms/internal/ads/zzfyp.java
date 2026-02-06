package com.google.android.gms.internal.ads;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Objects;

final class zzfyp extends zzfyq {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzfyq zzc;

    public zzfyp(zzfyq zzfyq, int i, int i2) {
        Objects.requireNonNull(zzfyq);
        this.zzc = zzfyq;
        this.zza = i;
        this.zzb = i2;
    }

    public final Object get(int i) {
        zzfvp.zza(i, this.zzb, FirebaseAnalytics.Param.INDEX);
        return this.zzc.get(i + this.zza);
    }

    public final int size() {
        return this.zzb;
    }

    public final int zzb() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    public final boolean zzf() {
        return true;
    }

    public final Object[] zzg() {
        return this.zzc.zzg();
    }

    /* renamed from: zzh */
    public final zzfyq subList(int i, int i2) {
        zzfvp.zzk(i, i2, this.zzb);
        int i3 = this.zza;
        return this.zzc.subList(i + i3, i2 + i3);
    }
}
