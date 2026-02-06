package com.google.android.gms.internal.ads;

import java.util.concurrent.ThreadFactory;

public final /* synthetic */ class zzew implements ThreadFactory {
    public final /* synthetic */ String zza = "ExoPlayer:AudioTrackReleaseThread";

    public /* synthetic */ zzew(String str) {
    }

    public final Thread newThread(Runnable runnable) {
        String str = zzex.zza;
        return new Thread(runnable, this.zza);
    }
}
