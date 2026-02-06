package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzv;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public final class zzazt {
    int zza;
    private final Object zzb = new Object();
    private final List zzc = new LinkedList();

    public final void zza(zzazs zzazs) {
        synchronized (this.zzb) {
            try {
                List list = this.zzc;
                if (list.size() >= 10) {
                    String str = "Queue is full, current size = " + list.size();
                    int i = zze.zza;
                    zzo.zze(str);
                    list.remove(0);
                }
                int i2 = this.zza;
                this.zza = i2 + 1;
                zzazs.zzg(i2);
                zzazs.zzk();
                list.add(zzazs);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zzb(zzazs zzazs) {
        synchronized (this.zzb) {
            try {
                Iterator it2 = this.zzc.iterator();
                while (it2.hasNext()) {
                    zzazs zzazs2 = (zzazs) it2.next();
                    if (!zzv.zzp().zzi().zzK()) {
                        if (!zzazs.equals(zzazs2) && zzazs2.zzc().equals(zzazs.zzc())) {
                            it2.remove();
                            return true;
                        }
                    } else if (!zzv.zzp().zzi().zzL() && !zzazs.equals(zzazs2) && zzazs2.zzd().equals(zzazs.zzd())) {
                        it2.remove();
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zzc(zzazs zzazs) {
        synchronized (this.zzb) {
            try {
                return this.zzc.contains(zzazs);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
