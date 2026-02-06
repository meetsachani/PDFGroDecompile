package com.google.android.gms.internal.measurement;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o00oO0o.C3038OoooO;

public final class zzaf implements zzap {
    private final boolean zza;

    public zzaf(Boolean bool) {
        this.zza = bool == null ? false : bool.booleanValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzaf) && this.zza == ((zzaf) obj).zza;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.zza).hashCode();
    }

    public final String toString() {
        return String.valueOf(this.zza);
    }

    public final zzap zzcz(String str, zzg zzg, List list) {
        if (InAppPurchaseConstants.METHOD_TO_STRING.equals(str)) {
            return new zzat(Boolean.toString(this.zza));
        }
        throw new IllegalArgumentException(C3038OoooO.OooO0o(Boolean.toString(this.zza), ".", str, " is not a function."));
    }

    public final zzap zzd() {
        return new zzaf(Boolean.valueOf(this.zza));
    }

    public final Boolean zzg() {
        return Boolean.valueOf(this.zza);
    }

    public final Double zzh() {
        return Double.valueOf(true != this.zza ? 0.0d : 1.0d);
    }

    public final String zzi() {
        return Boolean.toString(this.zza);
    }

    public final Iterator zzl() {
        return null;
    }
}
