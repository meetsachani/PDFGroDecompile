package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.formats.UnifiedNativeAd;
import com.google.android.gms.ads.internal.client.zzdi;
import com.google.android.gms.ads.internal.client.zzdj;
import com.google.android.gms.ads.internal.client.zzdk;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.List;

public final class zzbik extends UnifiedNativeAd {
    private final zzbij zza;
    private final List zzb = new ArrayList();
    private final zzbgq zzc;
    private final VideoController zzd = new VideoController();
    private final List zze = new ArrayList();

    public zzbik(zzbij zzbij) {
        zzbgp zzbgp;
        IBinder iBinder;
        this.zza = zzbij;
        zzbgq zzbgq = null;
        try {
            List zzv = zzbij.zzv();
            if (zzv != null) {
                for (Object next : zzv) {
                    if (!(next instanceof IBinder) || (iBinder = (IBinder) next) == null) {
                        zzbgp = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                        zzbgp = queryLocalInterface instanceof zzbgp ? (zzbgp) queryLocalInterface : new zzbgn(iBinder);
                    }
                    if (zzbgp != null) {
                        this.zzb.add(new zzbgq(zzbgp));
                    }
                }
            }
        } catch (RemoteException e) {
            zzo.zzh("", e);
        }
        try {
            List zzw = this.zza.zzw();
            if (zzw != null) {
                for (Object next2 : zzw) {
                    zzdj zzb2 = next2 instanceof IBinder ? zzdi.zzb((IBinder) next2) : null;
                    if (zzb2 != null) {
                        this.zze.add(new zzdk(zzb2));
                    }
                }
            }
        } catch (RemoteException e2) {
            zzo.zzh("", e2);
        }
        try {
            zzbgp zzl = this.zza.zzl();
            if (zzl != null) {
                zzbgq = new zzbgq(zzl);
            }
        } catch (RemoteException e3) {
            zzo.zzh("", e3);
        }
        this.zzc = zzbgq;
        try {
            if (this.zza.zzj() != null) {
                new zzbgj(this.zza.zzj());
            }
        } catch (RemoteException e4) {
            zzo.zzh("", e4);
        }
    }

    public final void performClick(Bundle bundle) {
        try {
            this.zza.zzA(bundle);
        } catch (RemoteException e) {
            zzo.zzh("", e);
        }
    }

    public final boolean recordImpression(Bundle bundle) {
        try {
            return this.zza.zzL(bundle);
        } catch (RemoteException e) {
            zzo.zzh("", e);
            return false;
        }
    }

    public final void reportTouchEvent(Bundle bundle) {
        try {
            this.zza.zzD(bundle);
        } catch (RemoteException e) {
            zzo.zzh("", e);
        }
    }

    public final VideoController zza() {
        try {
            zzbij zzbij = this.zza;
            if (zzbij.zzi() != null) {
                this.zzd.zzb(zzbij.zzi());
            }
        } catch (RemoteException e) {
            zzo.zzh("Exception occurred while getting video controller", e);
        }
        return this.zzd;
    }

    public final NativeAd.Image zzb() {
        return this.zzc;
    }

    @Nullable
    public final Double zzc() {
        try {
            double zze2 = this.zza.zze();
            if (zze2 == -1.0d) {
                return null;
            }
            return Double.valueOf(zze2);
        } catch (RemoteException e) {
            zzo.zzh("", e);
            return null;
        }
    }

    @Nullable
    public final Object zzd() {
        try {
            IObjectWrapper zzm = this.zza.zzm();
            if (zzm != null) {
                return ObjectWrapper.unwrap(zzm);
            }
            return null;
        } catch (RemoteException e) {
            zzo.zzh("", e);
            return null;
        }
    }

    @Nullable
    public final String zze() {
        try {
            return this.zza.zzo();
        } catch (RemoteException e) {
            zzo.zzh("", e);
            return null;
        }
    }

    @Nullable
    public final String zzf() {
        try {
            return this.zza.zzp();
        } catch (RemoteException e) {
            zzo.zzh("", e);
            return null;
        }
    }

    @Nullable
    public final String zzg() {
        try {
            return this.zza.zzq();
        } catch (RemoteException e) {
            zzo.zzh("", e);
            return null;
        }
    }

    @Nullable
    public final String zzh() {
        try {
            return this.zza.zzr();
        } catch (RemoteException e) {
            zzo.zzh("", e);
            return null;
        }
    }

    @Nullable
    public final String zzi() {
        try {
            return this.zza.zzt();
        } catch (RemoteException e) {
            zzo.zzh("", e);
            return null;
        }
    }

    @Nullable
    public final String zzj() {
        try {
            return this.zza.zzu();
        } catch (RemoteException e) {
            zzo.zzh("", e);
            return null;
        }
    }

    public final List zzk() {
        return this.zzb;
    }
}
