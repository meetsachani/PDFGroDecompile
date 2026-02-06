package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.List;
import oOOO0O0O.o000oOoO.C1651OooO;
import oOOO0O0O.o000oOoO.C1653OooO0O0;
import oOOO0O0O.o000oOoO.C1662OooOO0o;
import oOOO0O0O.o000oOoO.C1669eyd3OXAZgV;

public final class zzbef {
    @Nullable
    private C1662OooOO0o zza;
    @Nullable
    private C1653OooO0O0 zzb;
    @Nullable
    private C1651OooO zzc;
    @Nullable
    private zzbee zzd;

    public static boolean zzg(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
            ResolveInfo resolveActivity = packageManager.resolveActivity(intent, 0);
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            if (!(queryIntentActivities == null || resolveActivity == null)) {
                for (int i = 0; i < queryIntentActivities.size(); i++) {
                    if (resolveActivity.activityInfo.name.equals(queryIntentActivities.get(i).activityInfo.name)) {
                        return resolveActivity.activityInfo.packageName.equals(zzhhh.zza(context));
                    }
                }
            }
        }
        return false;
    }

    @Nullable
    public final C1662OooOO0o zza() {
        C1653OooO0O0 oooO0O0 = this.zzb;
        if (oooO0O0 == null) {
            this.zza = null;
        } else if (this.zza == null) {
            this.zza = oooO0O0.eyd3OXAZgV((C1669eyd3OXAZgV) null);
        }
        return this.zza;
    }

    public final void zzb(Activity activity) {
        String zza2;
        if (this.zzb == null && (zza2 = zzhhh.zza(activity)) != null) {
            zzhhi zzhhi = new zzhhi(this);
            this.zzc = zzhhi;
            C1653OooO0O0.HISPj7KHQ7(activity, zza2, zzhhi);
        }
    }

    public final void zzc(C1653OooO0O0 oooO0O0) {
        this.zzb = oooO0O0;
        oooO0O0.DxDJysLV5r();
        zzbee zzbee = this.zzd;
        if (zzbee != null) {
            zzbee.zza();
        }
    }

    public final void zzd() {
        this.zzb = null;
        this.zza = null;
    }

    public final void zze(zzbee zzbee) {
        this.zzd = zzbee;
    }

    public final void zzf(Activity activity) {
        C1651OooO oooO = this.zzc;
        if (oooO != null) {
            activity.unbindService(oooO);
            this.zzb = null;
            this.zza = null;
            this.zzc = null;
        }
    }
}
