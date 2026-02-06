package com.google.android.gms.internal.ads;

import java.net.URL;
import java.net.URLConnection;

public final /* synthetic */ class zzfrp implements zzfrq {
    public final /* synthetic */ URL zza;

    public /* synthetic */ zzfrp(URL url) {
        this.zza = url;
    }

    public final URLConnection zza() {
        return this.zza.openConnection();
    }
}
