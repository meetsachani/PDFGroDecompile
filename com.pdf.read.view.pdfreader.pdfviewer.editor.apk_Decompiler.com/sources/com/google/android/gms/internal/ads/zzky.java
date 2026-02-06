package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;

public final class zzky {
    /* access modifiers changed from: private */
    public long zza;
    /* access modifiers changed from: private */
    public float zzb;
    /* access modifiers changed from: private */
    public long zzc;

    public zzky() {
        this.zza = C.TIME_UNSET;
        this.zzb = -3.4028235E38f;
        this.zzc = C.TIME_UNSET;
    }

    public final zzky zzd(long j) {
        boolean z = true;
        if (j < 0) {
            if (j == C.TIME_UNSET) {
                j = -9223372036854775807L;
            } else {
                z = false;
            }
        }
        zzdd.zzd(z);
        this.zzc = j;
        return this;
    }

    public final zzky zze(long j) {
        this.zza = j;
        return this;
    }

    public final zzky zzf(float f) {
        boolean z = true;
        if (f <= 0.0f && f != -3.4028235E38f) {
            z = false;
        }
        zzdd.zzd(z);
        this.zzb = f;
        return this;
    }

    public final zzla zzg() {
        return new zzla(this, (zzkz) null);
    }

    public /* synthetic */ zzky(zzla zzla, zzkz zzkz) {
        this.zza = zzla.zza;
        this.zzb = zzla.zzb;
        this.zzc = zzla.zzc;
    }
}
