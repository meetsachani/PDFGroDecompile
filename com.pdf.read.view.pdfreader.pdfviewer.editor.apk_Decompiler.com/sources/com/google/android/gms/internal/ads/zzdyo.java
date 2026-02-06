package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.common.ConnectionResult;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzdyo extends zzdyi {
    private String zzg;
    private int zzh = 1;

    public zzdyo(Context context) {
        this.zzf = new zzbuv(context, zzv.zzv().zzb(), this, this);
    }

    public final void onConnected(@Nullable Bundle bundle) {
        synchronized (this.zzb) {
            try {
                if (!this.zzd) {
                    this.zzd = true;
                    int i = this.zzh;
                    if (i == 2) {
                        this.zzf.zzp().zze(this.zze, ((Boolean) zzbd.zzc().zzb(zzbde.zznp)).booleanValue() ? new zzdyh(this.zza, this.zze) : new zzdyg(this));
                    } else if (i == 3) {
                        this.zzf.zzp().zzh(this.zzg, ((Boolean) zzbd.zzc().zzb(zzbde.zznp)).booleanValue() ? new zzdyh(this.zza, this.zze) : new zzdyg(this));
                    } else {
                        this.zza.zzd(new zzdyx(1));
                    }
                }
            } catch (RemoteException | IllegalArgumentException unused) {
                this.zza.zzd(new zzdyx(1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        int i = zze.zza;
        zzo.zze("Cannot connect to remote service, fallback to local instance.");
        this.zza.zzd(new zzdyx(1));
    }

    public final C5537OooOoOO zza(zzbvq zzbvq) {
        synchronized (this.zzb) {
            try {
                int i = this.zzh;
                if (i != 1 && i != 2) {
                    C5537OooOoOO zzg2 = zzgdn.zzg(new zzdyx(2));
                    return zzg2;
                } else if (this.zzc) {
                    zzcak zzcak = this.zza;
                    return zzcak;
                } else {
                    this.zzh = 2;
                    this.zzc = true;
                    this.zze = zzbvq;
                    this.zzf.checkAvailabilityAndConnect();
                    zzcak zzcak2 = this.zza;
                    zzcak2.addListener(new zzdym(this), zzcaf.zzg);
                    return zzcak2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C5537OooOoOO zzd(String str) {
        synchronized (this.zzb) {
            try {
                int i = this.zzh;
                if (i != 1 && i != 3) {
                    C5537OooOoOO zzg2 = zzgdn.zzg(new zzdyx(2));
                    return zzg2;
                } else if (this.zzc) {
                    zzcak zzcak = this.zza;
                    return zzcak;
                } else {
                    this.zzh = 3;
                    this.zzc = true;
                    this.zzg = str;
                    this.zzf.checkAvailabilityAndConnect();
                    zzcak zzcak2 = this.zza;
                    zzcak2.addListener(new zzdyn(this), zzcaf.zzg);
                    return zzcak2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
