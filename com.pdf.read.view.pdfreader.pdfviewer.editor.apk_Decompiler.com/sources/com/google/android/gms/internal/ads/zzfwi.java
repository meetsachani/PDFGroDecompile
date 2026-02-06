package com.google.android.gms.internal.ads;

import java.io.Serializable;
import oOOO0O0O.o000ooo0.OooOOO0;

final class zzfwi implements Serializable, zzfwh {
    final zzfwh zza;
    volatile transient boolean zzb;
    transient Object zzc;
    private final transient zzfwo zzd = new zzfwo();

    public zzfwi(zzfwh zzfwh) {
        this.zza = zzfwh;
    }

    public final String toString() {
        return OooOOO0.OooO00o("Suppliers.memoize(", (this.zzb ? OooOOO0.OooO00o("<supplier that returned ", String.valueOf(this.zzc), ">") : this.zza).toString(), ")");
    }

    public final Object zza() {
        if (!this.zzb) {
            synchronized (this.zzd) {
                try {
                    if (!this.zzb) {
                        Object zza2 = this.zza.zza();
                        this.zzc = zza2;
                        this.zzb = true;
                        return zza2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.zzc;
    }
}
