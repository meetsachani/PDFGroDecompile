package com.google.android.gms.internal.ads;

import java.util.Set;

public final class zzcwq extends zzdbt {
    private boolean zzb = false;

    public zzcwq(Set set) {
        super(set);
    }

    public final synchronized void zza() {
        if (!this.zzb) {
            zzq(new zzcwp());
            this.zzb = true;
        }
    }
}
