package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.measurement.internal.zzof;
import com.google.android.gms.measurement.internal.zzog;
import oOOO0O0O.o000oooo.C1865HISPj7KHQ7;

public final class AppMeasurementService extends Service implements zzof {
    private zzog zza;

    private final zzog zzd() {
        if (this.zza == null) {
            this.zza = new zzog(this);
        }
        return this.zza;
    }

    @Nullable
    public IBinder onBind(@NonNull Intent intent) {
        return zzd().zzb(intent);
    }

    public void onCreate() {
        super.onCreate();
        zzd().zzf();
    }

    public void onDestroy() {
        zzd().zzg();
        super.onDestroy();
    }

    public void onRebind(@NonNull Intent intent) {
        zzd();
        zzog.zzi(intent);
    }

    public int onStartCommand(@NonNull Intent intent, int i, int i2) {
        zzd().zza(intent, i, i2);
        return 2;
    }

    public boolean onUnbind(@NonNull Intent intent) {
        zzd();
        zzog.zzj(intent);
        return true;
    }

    public final void zza(@NonNull Intent intent) {
        C1865HISPj7KHQ7.completeWakefulIntent(intent);
    }

    public final void zzb(@NonNull JobParameters jobParameters, boolean z) {
        throw new UnsupportedOperationException();
    }

    public final boolean zzc(int i) {
        return stopSelfResult(i);
    }
}
