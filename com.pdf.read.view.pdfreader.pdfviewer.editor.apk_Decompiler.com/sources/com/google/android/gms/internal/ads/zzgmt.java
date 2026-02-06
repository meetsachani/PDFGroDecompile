package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public abstract class zzgmt {
    private final zzgxe zza;
    private final Class zzb;

    public /* synthetic */ zzgmt(zzgxe zzgxe, Class cls, zzgms zzgms) {
        this.zza = zzgxe;
        this.zzb = cls;
    }

    public static zzgmt zzb(zzgmr zzgmr, zzgxe zzgxe, Class cls) {
        return new zzgmq(zzgxe, cls, zzgmr);
    }

    public abstract zzgez zza(zzgpb zzgpb, zzgfn zzgfn) throws GeneralSecurityException;

    public final zzgxe zzc() {
        return this.zza;
    }

    public final Class zzd() {
        return this.zzb;
    }
}
