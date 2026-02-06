package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.gms.ads.internal.util.client.zzu;

public final /* synthetic */ class zzebv implements zzfge {
    public final /* synthetic */ zzeca zza;
    public final /* synthetic */ zzu zzb;
    public final /* synthetic */ String zzc;

    public /* synthetic */ zzebv(zzeca zzeca, zzu zzu, String str) {
        this.zza = zzeca;
        this.zzb = zzu;
        this.zzc = str;
    }

    public final Object zza(Object obj) {
        this.zza.zzg((SQLiteDatabase) obj, this.zzb, this.zzc);
        return null;
    }
}
