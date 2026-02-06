package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

public abstract class zzblu extends zzayu implements zzblv {
    public zzblu() {
        super("com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheCallback");
    }

    public final boolean zzde(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        zzayv.zzd(parcel);
        zzb((ParcelFileDescriptor) zzayv.zza(parcel, ParcelFileDescriptor.CREATOR));
        return true;
    }
}
