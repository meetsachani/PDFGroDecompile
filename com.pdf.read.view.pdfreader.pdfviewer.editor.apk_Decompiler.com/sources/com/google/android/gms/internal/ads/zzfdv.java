package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Deque;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingDeque;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzfdv {
    private final Deque zza = new LinkedBlockingDeque();
    private final Callable zzb;
    private final zzgdy zzc;

    public zzfdv(Callable callable, zzgdy zzgdy) {
        this.zzb = callable;
        this.zzc = zzgdy;
    }

    @Nullable
    public final synchronized C5537OooOoOO zza() {
        zzc(1);
        return (C5537OooOoOO) this.zza.poll();
    }

    public final synchronized void zzb(C5537OooOoOO oooOoOO) {
        this.zza.addFirst(oooOoOO);
    }

    public final synchronized void zzc(int i) {
        Deque deque = this.zza;
        int size = i - deque.size();
        for (int i2 = 0; i2 < size; i2++) {
            deque.add(this.zzc.zzb(this.zzb));
        }
    }
}
