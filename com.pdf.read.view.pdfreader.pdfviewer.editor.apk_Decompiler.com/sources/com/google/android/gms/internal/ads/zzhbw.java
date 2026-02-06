package com.google.android.gms.internal.ads;

public final class zzhbw extends RuntimeException {
    public zzhbw(zzhas zzhas) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final zzgzw zza() {
        return new zzgzw(getMessage());
    }
}
