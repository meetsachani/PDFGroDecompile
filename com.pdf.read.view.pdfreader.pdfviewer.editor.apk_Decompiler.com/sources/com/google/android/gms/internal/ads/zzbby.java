package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.zzv;
import java.util.concurrent.Future;

public final class zzbby {
    /* access modifiers changed from: private */
    @Nullable
    public zzbbn zza;
    /* access modifiers changed from: private */
    public boolean zzb;
    private final Context zzc;
    /* access modifiers changed from: private */
    public final Object zzd = new Object();

    public zzbby(Context context) {
        this.zzc = context;
    }

    public static /* bridge */ /* synthetic */ void zze(zzbby zzbby) {
        synchronized (zzbby.zzd) {
            try {
                zzbbn zzbbn = zzbby.zza;
                if (zzbbn != null) {
                    zzbbn.disconnect();
                    zzbby.zza = null;
                    Binder.flushPendingCommands();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Future zzc(zzbbo zzbbo) {
        zzbbs zzbbs = new zzbbs(this);
        zzbbw zzbbw = new zzbbw(this, zzbbo, zzbbs);
        zzbbx zzbbx = new zzbbx(this, zzbbs);
        synchronized (this.zzd) {
            zzbbn zzbbn = new zzbbn(this.zzc, zzv.zzv().zzb(), zzbbw, zzbbx);
            this.zza = zzbbn;
            zzbbn.checkAvailabilityAndConnect();
        }
        return zzbbs;
    }
}
