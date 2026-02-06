package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;

public final /* synthetic */ class zzbyl {
    public static /* synthetic */ boolean zza(AtomicReference atomicReference, Object obj, Object obj2) {
        while (!atomicReference.compareAndSet((Object) null, obj2)) {
            if (atomicReference.get() != null && atomicReference.get() != null) {
                return false;
            }
        }
        return true;
    }
}
