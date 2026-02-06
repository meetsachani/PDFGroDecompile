package com.google.android.gms.internal.ads;

import com.ironsource.ch;
import java.util.HashMap;

public final /* synthetic */ class zzdmq implements zzazd {
    public final /* synthetic */ zzcfg zza;

    public /* synthetic */ zzdmq(zzcfg zzcfg) {
        this.zza = zzcfg;
    }

    public final void zzdr(zzazc zzazc) {
        HashMap hashMap = new HashMap();
        hashMap.put(ch.k, true != zzazc.zzj ? "0" : "1");
        this.zza.zzd("onAdVisibilityChanged", hashMap);
    }
}
