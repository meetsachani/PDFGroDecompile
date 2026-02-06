package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;

public final /* synthetic */ class zzbnj implements Runnable {
    public final /* synthetic */ zzbnl zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzbnj(zzbnl zzbnl, String str) {
        this.zza = zzbnl;
        this.zzb = str;
    }

    public final void run() {
        this.zza.zza.loadData(this.zzb, "text/html", C.UTF8_NAME);
    }
}
