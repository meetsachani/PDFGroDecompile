package com.google.android.gms.ads.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zzad;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.ads.zzbeq;
import com.ironsource.d9;
import java.util.Map;
import java.util.TreeMap;

final class zzs {
    private final Context zza;
    private final String zzb;
    private final Map zzc = new TreeMap();
    private String zzd;
    private String zze;
    private final String zzf;

    public zzs(Context context, String str) {
        String str2;
        this.zza = context.getApplicationContext();
        this.zzb = str;
        String packageName = context.getPackageName();
        try {
            str2 = packageName + "-" + Wrappers.packageManager(context).getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            int i = zze.zza;
            zzo.zzh("Unable to get package version name for reporting", e);
            str2 = String.valueOf(packageName).concat("-missing");
        }
        this.zzf = str2;
    }

    public final String zza() {
        return this.zzf;
    }

    public final String zzb() {
        return this.zze;
    }

    public final String zzc() {
        return this.zzb;
    }

    public final String zzd() {
        return this.zzd;
    }

    public final Map zze() {
        return this.zzc;
    }

    public final void zzf(zzm zzm, VersionInfoParcel versionInfoParcel) {
        this.zzd = zzm.zzj.zza;
        Bundle bundle = zzm.zzm;
        Bundle bundle2 = bundle != null ? bundle.getBundle(AdMobAdapter.class.getName()) : null;
        if (bundle2 != null) {
            String str = (String) zzbeq.zzc.zze();
            for (String next : bundle2.keySet()) {
                if (str.equals(next)) {
                    this.zze = bundle2.getString(next);
                } else if (next.startsWith("csa_")) {
                    this.zzc.put(next.substring(4), bundle2.getString(next));
                }
            }
            Map map = this.zzc;
            map.put(d9.i.q, versionInfoParcel.afmaVersion);
            if (((Boolean) zzbeq.zza.zze()).booleanValue()) {
                Bundle zzb2 = zzad.zzb(this.zza, (String) zzbeq.zzb.zze());
                for (String next2 : zzb2.keySet()) {
                    map.put(next2, zzb2.get(next2).toString());
                }
            }
        }
    }
}
