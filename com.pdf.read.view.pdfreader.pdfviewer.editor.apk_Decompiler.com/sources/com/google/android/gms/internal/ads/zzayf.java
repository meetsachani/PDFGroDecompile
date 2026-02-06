package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

public final class zzayf extends zzayk {
    private static volatile Long zzh;
    private static final Object zzi = new Object();

    public zzayf(zzawx zzawx, String str, String str2, zzast zzast, int i, int i2) {
        super(zzawx, "AkswGwusnlvibekdTn6rp1TLruqBIpT26qUqw6ERX2GI+0q3NNodYWGNobvk/KA0", "+ySS/EYovSzthax5b5cNVBSw7OeHS3QqC5FfLg20T6g=", zzast, i, 33);
    }

    public final void zza() throws IllegalAccessException, InvocationTargetException {
        if (zzh == null) {
            synchronized (zzi) {
                try {
                    if (zzh == null) {
                        zzh = (Long) this.zze.invoke((Object) null, (Object[]) null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        zzast zzast = this.zzd;
        synchronized (zzast) {
            zzast.zzT(zzh.longValue());
        }
    }
}
