package com.google.android.gms.internal.ads;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

final class zzgnb extends zzgfm {
    private final String zza;
    private final zzgvf zzb;

    public /* synthetic */ zzgnb(String str, zzgvf zzgvf, zzgnc zzgnc) {
        this.zza = str;
        this.zzb = zzgvf;
    }

    public final String toString() {
        String str = this.zza;
        int ordinal = this.zzb.ordinal();
        return C2371HISPj7KHQ7.OooO00o("(typeUrl=", str, ", outputPrefixType=", ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? "UNKNOWN" : "CRUNCHY" : "RAW" : "LEGACY" : "TINK", ")");
    }

    public final boolean zza() {
        return this.zzb != zzgvf.RAW;
    }
}
