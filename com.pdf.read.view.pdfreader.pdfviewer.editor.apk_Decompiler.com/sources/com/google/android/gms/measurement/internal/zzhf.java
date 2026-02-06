package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public final class zzhf {
    @NonNull
    public final String zza;
    @NonNull
    public final String zzb;
    public final long zzc;
    @NonNull
    public final Bundle zzd;

    public zzhf(@NonNull String str, @NonNull String str2, @Nullable Bundle bundle, long j) {
        this.zza = str;
        this.zzb = str2;
        this.zzd = bundle;
        this.zzc = j;
    }

    public static zzhf zzb(zzbh zzbh) {
        return new zzhf(zzbh.zza, zzbh.zzc, zzbh.zzb.zzc(), zzbh.zzd);
    }

    public final String toString() {
        String obj = this.zzd.toString();
        StringBuilder sb = new StringBuilder("origin=");
        sb.append(this.zzb);
        sb.append(",name=");
        return C0810OooO0o.OooOO0O(sb, this.zza, ",params=", obj);
    }

    public final zzbh zza() {
        return new zzbh(this.zza, new zzbf(new Bundle(this.zzd)), this.zzb, this.zzc);
    }
}
