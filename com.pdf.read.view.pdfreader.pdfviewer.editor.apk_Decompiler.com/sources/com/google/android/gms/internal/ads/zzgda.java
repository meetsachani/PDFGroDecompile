package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

final class zzgda extends zzgcn {
    /* access modifiers changed from: private */
    public zzgcz zza;

    public zzgda(zzfyl zzfyl, boolean z, Executor executor, Callable callable) {
        super(zzfyl, z, false);
        this.zza = new zzgcy(this, callable, executor);
        zzz();
    }

    public final void zzA(int i) {
        super.zzA(i);
        if (i == 1) {
            this.zza = null;
        }
    }

    public final void zzk() {
        zzgcz zzgcz = this.zza;
        if (zzgcz != null) {
            zzgcz.zzh();
        }
    }

    public final void zzx(int i, Object obj) {
    }

    public final void zzy() {
        zzgcz zzgcz = this.zza;
        if (zzgcz != null) {
            zzgcz.zzf();
        }
    }
}
