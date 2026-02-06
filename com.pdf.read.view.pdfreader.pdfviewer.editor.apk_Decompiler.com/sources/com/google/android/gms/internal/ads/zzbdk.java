package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;

@Deprecated
public final class zzbdk {
    public static final void zza(zzbdj zzbdj, @Nullable zzbdh zzbdh) {
        if (zzbdh.zza() == null) {
            throw new IllegalArgumentException("Context can't be null. Please set up context in CsiConfiguration.");
        } else if (!TextUtils.isEmpty(zzbdh.zzb())) {
            zzbdj.zzd(zzbdh.zza(), zzbdh.zzb(), zzbdh.zzc(), zzbdh.zzd());
        } else {
            throw new IllegalArgumentException("AfmaVersion can't be null or empty. Please set up afmaVersion in CsiConfiguration.");
        }
    }
}
