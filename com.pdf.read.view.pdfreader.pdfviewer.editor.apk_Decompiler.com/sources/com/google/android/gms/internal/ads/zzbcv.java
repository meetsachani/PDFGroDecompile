package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzbd;
import org.json.JSONObject;

public abstract class zzbcv {
    private final int zza;
    private final String zzb;
    private final Object zzc;
    private final Object zzd;

    public /* synthetic */ zzbcv(int i, String str, Object obj, Object obj2, zzbcu zzbcu) {
        this.zza = i;
        this.zzb = str;
        this.zzc = obj;
        this.zzd = obj2;
        zzbd.zza().zzd(this);
    }

    public static zzbcv zzf(int i, String str, float f, float f2) {
        return new zzbcs(1, str, Float.valueOf(f), Float.valueOf(f2));
    }

    public static zzbcv zzg(int i, String str, int i2, int i3) {
        return new zzbcq(1, str, Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static zzbcv zzh(int i, String str, long j, long j2) {
        return new zzbcr(1, str, Long.valueOf(j), Long.valueOf(j2));
    }

    public static zzbcv zzi(int i, String str) {
        zzbct zzbct = new zzbct(1, "gads:sdk_core_constants:experiment_id", (String) null, (String) null);
        zzbd.zza().zzc(zzbct);
        return zzbct;
    }

    public static zzbcv zzj(int i, String str) {
        zzbct zzbct = new zzbct(1, "gads:sdk_core_constants_service:experiment_id", (String) null, (String) null);
        zzbd.zza().zze(zzbct);
        return zzbct;
    }

    public abstract Object zza(JSONObject jSONObject);

    public abstract Object zzb(Bundle bundle);

    public abstract Object zzc(SharedPreferences sharedPreferences);

    public abstract void zzd(SharedPreferences.Editor editor, Object obj);

    public final int zze() {
        return this.zza;
    }

    public final Object zzk() {
        return zzbd.zzc().zzb(this);
    }

    public final Object zzl() {
        return zzbd.zzc().zzf() ? this.zzd : this.zzc;
    }

    public final String zzm() {
        return this.zzb;
    }
}
