package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

public final /* synthetic */ class zzdv implements Runnable {
    public final /* synthetic */ CopyOnWriteArraySet zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ zzdw zzc;

    public /* synthetic */ zzdv(CopyOnWriteArraySet copyOnWriteArraySet, int i, zzdw zzdw) {
        this.zza = copyOnWriteArraySet;
        this.zzb = i;
        this.zzc = zzdw;
    }

    public final void run() {
        Iterator it2 = this.zza.iterator();
        while (it2.hasNext()) {
            zzdw zzdw = this.zzc;
            ((zzdy) it2.next()).zza(this.zzb, zzdw);
        }
    }
}
