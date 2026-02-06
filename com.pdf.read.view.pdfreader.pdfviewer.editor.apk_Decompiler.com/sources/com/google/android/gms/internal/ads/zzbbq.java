package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzbbq extends zzayt implements IInterface {
    public zzbbq(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.cache.ICacheService");
    }

    public final long zze(zzbbo zzbbo) throws RemoteException {
        Parcel zza = zza();
        zzayv.zze(zza, zzbbo);
        Parcel zzda = zzda(3, zza);
        long readLong = zzda.readLong();
        zzda.recycle();
        return readLong;
    }

    public final zzbbl zzf(zzbbo zzbbo) throws RemoteException {
        Parcel zza = zza();
        zzayv.zze(zza, zzbbo);
        Parcel zzda = zzda(1, zza);
        zzbbl zzbbl = (zzbbl) zzayv.zza(zzda, zzbbl.CREATOR);
        zzda.recycle();
        return zzbbl;
    }

    public final zzbbl zzg(zzbbo zzbbo) throws RemoteException {
        Parcel zza = zza();
        zzayv.zze(zza, zzbbo);
        Parcel zzda = zzda(2, zza);
        zzbbl zzbbl = (zzbbl) zzayv.zza(zzda, zzbbl.CREATOR);
        zzda.recycle();
        return zzbbl;
    }
}
