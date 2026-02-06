package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzbvc extends zzayt implements zzbve {
    public zzbvc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    public final void zze(zzbvq zzbvq, zzbvi zzbvi) throws RemoteException {
        Parcel zza = zza();
        zzayv.zze(zza, zzbvq);
        zzayv.zzg(zza, zzbvi);
        zzdb(6, zza);
    }

    public final void zzf(zzbvq zzbvq, zzbvi zzbvi) throws RemoteException {
        Parcel zza = zza();
        zzayv.zze(zza, zzbvq);
        zzayv.zzg(zza, zzbvi);
        zzdb(5, zza);
    }

    public final void zzg(zzbvq zzbvq, zzbvi zzbvi) throws RemoteException {
        Parcel zza = zza();
        zzayv.zze(zza, zzbvq);
        zzayv.zzg(zza, zzbvi);
        zzdb(4, zza);
    }

    public final void zzh(String str, zzbvi zzbvi) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zzayv.zzg(zza, zzbvi);
        zzdb(7, zza);
    }

    public final void zzi(zzbva zzbva, zzbvj zzbvj) throws RemoteException {
        throw null;
    }
}
