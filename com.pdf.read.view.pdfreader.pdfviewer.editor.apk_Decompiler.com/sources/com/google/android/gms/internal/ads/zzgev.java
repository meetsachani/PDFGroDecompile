package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.OutputStream;

public final class zzgev {
    private final OutputStream zza;

    private zzgev(OutputStream outputStream) {
        this.zza = outputStream;
    }

    public static zzgev zzb(OutputStream outputStream) {
        return new zzgev(outputStream);
    }

    public final void zza(zzgun zzgun) throws IOException {
        try {
            zzgun.zzaU(this.zza);
        } finally {
            this.zza.close();
        }
    }
}
