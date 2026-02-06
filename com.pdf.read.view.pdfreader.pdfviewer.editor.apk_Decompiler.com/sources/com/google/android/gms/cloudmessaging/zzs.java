package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

abstract class zzs {
    final int zza;
    final TaskCompletionSource zzb = new TaskCompletionSource();
    final int zzc;
    final Bundle zzd;

    public zzs(int i, int i2, Bundle bundle) {
        this.zza = i;
        this.zzc = i2;
        this.zzd = bundle;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request { what=");
        sb.append(this.zzc);
        sb.append(" id=");
        sb.append(this.zza);
        sb.append(" oneWay=");
        return C2371HISPj7KHQ7.OooO0O0("}", sb, zzb());
    }

    public abstract void zza(Bundle bundle);

    public abstract boolean zzb();

    public final void zzc(zzt zzt) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String zzs = toString();
            String obj = zzt.toString();
            Log.d("MessengerIpcClient", "Failing " + zzs + " with " + obj);
        }
        this.zzb.setException(zzt);
    }

    public final void zzd(Object obj) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String zzs = toString();
            String valueOf = String.valueOf(obj);
            Log.d("MessengerIpcClient", "Finishing " + zzs + " with " + valueOf);
        }
        this.zzb.setResult(obj);
    }
}
