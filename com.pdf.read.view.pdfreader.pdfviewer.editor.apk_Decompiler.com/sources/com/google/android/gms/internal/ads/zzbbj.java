package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.Objects;

final class zzbbj implements BaseGmsClient.BaseOnConnectionFailedListener {
    final /* synthetic */ zzbbk zza;

    public zzbbj(zzbbk zzbbk) {
        Objects.requireNonNull(zzbbk);
        this.zza = zzbbk;
    }

    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        zzbbk zzbbk = this.zza;
        synchronized (zzbbk.zzc) {
            try {
                zzbbk.zzf = null;
                if (zzbbk.zzd != null) {
                    zzbbk.zzd = null;
                }
                zzbbk.zzc.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
