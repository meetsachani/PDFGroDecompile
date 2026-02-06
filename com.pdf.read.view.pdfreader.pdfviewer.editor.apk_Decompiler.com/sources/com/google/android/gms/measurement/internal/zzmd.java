package com.google.android.gms.measurement.internal;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.os.PersistableBundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzih;

public final class zzmd extends zzg {
    private JobScheduler zza;

    public zzmd(zzio zzio) {
        super(zzio);
    }

    public final void zzd() {
        this.zza = (JobScheduler) this.zzu.zzaT().getSystemService("jobscheduler");
    }

    public final boolean zzf() {
        return true;
    }

    public final int zzh() {
        return "measurement-client".concat(String.valueOf(this.zzu.zzaT().getPackageName())).hashCode();
    }

    public final zzih zzi() {
        zza();
        zzg();
        zzio zzio = this.zzu;
        if (!zzio.zzf().zzx((String) null, zzgi.zzaR)) {
            return zzih.CLIENT_FLAG_OFF;
        }
        if (this.zza == null) {
            return zzih.MISSING_JOB_SCHEDULER;
        }
        if (!zzio.zzf().zzE()) {
            return zzih.NOT_ENABLED_IN_MANIFEST;
        }
        zzio zzio2 = this.zzu;
        return zzio2.zzh().zzj() >= 119000 ? !zzqf.zzas(zzio.zzaT(), "com.google.android.gms.measurement.AppMeasurementJobService") ? zzih.MEASUREMENT_SERVICE_NOT_ENABLED : !zzio2.zzu().zzad() ? zzih.NON_PLAY_MODE : zzih.CLIENT_UPLOAD_ELIGIBLE : zzih.SDK_TOO_OLD;
    }

    public final void zzj(long j) {
        zza();
        zzg();
        JobScheduler jobScheduler = this.zza;
        if (jobScheduler == null || jobScheduler.getPendingJob(zzh()) == null) {
            zzih zzi = zzi();
            if (zzi == zzih.CLIENT_UPLOAD_ELIGIBLE) {
                zzio zzio = this.zzu;
                zzio.zzaW().zzj().zzb("[sgtm] Scheduling Scion upload, millis", Long.valueOf(j));
                PersistableBundle persistableBundle = new PersistableBundle();
                persistableBundle.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
                zzio.zzaW().zzj().zzb("[sgtm] Scion upload job scheduled with result", ((JobScheduler) Preconditions.checkNotNull(this.zza)).schedule(new JobInfo.Builder(zzh(), new ComponentName(zzio.zzaT(), "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j).setOverrideDeadline(j + j).setExtras(persistableBundle).build()) == 1 ? "SUCCESS" : "FAILURE");
                return;
            }
            this.zzu.zzaW().zzj().zzb("[sgtm] Not eligible for Scion upload", zzi.name());
            return;
        }
        this.zzu.zzaW().zzj().zza("[sgtm] There's an existing pending job, skip this schedule.");
    }
}
