package com.google.android.gms.measurement.internal;

abstract class zzpg extends zzoz {
    private boolean zza;

    public zzpg(zzpv zzpv) {
        super(zzpv);
        this.zzg.zzad();
    }

    public final void zzav() {
        if (!zzax()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void zzaw() {
        if (!this.zza) {
            zzb();
            this.zzg.zzV();
            this.zza = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    public final boolean zzax() {
        return this.zza;
    }

    public abstract boolean zzb();
}
