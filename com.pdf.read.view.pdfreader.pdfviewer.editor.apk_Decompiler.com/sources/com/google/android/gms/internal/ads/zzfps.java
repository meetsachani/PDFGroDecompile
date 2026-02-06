package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzfps extends zzayt implements IInterface {
    public zzfps(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.gass.internal.IGassService");
    }

    public final zzfpq zze(zzfpo zzfpo) throws RemoteException {
        Parcel zza = zza();
        zzayv.zze(zza, zzfpo);
        Parcel zzda = zzda(1, zza);
        zzfpq zzfpq = (zzfpq) zzayv.zza(zzda, zzfpq.CREATOR);
        zzda.recycle();
        return zzfpq;
    }

    public final zzfpz zzf(zzfpx zzfpx) throws RemoteException {
        Parcel zza = zza();
        zzayv.zze(zza, zzfpx);
        Parcel zzda = zzda(3, zza);
        zzfpz zzfpz = (zzfpz) zzayv.zza(zzda, zzfpz.CREATOR);
        zzda.recycle();
        return zzfpz;
    }

    public final void zzg(zzfpl zzfpl) throws RemoteException {
        Parcel zza = zza();
        zzayv.zze(zza, zzfpl);
        zzdb(2, zza);
    }
}
