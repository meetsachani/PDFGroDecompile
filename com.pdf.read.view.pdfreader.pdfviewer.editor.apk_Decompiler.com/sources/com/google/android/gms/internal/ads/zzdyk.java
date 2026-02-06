package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.zzv;
import java.util.concurrent.Executor;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzdyk extends zzdyi {
    private final Context zzg;
    private final Executor zzh;

    public zzdyk(Context context, Executor executor) {
        this.zzg = context;
        this.zzh = executor;
        this.zzf = new zzbuv(context, zzv.zzv().zzb(), this, this);
    }

    public final void onConnected(Bundle bundle) {
        synchronized (this.zzb) {
            try {
                if (!this.zzd) {
                    this.zzd = true;
                    this.zzf.zzp().zzf(this.zze, ((Boolean) zzbd.zzc().zzb(zzbde.zznp)).booleanValue() ? new zzdyh(this.zza, this.zze) : new zzdyg(this));
                }
            } catch (RemoteException | IllegalArgumentException unused) {
                this.zza.zzd(new zzdyx(1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C5537OooOoOO zza(zzbvq zzbvq) {
        synchronized (this.zzb) {
            try {
                if (this.zzc) {
                    zzcak zzcak = this.zza;
                    return zzcak;
                }
                this.zzc = true;
                this.zze = zzbvq;
                this.zzf.checkAvailabilityAndConnect();
                zzcak zzcak2 = this.zza;
                zzcak2.addListener(new zzdyj(this), zzcaf.zzg);
                zzdyi.zzc(this.zzg, zzcak2, this.zzh);
                return zzcak2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
