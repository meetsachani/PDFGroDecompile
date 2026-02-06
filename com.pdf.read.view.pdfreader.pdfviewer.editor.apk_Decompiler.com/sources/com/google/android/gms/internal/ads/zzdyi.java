package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.concurrent.Executor;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public abstract class zzdyi implements BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {
    protected final zzcak zza = new zzcak();
    protected final Object zzb = new Object();
    protected boolean zzc = false;
    protected boolean zzd = false;
    protected zzbvq zze;
    protected zzbuv zzf;

    public static void zzc(Context context, C5537OooOoOO oooOoOO, Executor executor) {
        if (((Boolean) zzbew.zzj.zze()).booleanValue() || ((Boolean) zzbew.zzh.zze()).booleanValue()) {
            zzgdn.zzr(oooOoOO, new zzdyf(context), executor);
        }
    }

    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        int i = zze.zza;
        zzo.zze("Disconnected from remote ad request service.");
        this.zza.zzd(new zzdyx(1));
    }

    public final void onConnectionSuspended(int i) {
        int i2 = zze.zza;
        zzo.zze("Cannot connect to remote service, fallback to local instance.");
    }

    public final void zzb() {
        synchronized (this.zzb) {
            try {
                this.zzd = true;
                if (!this.zzf.isConnected()) {
                    if (this.zzf.isConnecting()) {
                    }
                    Binder.flushPendingCommands();
                }
                this.zzf.disconnect();
                Binder.flushPendingCommands();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
