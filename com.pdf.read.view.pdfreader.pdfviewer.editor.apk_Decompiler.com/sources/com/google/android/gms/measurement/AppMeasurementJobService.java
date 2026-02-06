package com.google.android.gms.measurement;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.gms.measurement.internal.zzof;
import com.google.android.gms.measurement.internal.zzog;

public final class AppMeasurementJobService extends JobService implements zzof {
    private zzog zza;

    private final zzog zzd() {
        if (this.zza == null) {
            this.zza = new zzog(this);
        }
        return this.zza;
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

    public boolean onStartJob(@NonNull JobParameters jobParameters) {
        zzd().zzh(jobParameters);
        return true;
    }

    public boolean onStopJob(@NonNull JobParameters jobParameters) {
        return false;
    }

    public boolean onUnbind(@NonNull Intent intent) {
        zzd();
        zzog.zzj(intent);
        return true;
    }

    public final void zza(@NonNull Intent intent) {
    }

    public final void zzb(@NonNull JobParameters jobParameters, boolean z) {
        jobFinished(jobParameters, false);
    }

    public final boolean zzc(int i) {
        throw new UnsupportedOperationException();
    }
}
