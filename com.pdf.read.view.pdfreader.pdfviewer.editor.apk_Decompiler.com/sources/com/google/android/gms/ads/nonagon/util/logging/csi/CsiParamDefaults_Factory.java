package com.google.android.gms.ads.nonagon.util.logging.csi;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzhgr;
import com.google.android.gms.internal.ads.zzhha;

public final class CsiParamDefaults_Factory implements zzhgr<CsiParamDefaults> {
    private final zzhha zza;
    private final zzhha zzb;

    private CsiParamDefaults_Factory(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static CsiParamDefaults_Factory create(zzhha<Context> zzhha, zzhha<VersionInfoParcel> zzhha2) {
        return new CsiParamDefaults_Factory(zzhha, zzhha2);
    }

    @NonNull
    public static CsiParamDefaults newInstance(@NonNull Context context, @NonNull VersionInfoParcel versionInfoParcel) {
        return new CsiParamDefaults(context, versionInfoParcel);
    }

    @NonNull
    /* renamed from: get */
    public CsiParamDefaults zzb() {
        return newInstance((Context) this.zza.zzb(), (VersionInfoParcel) this.zzb.zzb());
    }
}
