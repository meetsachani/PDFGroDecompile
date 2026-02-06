package com.google.android.gms.internal.ads;

import com.ironsource.d9;
import java.util.Iterator;
import oOOO0O0O.o000ooo0.OooOOO0;

final class zzgat extends zzfyv {
    final transient Object zza;

    public zzgat(Object obj) {
        obj.getClass();
        this.zza = obj;
    }

    public final boolean contains(Object obj) {
        return this.zza.equals(obj);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final /* synthetic */ Iterator iterator() {
        return new zzfyz(this.zza);
    }

    public final int size() {
        return 1;
    }

    public final String toString() {
        return OooOOO0.OooO00o(d9.i.d, this.zza.toString(), d9.i.e);
    }

    public final int zza(Object[] objArr, int i) {
        objArr[i] = this.zza;
        return i + 1;
    }

    public final zzfyq zzd() {
        return zzfyq.zzo(this.zza);
    }

    public final zzgaw zze() {
        return new zzfyz(this.zza);
    }

    public final boolean zzf() {
        return false;
    }
}
