package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.DeadObjectException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.Objects;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

final class zzbma implements BaseGmsClient.BaseConnectionCallbacks {
    final /* synthetic */ zzcak zza;
    final /* synthetic */ zzbmc zzb;

    public zzbma(zzbmc zzbmc, zzcak zzcak) {
        this.zza = zzcak;
        Objects.requireNonNull(zzbmc);
        this.zzb = zzbmc;
    }

    public final void onConnected(@Nullable Bundle bundle) {
        try {
            this.zza.zzc(this.zzb.zza.zzp());
        } catch (DeadObjectException e) {
            this.zza.zzd(e);
        }
    }

    public final void onConnectionSuspended(int i) {
        this.zza.zzd(new RuntimeException(C2371HISPj7KHQ7.cWbN6pumKk(i, "onConnectionSuspended: ")));
    }
}
