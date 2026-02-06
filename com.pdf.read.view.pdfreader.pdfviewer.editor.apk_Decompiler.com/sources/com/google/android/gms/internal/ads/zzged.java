package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgcb;
import com.ironsource.d9;
import oOOO0O0O.o000ooo0.OooOOO0;

final class zzged extends zzgcb.zzf implements Runnable {
    private final Runnable zza;

    public zzged(Runnable runnable) {
        runnable.getClass();
        this.zza = runnable;
    }

    public final void run() {
        try {
            this.zza.run();
        } catch (Throwable th) {
            zzd(th);
            throw th;
        }
    }

    public final String zza() {
        return OooOOO0.OooO00o("task=[", this.zza.toString(), d9.i.e);
    }
}
