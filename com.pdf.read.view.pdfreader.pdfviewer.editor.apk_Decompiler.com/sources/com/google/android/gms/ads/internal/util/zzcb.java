package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.internal.ads.zzbde;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class zzcb {
    private final Map zza = new HashMap();
    /* access modifiers changed from: private */
    public final List zzb = new ArrayList();
    private final Context zzc;

    public zzcb(Context context) {
        this.zzc = context;
    }

    public final synchronized void zzb(String str) {
        try {
            Map map = this.zza;
            if (!map.containsKey(str)) {
                SharedPreferences defaultSharedPreferences = Objects.equals(str, "__default__") ? PreferenceManager.getDefaultSharedPreferences(this.zzc) : this.zzc.getSharedPreferences(str, 0);
                zzca zzca = new zzca(this, str);
                map.put(str, zzca);
                defaultSharedPreferences.registerOnSharedPreferenceChangeListener(zzca);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void zzc() {
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzkQ)).booleanValue()) {
            zzv.zzr();
            Map zzw = zzs.zzw((String) zzbd.zzc().zzb(zzbde.zzkV));
            for (String zzb2 : zzw.keySet()) {
                zzb(zzb2);
            }
            zzd(new zzbz(zzw));
        }
    }

    public final synchronized void zzd(zzbz zzbz) {
        this.zzb.add(zzbz);
    }
}
