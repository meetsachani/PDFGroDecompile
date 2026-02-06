package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.Context;

public abstract class zza {
    private static zza zza;

    public static zza zza(Context context) {
        zza zza2;
        synchronized (zza.class) {
            try {
                if (zza == null) {
                    zzai zzai = new zzai((zzal) null);
                    zzai.zzb((Application) context.getApplicationContext());
                    zza = zzai.zza();
                }
                zza2 = zza;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zza2;
    }

    public abstract zzj zzb();

    public abstract zzbo zzc();
}
