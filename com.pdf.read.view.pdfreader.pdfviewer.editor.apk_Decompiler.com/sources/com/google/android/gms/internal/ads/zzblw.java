package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzblw extends zzayt implements IInterface {
    public zzblw(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService");
    }

    public final void zze(zzblq zzblq, zzblv zzblv) throws RemoteException {
        Parcel zza = zza();
        zzayv.zze(zza, zzblq);
        zzayv.zzg(zza, zzblv);
        zzdc(2, zza);
    }
}
