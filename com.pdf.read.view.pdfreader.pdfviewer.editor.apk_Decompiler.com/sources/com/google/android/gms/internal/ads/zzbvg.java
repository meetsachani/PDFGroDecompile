package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.zzbb;

public final class zzbvg extends zzayt implements zzbvi {
    public zzbvg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
    }

    public final void zze(zzbb zzbb) throws RemoteException {
        Parcel zza = zza();
        zzayv.zze(zza, zzbb);
        zzdb(2, zza);
    }

    public final void zzf(ParcelFileDescriptor parcelFileDescriptor) throws RemoteException {
        Parcel zza = zza();
        zzayv.zze(zza, parcelFileDescriptor);
        zzdb(1, zza);
    }

    public final void zzg(ParcelFileDescriptor parcelFileDescriptor, zzbvq zzbvq) throws RemoteException {
        Parcel zza = zza();
        zzayv.zze(zza, parcelFileDescriptor);
        zzayv.zze(zza, zzbvq);
        zzdb(3, zza);
    }
}
