package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzbfy extends zzayt implements IInterface {
    public zzbfy(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
    }

    public final void zze(zzbuu zzbuu) throws RemoteException {
        Parcel zza = zza();
        zzayv.zzg(zza, zzbuu);
        zzdb(1, zza);
    }
}
