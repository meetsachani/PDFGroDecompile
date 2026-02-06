package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

public abstract class zzbyw extends zzayu implements zzbyx {
    public zzbyw() {
        super("com.google.android.gms.ads.internal.signals.ISignalCallback");
    }

    public final boolean zzde(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            parcel.readString();
            parcel.readString();
            zzayv.zzd(parcel);
        } else if (i == 2) {
            String readString = parcel.readString();
            zzayv.zzd(parcel);
            zzb(readString);
        } else if (i != 3) {
            return false;
        } else {
            zzayv.zzd(parcel);
            zzc(parcel.readString(), parcel.readString(), (Bundle) zzayv.zza(parcel, Bundle.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }
}
