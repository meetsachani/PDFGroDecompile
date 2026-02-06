package com.google.android.gms.internal.play_billing;

import com.ironsource.d9;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;

final class zzaj {
    private final Object zza;
    private final Object zzb;
    private final Object zzc;

    public zzaj(Object obj, Object obj2, Object obj3) {
        this.zza = obj;
        this.zzb = obj2;
        this.zzc = obj3;
    }

    public final IllegalArgumentException zza() {
        Object obj = this.zzc;
        Object obj2 = this.zzb;
        Object obj3 = this.zza;
        String valueOf = String.valueOf(obj3);
        String valueOf2 = String.valueOf(obj2);
        return new IllegalArgumentException(C0810OooO0o.OooOO0O(OooOOO0.OooO0oo("Multiple entries with same key: ", valueOf, d9.i.f4696b, valueOf2, " and "), String.valueOf(obj3), d9.i.f4696b, String.valueOf(obj)));
    }
}
