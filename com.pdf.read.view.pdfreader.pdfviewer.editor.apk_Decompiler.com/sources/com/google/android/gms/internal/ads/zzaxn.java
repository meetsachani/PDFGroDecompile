package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

public final class zzaxn extends zzayk {
    private static volatile Long zzh;
    private static final Object zzi = new Object();

    public zzaxn(zzawx zzawx, String str, String str2, zzast zzast, int i, int i2) {
        super(zzawx, "n8+dbEkb8sSSkj8RrAZPAIBpRkB5kUln+00UVnn84X80gYgRIiK8WSxHPJEqxXHc", "yKnJQpgvAxtK/oRpf77IDthT8ZJJ6VXKsBNJ0lMvjYQ=", zzast, i, 44);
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
            zzast.zzo(zzh.longValue());
        }
    }
}
