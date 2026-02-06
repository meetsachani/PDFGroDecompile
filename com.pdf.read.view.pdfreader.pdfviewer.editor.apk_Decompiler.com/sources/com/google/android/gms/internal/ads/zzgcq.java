package com.google.android.gms.internal.ads;

import java.util.Set;

final class zzgcq extends zzgco {
    private zzgcq() {
        throw null;
    }

    public final int zza(zzgcs zzgcs) {
        int i;
        synchronized (zzgcs) {
            i = zzgcs.remainingField - 1;
            zzgcs.remainingField = i;
        }
        return i;
    }

    public final void zzb(zzgcs zzgcs, Set set, Set set2) {
        synchronized (zzgcs) {
            try {
                if (zzgcs.seenExceptionsField == null) {
                    zzgcs.seenExceptionsField = set2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ zzgcq(zzgcr zzgcr) {
        super((zzgcr) null);
    }
}
