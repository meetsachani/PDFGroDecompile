package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

public final /* synthetic */ class zzfuj implements Runnable {
    public final /* synthetic */ zzful zza;
    public final /* synthetic */ IBinder zzb;

    public /* synthetic */ zzfuj(zzful zzful, IBinder iBinder) {
        this.zza = zzful;
        this.zzb = iBinder;
    }

    public final void run() {
        zzfsn zzb2 = zzfsm.zzb(this.zzb);
        zzful zzful = this.zza;
        zzfun zzfun = zzful.zza;
        zzfun.zzj = zzb2;
        zzfun.zzc.zzc("linkToDeath", new Object[0]);
        try {
            IInterface zzb3 = zzfun.zzj;
            zzb3.getClass();
            zzb3.asBinder().linkToDeath(zzfun.zzh, 0);
        } catch (RemoteException e) {
            zzful.zza.zzc.zzb(e, "linkToDeath failed", new Object[0]);
        }
        zzfun zzfun2 = zzful.zza;
        zzfun2.zzf = false;
        synchronized (zzfun2.zze) {
            try {
                for (Runnable run : zzfun2.zze) {
                    run.run();
                }
                zzfun2.zze.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
