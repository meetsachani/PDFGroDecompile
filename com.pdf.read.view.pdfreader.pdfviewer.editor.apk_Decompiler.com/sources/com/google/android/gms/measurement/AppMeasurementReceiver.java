package com.google.android.gms.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.gms.measurement.internal.zzhx;
import oOOO0O0O.o000oooo.C1865HISPj7KHQ7;

public final class AppMeasurementReceiver extends C1865HISPj7KHQ7 implements zzhx.zza {
    private zzhx zza;

    @NonNull
    public BroadcastReceiver.PendingResult doGoAsync() {
        return goAsync();
    }

    public void doStartService(@NonNull Context context, @NonNull Intent intent) {
        C1865HISPj7KHQ7.startWakefulService(context, intent);
    }

    public void onReceive(@NonNull Context context, @NonNull Intent intent) {
        if (this.zza == null) {
            this.zza = new zzhx(this);
        }
        this.zza.zza(context, intent);
    }
}
