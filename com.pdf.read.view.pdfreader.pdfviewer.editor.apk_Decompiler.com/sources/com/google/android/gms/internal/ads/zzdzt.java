package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final /* synthetic */ class zzdzt implements zzgcu {
    public /* synthetic */ zzdzt(zzeab zzeab) {
    }

    public final C5537OooOoOO zza(Object obj) {
        ParcelFileDescriptor[] createPipe = ParcelFileDescriptor.createPipe();
        ParcelFileDescriptor parcelFileDescriptor = createPipe[0];
        zzcaf.zza.execute(new zzfdw((InputStream) obj, createPipe[1]));
        return zzgdn.zzh(parcelFileDescriptor);
    }
}
