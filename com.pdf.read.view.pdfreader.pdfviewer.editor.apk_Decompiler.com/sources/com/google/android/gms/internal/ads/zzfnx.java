package com.google.android.gms.internal.ads;

import java.util.HashSet;
import org.json.JSONObject;

public final class zzfnx extends zzfnt {
    public zzfnx(zzfnm zzfnm, HashSet hashSet, JSONObject jSONObject, long j) {
        super(zzfnm, hashSet, jSONObject, j);
    }

    private final void zzc(String str) {
        zzfmi zza = zzfmi.zza();
        if (zza != null) {
            for (zzflp zzflp : zza.zzc()) {
                if (this.zza.contains(zzflp.zzh())) {
                    zzflp.zzg().zzd(str, this.zzc);
                }
            }
        }
    }

    public final /* synthetic */ Object doInBackground(Object[] objArr) {
        return this.zzb.toString();
    }

    public final /* synthetic */ void onPostExecute(Object obj) {
        String str = (String) obj;
        zzc(str);
        super.onPostExecute(str);
    }

    public final void zza(String str) {
        zzc(str);
        super.onPostExecute(str);
    }
}
