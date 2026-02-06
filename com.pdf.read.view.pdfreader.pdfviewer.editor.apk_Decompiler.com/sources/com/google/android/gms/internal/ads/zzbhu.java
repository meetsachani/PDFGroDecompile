package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzbhu extends zzayt implements zzbhw {
    public zzbhu(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener");
    }

    public final void zze(zzbhj zzbhj) throws RemoteException {
        Parcel zza = zza();
        zzayv.zzg(zza, zzbhj);
        zzdb(1, zza);
    }
}
