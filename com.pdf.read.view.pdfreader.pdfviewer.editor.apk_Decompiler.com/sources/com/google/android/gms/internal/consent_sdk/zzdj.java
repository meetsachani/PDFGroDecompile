package com.google.android.gms.internal.consent_sdk;

import com.ironsource.d9;
import java.util.Iterator;
import oOOO0O0O.o000ooo0.OooOOO0;

final class zzdj extends zzdf {
    final transient Object zza;

    public zzdj(Object obj) {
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
        return new zzdg(this.zza);
    }

    public final int size() {
        return 1;
    }

    public final String toString() {
        return OooOOO0.OooO00o(d9.i.d, this.zza.toString(), d9.i.e);
    }

    public final int zza(Object[] objArr, int i) {
        objArr[0] = this.zza;
        return 1;
    }

    public final zzdk zzd() {
        return new zzdg(this.zza);
    }
}
