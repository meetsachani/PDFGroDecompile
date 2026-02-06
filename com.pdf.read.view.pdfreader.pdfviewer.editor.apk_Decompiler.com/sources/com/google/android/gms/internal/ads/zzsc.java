package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public final class zzsc {
    public final int zza;
    @Nullable
    public final zzvh zzb;
    private final CopyOnWriteArrayList zzc;

    private zzsc(CopyOnWriteArrayList copyOnWriteArrayList, int i, @Nullable zzvh zzvh) {
        this.zzc = copyOnWriteArrayList;
        this.zza = 0;
        this.zzb = zzvh;
    }

    @CheckResult
    public final zzsc zza(int i, @Nullable zzvh zzvh) {
        return new zzsc(this.zzc, 0, zzvh);
    }

    public final void zzb(Handler handler, zzsd zzsd) {
        this.zzc.add(new zzsb(handler, zzsd));
    }

    public final void zzc(zzsd zzsd) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.zzc;
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            zzsb zzsb = (zzsb) it2.next();
            if (zzsb.zza == zzsd) {
                copyOnWriteArrayList.remove(zzsb);
            }
        }
    }

    public zzsc() {
        this(new CopyOnWriteArrayList(), 0, (zzvh) null);
    }
}
