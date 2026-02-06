package com.google.android.gms.internal.ads;

import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.zzv;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00o00o0.C2756OooO0OO;

public final class zzcgz {
    @Nullable
    private String zza = null;
    @Nullable
    private zzhcs zzb = null;
    private final AtomicBoolean zzc = new AtomicBoolean(false);

    @Nullable
    public final zzhcs zza() {
        return this.zzb;
    }

    @Nullable
    public final String zzb() {
        return this.zza;
    }

    public final void zzc() {
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzjl)).booleanValue() && !this.zzc.getAndSet(true) && SJowARcXwM.OooOo0O("GET_VARIATIONS_HEADER")) {
            try {
                String eyd3OXAZgV = C2756OooO0OO.eyd3OXAZgV();
                if (!eyd3OXAZgV.isEmpty()) {
                    this.zza = eyd3OXAZgV;
                    this.zzb = zzhcs.zzd(Base64.decode(eyd3OXAZgV, 0), zzgyr.zzb());
                }
            } catch (zzgzw | IllegalArgumentException e) {
                zzv.zzp().zzv(e, "ChromeVariations");
            }
        }
    }
}
