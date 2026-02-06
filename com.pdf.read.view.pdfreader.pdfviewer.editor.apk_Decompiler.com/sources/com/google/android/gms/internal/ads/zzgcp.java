package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

final class zzgcp extends zzgco {
    private static final AtomicReferenceFieldUpdater zza;
    private static final AtomicIntegerFieldUpdater zzb;

    static {
        Class<zzgcs> cls = zzgcs.class;
        zza = AtomicReferenceFieldUpdater.newUpdater(cls, Set.class, "seenExceptionsField");
        zzb = AtomicIntegerFieldUpdater.newUpdater(cls, "remainingField");
    }

    private zzgcp() {
        throw null;
    }

    public final int zza(zzgcs zzgcs) {
        return zzb.decrementAndGet(zzgcs);
    }

    public final void zzb(zzgcs zzgcs, Set set, Set set2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = zza;
        while (!atomicReferenceFieldUpdater.compareAndSet(zzgcs, (Object) null, set2)) {
            if (atomicReferenceFieldUpdater.get(zzgcs) != null && atomicReferenceFieldUpdater.get(zzgcs) != null) {
                return;
            }
        }
    }

    public /* synthetic */ zzgcp(zzgcr zzgcr) {
        super((zzgcr) null);
    }
}
