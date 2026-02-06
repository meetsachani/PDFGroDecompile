package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;
import androidx.annotation.Nullable;

public final class zzqu {
    @Nullable
    private final Context zza;
    private Boolean zzb;

    public zzqu() {
        this((Context) null);
    }

    public final zzps zza(zzz zzz, zze zze) {
        int i;
        boolean z;
        zzz.getClass();
        zze.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || (i = zzz.zzH) == -1) {
            return zzps.zza;
        }
        Context context = this.zza;
        Boolean bool = this.zzb;
        boolean z2 = false;
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            if (context != null) {
                String parameters = zzcj.zzc(context).getParameters("offloadVariableRateSupported");
                this.zzb = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
            } else {
                this.zzb = Boolean.FALSE;
            }
            z = this.zzb.booleanValue();
        }
        String str = zzz.zzo;
        str.getClass();
        int zza2 = zzay.zza(str, zzz.zzk);
        if (zza2 == 0 || i2 < zzex.zzh(zza2)) {
            return zzps.zza;
        }
        int zzi = zzex.zzi(zzz.zzG);
        if (zzi == 0) {
            return zzps.zza;
        }
        try {
            AudioFormat zzx = zzex.zzx(i, zzi, zza2);
            if (i2 >= 31) {
                int HISPj7KHQ7 = AudioManager.getPlaybackOffloadSupport(zzx, zze.zza().zza);
                if (HISPj7KHQ7 == 0) {
                    return zzps.zza;
                }
                zzpq zzpq = new zzpq();
                if (i2 > 32 && HISPj7KHQ7 == 2) {
                    z2 = true;
                }
                zzpq.zza(true);
                zzpq.zzb(z2);
                zzpq.zzc(z);
                return zzpq.zzd();
            } else if (!AudioManager.isOffloadedPlaybackSupported(zzx, zze.zza().zza)) {
                return zzps.zza;
            } else {
                zzpq zzpq2 = new zzpq();
                zzpq2.zza(true);
                zzpq2.zzc(z);
                return zzpq2.zzd();
            }
        } catch (IllegalArgumentException unused) {
            return zzps.zza;
        }
    }

    public zzqu(@Nullable Context context) {
        this.zza = context == null ? null : context.getApplicationContext();
    }
}
