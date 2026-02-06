package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzayt;
import com.google.android.gms.internal.ads.zzayv;

public final class zzdr extends zzayt implements zzdt {
    public zzdr(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IOnPaidEventListener");
    }

    public final void zze(zzt zzt) throws RemoteException {
        Parcel zza = zza();
        zzayv.zze(zza, zzt);
        zzdb(1, zza);
    }

    public final boolean zzf() throws RemoteException {
        Parcel zzda = zzda(2, zza());
        boolean zzh = zzayv.zzh(zzda);
        zzda.recycle();
        return zzh;
    }
}
