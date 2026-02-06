package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

final class zzad implements Iterator {
    final /* synthetic */ zzae zza;
    private int zzb = 0;

    public zzad(zzae zzae) {
        this.zza = zzae;
    }

    public final boolean hasNext() {
        return this.zzb < this.zza.zzc();
    }

    public final /* bridge */ /* synthetic */ Object next() {
        zzae zzae = this.zza;
        if (this.zzb < zzae.zzc()) {
            int i = this.zzb;
            this.zzb = i + 1;
            return zzae.zze(i);
        }
        throw new NoSuchElementException(C2371HISPj7KHQ7.cWbN6pumKk(this.zzb, "Out of bounds index: "));
    }
}
