package com.google.android.gms.internal.ads;

import oOOO0O0O.o000ooo0.OooOOO0;

final class zzfwk implements zzfwh {
    private static final zzfwh zza = new zzfwj();
    private final zzfwo zzb = new zzfwo();
    private volatile zzfwh zzc;
    private Object zzd;

    public zzfwk(zzfwh zzfwh) {
        this.zzc = zzfwh;
    }

    public final String toString() {
        Object obj = this.zzc;
        if (obj == zza) {
            obj = OooOOO0.OooO00o("<supplier that returned ", String.valueOf(this.zzd), ">");
        }
        return OooOOO0.OooO00o("Suppliers.memoize(", String.valueOf(obj), ")");
    }

    public final Object zza() {
        zzfwh zzfwh = this.zzc;
        zzfwh zzfwh2 = zza;
        if (zzfwh != zzfwh2) {
            synchronized (this.zzb) {
                try {
                    if (this.zzc != zzfwh2) {
                        Object zza2 = this.zzc.zza();
                        this.zzd = zza2;
                        this.zzc = zzfwh2;
                        return zza2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.zzd;
    }
}
