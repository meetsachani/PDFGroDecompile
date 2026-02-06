package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;
import oOOO0O0O.o00oO0o.C3038OoooO;

public final class zzbyy extends zzayt implements zzbza {
    public zzbyy(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.signals.ISignalGenerator");
    }

    public final IObjectWrapper zze(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, String str, IObjectWrapper iObjectWrapper3) throws RemoteException {
        Parcel zza = zza();
        zzayv.zzg(zza, iObjectWrapper);
        zzayv.zzg(zza, iObjectWrapper2);
        zza.writeString(str);
        zzayv.zzg(zza, iObjectWrapper3);
        return C3038OoooO.SJowARcXwM(zzda(11, zza));
    }

    public final void zzf(IObjectWrapper iObjectWrapper, zzbze zzbze, zzbyx zzbyx) throws RemoteException {
        Parcel zza = zza();
        zzayv.zzg(zza, iObjectWrapper);
        zzayv.zze(zza, zzbze);
        zzayv.zzg(zza, zzbyx);
        zzdb(1, zza);
    }

    public final void zzg(zzbui zzbui) throws RemoteException {
        throw null;
    }

    public final void zzh(List list, IObjectWrapper iObjectWrapper, zzbuf zzbuf) throws RemoteException {
        throw null;
    }

    public final void zzi(List list, IObjectWrapper iObjectWrapper, zzbuf zzbuf) throws RemoteException {
        throw null;
    }

    public final void zzj(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel zza = zza();
        zzayv.zzg(zza, iObjectWrapper);
        zzdb(8, zza);
    }

    public final void zzk(IObjectWrapper iObjectWrapper) throws RemoteException {
        throw null;
    }

    public final void zzl(List list, IObjectWrapper iObjectWrapper, zzbuf zzbuf) throws RemoteException {
        throw null;
    }

    public final void zzm(List list, IObjectWrapper iObjectWrapper, zzbuf zzbuf) throws RemoteException {
        throw null;
    }
}
