package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

public final class zzcvt {
    @Nullable
    public static final zzbya zza(Context context, VersionInfoParcel versionInfoParcel, zzfca zzfca, zzbxw zzbxw) {
        zzbxx zzbxx = zzfca.zzA;
        if (zzbxx == null) {
            return null;
        }
        zzfcf zzfcf = zzfca.zzs;
        return new zzbxv(context, versionInfoParcel, zzbxx, zzfcf == null ? null : zzfcf.zzb, zzbxw);
    }
}
