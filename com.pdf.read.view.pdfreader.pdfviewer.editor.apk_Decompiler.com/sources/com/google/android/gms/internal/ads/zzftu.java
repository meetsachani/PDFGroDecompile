package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.function.Consumer;

public final /* synthetic */ class zzftu implements Consumer {
    public final /* synthetic */ Bundle zza;

    public /* synthetic */ zzftu(Bundle bundle) {
        this.zza = bundle;
    }

    public final void accept(Object obj) {
        int i = zzftw.zzb;
        this.zza.putString("adFieldEnifd", (String) obj);
    }
}
