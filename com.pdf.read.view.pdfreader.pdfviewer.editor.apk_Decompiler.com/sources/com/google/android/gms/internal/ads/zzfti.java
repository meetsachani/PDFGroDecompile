package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.function.Consumer;

public final /* synthetic */ class zzfti implements Consumer {
    public final /* synthetic */ Bundle zza;

    public /* synthetic */ zzfti(Bundle bundle) {
        this.zza = bundle;
    }

    public final void accept(Object obj) {
        int i = zzftw.zzb;
        this.zza.putString("deeplinkUrl", (String) obj);
    }
}
