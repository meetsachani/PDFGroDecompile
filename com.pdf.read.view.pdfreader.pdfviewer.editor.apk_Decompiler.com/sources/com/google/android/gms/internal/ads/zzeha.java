package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import oOOO0O0O.OoooOoo.C0810OooO0o;

final class zzeha {
    final String zza;
    final String zzb;
    int zzc;
    long zzd;
    @Nullable
    final Integer zze;

    public zzeha(String str, String str2, int i, long j, @Nullable Integer num) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = i;
        this.zzd = j;
        this.zze = num;
    }

    public final String toString() {
        Integer num;
        String str = this.zza + "." + this.zzc + "." + this.zzd;
        String str2 = this.zzb;
        if (!TextUtils.isEmpty(str2)) {
            str = C0810OooO0o.OooO0oo(str, ".", str2);
        }
        if (!((Boolean) zzbd.zzc().zzb(zzbde.zzbO)).booleanValue() || (num = this.zze) == null || TextUtils.isEmpty(str2)) {
            return str;
        }
        return str + "." + num;
    }
}
