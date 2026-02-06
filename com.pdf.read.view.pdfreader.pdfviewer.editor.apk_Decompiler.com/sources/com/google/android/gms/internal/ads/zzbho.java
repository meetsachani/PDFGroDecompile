package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzbho extends zzayt implements zzbhq {
    public zzbho(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnContentAdLoadedListener");
    }

    public final void zze(zzbhg zzbhg) throws RemoteException {
        Parcel zza = zza();
        zzayv.zzg(zza, zzbhg);
        zzdb(1, zza);
    }
}
