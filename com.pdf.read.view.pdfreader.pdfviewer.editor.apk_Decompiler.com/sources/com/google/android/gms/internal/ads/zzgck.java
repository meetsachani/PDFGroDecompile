package com.google.android.gms.internal.ads;

import com.ironsource.d9;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

abstract class zzgck extends zzgdd implements Runnable {
    public static final /* synthetic */ int zzc = 0;
    C5537OooOoOO zza;
    Object zzb;

    public zzgck(C5537OooOoOO oooOoOO, Object obj) {
        oooOoOO.getClass();
        this.zza = oooOoOO;
        this.zzb = obj;
    }

    public final void run() {
        C5537OooOoOO oooOoOO = this.zza;
        Object obj = this.zzb;
        boolean z = true;
        boolean isCancelled = isCancelled() | (oooOoOO == null);
        if (obj != null) {
            z = false;
        }
        if (!isCancelled && !z) {
            this.zza = null;
            if (!oooOoOO.isCancelled()) {
                try {
                    try {
                        Object zze = zze(obj, zzgdn.zzp(oooOoOO));
                        this.zzb = null;
                        zzf(zze);
                    } catch (Throwable th) {
                        this.zzb = null;
                        throw th;
                    }
                } catch (CancellationException unused) {
                    cancel(false);
                } catch (ExecutionException e) {
                    zzd(e.getCause());
                } catch (Exception e2) {
                    zzd(e2);
                } catch (Error e3) {
                    zzd(e3);
                }
            } else {
                zzn(oooOoOO);
            }
        }
    }

    public final String zza() {
        C5537OooOoOO oooOoOO = this.zza;
        Object obj = this.zzb;
        String zza2 = super.zza();
        String OooO00o = oooOoOO != null ? OooOOO0.OooO00o("inputFuture=[", oooOoOO.toString(), "], ") : "";
        if (obj != null) {
            return C3038OoooO.OooO0o(OooO00o, "function=[", obj.toString(), d9.i.e);
        }
        if (zza2 != null) {
            return OooO00o.concat(zza2);
        }
        return null;
    }

    public final void zzb() {
        zzl(this.zza);
        this.zza = null;
        this.zzb = null;
    }

    public abstract Object zze(Object obj, Object obj2) throws Exception;

    public abstract void zzf(Object obj);
}
