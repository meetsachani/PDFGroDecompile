package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzv;
import java.util.UUID;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import org.json.JSONObject;

public final class zzbpi implements zzgcu {
    private final String zza = "google.afma.activeView.handleUpdate";
    private final C5537OooOoOO zzb;

    public zzbpi(C5537OooOoOO oooOoOO, String str, zzbop zzbop, zzboo zzboo) {
        this.zzb = oooOoOO;
    }

    public static /* synthetic */ C5537OooOoOO zzb(zzbpi zzbpi, Object obj, zzboj zzboj) {
        zzcak zzcak = new zzcak();
        zzv.zzr();
        String uuid = UUID.randomUUID().toString();
        zzbke.zzo.zzc(uuid, new zzbph(zzbpi, zzcak));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", uuid);
        jSONObject.put("args", (JSONObject) obj);
        zzboj.zzp(zzbpi.zza, jSONObject);
        return zzcak;
    }

    public final C5537OooOoOO zza(Object obj) throws Exception {
        return zzc(obj);
    }

    public final C5537OooOoOO zzc(Object obj) {
        return zzgdn.zzn(this.zzb, new zzbpg(this, obj), zzcaf.zzg);
    }
}
