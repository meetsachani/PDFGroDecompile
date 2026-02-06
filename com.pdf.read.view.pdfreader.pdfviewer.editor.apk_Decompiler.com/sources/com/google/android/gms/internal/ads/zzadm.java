package com.google.android.gms.internal.ads;

import java.lang.reflect.Constructor;

public final /* synthetic */ class zzadm implements zzado {
    public final Constructor zza() {
        int i = zzadq.zza;
        if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", (Class[]) null).invoke((Object) null, (Object[]) null))) {
            return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(zzadv.class).getConstructor(new Class[]{Integer.TYPE});
        }
        return null;
    }
}
