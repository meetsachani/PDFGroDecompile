package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final /* synthetic */ class zzdws implements zzgcu {
    public final C5537OooOoOO zza(Object obj) {
        Throwable th = (ExecutionException) obj;
        if (th.getCause() != null) {
            th = th.getCause();
        }
        return zzgdn.zzg(th);
    }
}
