package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.function.Consumer;

public final /* synthetic */ class zzftk implements Consumer {
    public final /* synthetic */ Bundle zza;

    public /* synthetic */ zzftk(Bundle bundle) {
        this.zza = bundle;
    }

    public final void accept(Object obj) {
        int i = zzftw.zzb;
        this.zza.putString(RemoteConfigConstants.RequestFieldKey.APP_ID, (String) obj);
    }
}
