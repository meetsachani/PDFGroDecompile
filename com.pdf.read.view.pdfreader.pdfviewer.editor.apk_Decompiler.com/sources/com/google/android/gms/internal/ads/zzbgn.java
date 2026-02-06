package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;

public final class zzbgn extends zzayt implements zzbgp {
    public zzbgn(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdImage");
    }

    public final double zzb() throws RemoteException {
        Parcel zzda = zzda(3, zza());
        double readDouble = zzda.readDouble();
        zzda.recycle();
        return readDouble;
    }

    public final int zzc() throws RemoteException {
        Parcel zzda = zzda(5, zza());
        int readInt = zzda.readInt();
        zzda.recycle();
        return readInt;
    }

    public final int zzd() throws RemoteException {
        Parcel zzda = zzda(4, zza());
        int readInt = zzda.readInt();
        zzda.recycle();
        return readInt;
    }

    public final Uri zze() throws RemoteException {
        Parcel zzda = zzda(2, zza());
        Uri uri = (Uri) zzayv.zza(zzda, Uri.CREATOR);
        zzda.recycle();
        return uri;
    }

    public final IObjectWrapper zzf() throws RemoteException {
        return C3038OoooO.SJowARcXwM(zzda(1, zza()));
    }

    public final Map zzg() throws RemoteException {
        Parcel zzda = zzda(6, zza());
        HashMap zzc = zzayv.zzc(zzda);
        zzda.recycle();
        return zzc;
    }
}
