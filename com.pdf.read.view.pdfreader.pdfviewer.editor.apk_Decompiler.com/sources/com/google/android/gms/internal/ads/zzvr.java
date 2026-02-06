package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public final class zzvr {
    public final int zza;
    @Nullable
    public final zzvh zzb;
    private final CopyOnWriteArrayList zzc;

    private zzvr(CopyOnWriteArrayList copyOnWriteArrayList, int i, @Nullable zzvh zzvh) {
        this.zzc = copyOnWriteArrayList;
        this.zza = 0;
        this.zzb = zzvh;
    }

    @CheckResult
    public final zzvr zza(int i, @Nullable zzvh zzvh) {
        return new zzvr(this.zzc, 0, zzvh);
    }

    public final void zzb(Handler handler, zzvs zzvs) {
        this.zzc.add(new zzvq(handler, zzvs));
    }

    public final void zzc(zzdn zzdn) {
        Iterator it2 = this.zzc.iterator();
        while (it2.hasNext()) {
            zzvq zzvq = (zzvq) it2.next();
            zzex.zzP(zzvq.zza, new zzvp(zzdn, zzvq.zzb));
        }
    }

    public final void zzd(zzvd zzvd) {
        zzc(new zzvk(this, zzvd));
    }

    public final void zze(zzuy zzuy, zzvd zzvd) {
        zzc(new zzvo(this, zzuy, zzvd));
    }

    public final void zzf(zzuy zzuy, zzvd zzvd) {
        zzc(new zzvm(this, zzuy, zzvd));
    }

    public final void zzg(zzuy zzuy, zzvd zzvd, IOException iOException, boolean z) {
        zzc(new zzvn(this, zzuy, zzvd, iOException, z));
    }

    public final void zzh(zzuy zzuy, zzvd zzvd, int i) {
        zzc(new zzvl(this, zzuy, zzvd, i));
    }

    public final void zzi(zzvs zzvs) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.zzc;
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            zzvq zzvq = (zzvq) it2.next();
            if (zzvq.zzb == zzvs) {
                copyOnWriteArrayList.remove(zzvq);
            }
        }
    }

    public zzvr() {
        this(new CopyOnWriteArrayList(), 0, (zzvh) null);
    }
}
