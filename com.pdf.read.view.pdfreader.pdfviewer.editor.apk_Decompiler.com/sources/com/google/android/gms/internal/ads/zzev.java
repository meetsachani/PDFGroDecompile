package com.google.android.gms.internal.ads;

import java.util.concurrent.ThreadFactory;

public final /* synthetic */ class zzev implements ThreadFactory {
    public final /* synthetic */ String zza;

    public /* synthetic */ zzev(String str) {
        this.zza = str;
    }

    public final Thread newThread(Runnable runnable) {
        String str = zzex.zza;
        return new Thread(runnable, this.zza);
    }
}
