package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.Objects;

final class zzbbx implements BaseGmsClient.BaseOnConnectionFailedListener {
    final /* synthetic */ zzcak zza;
    final /* synthetic */ zzbby zzb;

    public zzbbx(zzbby zzbby, zzcak zzcak) {
        this.zza = zzcak;
        Objects.requireNonNull(zzbby);
        this.zzb = zzbby;
    }

    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        synchronized (this.zzb.zzd) {
            this.zza.zzd(new RuntimeException("Connection failed."));
        }
    }
}
