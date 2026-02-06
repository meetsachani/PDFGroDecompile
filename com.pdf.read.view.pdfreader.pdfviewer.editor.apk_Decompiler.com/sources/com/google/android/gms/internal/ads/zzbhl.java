package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzbhl extends zzayt implements zzbhn {
    public zzbhl(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnAppInstallAdLoadedListener");
    }

    public final void zze(zzbhe zzbhe) throws RemoteException {
        Parcel zza = zza();
        zzayv.zzg(zza, zzbhe);
        zzdb(1, zza);
    }
}
