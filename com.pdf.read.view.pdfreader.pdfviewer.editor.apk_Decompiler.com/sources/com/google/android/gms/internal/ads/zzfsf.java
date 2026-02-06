package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.IOException;

public final class zzfsf extends zzfsd {
    private static zzfsf zzd;

    private zzfsf(Context context) {
        super(context, "paidv2_id", "paidv2_creation_time", "PaidV2LifecycleImpl");
    }

    public static final zzfsf zzi(Context context) {
        zzfsf zzfsf;
        synchronized (zzfsf.class) {
            try {
                if (zzd == null) {
                    zzd = new zzfsf(context);
                }
                zzfsf = zzd;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzfsf;
    }

    public final zzfsa zzh(long j, boolean z) throws IOException {
        synchronized (zzfsf.class) {
            try {
                if (!this.zzc.zzd()) {
                    zzfsa zzfsa = new zzfsa();
                    return zzfsa;
                }
                zzfsa zzb = zzb((String) null, (String) null, j, z);
                return zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzj() throws IOException {
        synchronized (zzfsf.class) {
            try {
                if (zzg(false)) {
                    zzf(false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
