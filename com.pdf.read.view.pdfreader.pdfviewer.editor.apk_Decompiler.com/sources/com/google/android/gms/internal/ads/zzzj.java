package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public final class zzzj {
    private final CopyOnWriteArrayList zza = new CopyOnWriteArrayList();

    public final void zza(Handler handler, zzzk zzzk) {
        zzc(zzzk);
        this.zza.add(new zzzi(handler, zzzk));
    }

    public final void zzb(int i, long j, long j2) {
        Iterator it2 = this.zza.iterator();
        while (it2.hasNext()) {
            zzzi zzzi = (zzzi) it2.next();
            if (!zzzi.zzc) {
                zzzi.zza.post(new zzzh(zzzi, i, j, j2));
            }
        }
    }

    public final void zzc(zzzk zzzk) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.zza;
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            zzzi zzzi = (zzzi) it2.next();
            if (zzzi.zzb == zzzk) {
                zzzi.zzc();
                copyOnWriteArrayList.remove(zzzi);
            }
        }
    }
}
