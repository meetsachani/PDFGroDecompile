package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzbdx extends zzayt implements zzbdz {
    public zzbdx(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.customrenderedad.client.IOnCustomRenderedAdLoadedListener");
    }

    public final void zze(zzbdw zzbdw) throws RemoteException {
        Parcel zza = zza();
        zzayv.zzg(zza, zzbdw);
        zzdb(1, zza);
    }
}
