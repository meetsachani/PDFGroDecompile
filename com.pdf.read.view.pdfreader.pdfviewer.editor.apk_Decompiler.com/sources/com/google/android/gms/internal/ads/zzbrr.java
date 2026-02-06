package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

public abstract class zzbrr extends zzayu implements zzbrs {
    public zzbrr() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
    }

    public final boolean zzde(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            String readString = parcel.readString();
            zzayv.zzd(parcel);
            zze(readString);
        } else if (i == 2) {
            String readString2 = parcel.readString();
            zzayv.zzd(parcel);
            zzf(readString2);
        } else if (i != 3) {
            return false;
        } else {
            zzayv.zzd(parcel);
            zzg((zze) zzayv.zza(parcel, zze.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }
}
