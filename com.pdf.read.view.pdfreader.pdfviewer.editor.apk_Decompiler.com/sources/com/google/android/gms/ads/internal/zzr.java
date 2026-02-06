package com.google.android.gms.ads.internal;

import android.os.AsyncTask;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.internal.ads.zzavu;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

final class zzr extends AsyncTask {
    final /* synthetic */ zzu zza;

    public /* synthetic */ zzr(zzu zzu, zzt zzt) {
        Objects.requireNonNull(zzu);
        this.zza = zzu;
    }

    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        zzu zzu = this.zza;
        String str = (String) obj;
        if (zzu.zzf != null && str != null) {
            zzu.zzf.loadUrl(str);
        }
    }

    /* renamed from: zza */
    public final String doInBackground(Void... voidArr) {
        try {
            zzu zzu = this.zza;
            zzu.zzh = (zzavu) zzu.zzc.get(1000, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException e) {
            int i = zze.zza;
            zzo.zzk("", e);
        } catch (TimeoutException e2) {
            int i2 = zze.zza;
            zzo.zzk("", e2);
        }
        return this.zza.zzq();
    }
}
