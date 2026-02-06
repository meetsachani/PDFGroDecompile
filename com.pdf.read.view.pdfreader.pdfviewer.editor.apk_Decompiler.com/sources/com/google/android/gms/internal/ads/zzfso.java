package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

public abstract class zzfso extends zzayu implements zzfsp {
    public zzfso() {
        super("com.google.android.play.core.lmd.protocol.ILmdOverlayServiceListener");
    }

    public final boolean zzde(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        zzayv.zzd(parcel);
        zzb((Bundle) zzayv.zza(parcel, Bundle.CREATOR));
        return true;
    }
}
