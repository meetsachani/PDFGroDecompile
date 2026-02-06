package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import oOOO0O0O.o00oO0o.C3038OoooO;

public final class zzbpx extends zzayt implements zzbpz {
    public zzbpx(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
    }

    public final IObjectWrapper zze() throws RemoteException {
        return C3038OoooO.SJowARcXwM(zzda(1, zza()));
    }

    public final boolean zzf() throws RemoteException {
        Parcel zzda = zzda(2, zza());
        boolean zzh = zzayv.zzh(zzda);
        zzda.recycle();
        return zzh;
    }
}
