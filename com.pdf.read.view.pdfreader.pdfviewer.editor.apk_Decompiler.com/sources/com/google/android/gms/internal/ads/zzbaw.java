package com.google.android.gms.internal.ads;

import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbx;
import com.google.android.gms.ads.internal.client.zzdt;
import com.google.android.gms.ads.internal.client.zzea;
import com.google.android.gms.dynamic.IObjectWrapper;

public interface zzbaw extends IInterface {
    long zze() throws RemoteException;

    zzbx zzf() throws RemoteException;

    @Nullable
    zzea zzg() throws RemoteException;

    @Nullable
    String zzh() throws RemoteException;

    void zzi(boolean z) throws RemoteException;

    void zzj(zzdt zzdt) throws RemoteException;

    void zzk(long j) throws RemoteException;

    void zzl(IObjectWrapper iObjectWrapper, zzbbd zzbbd) throws RemoteException;
}
