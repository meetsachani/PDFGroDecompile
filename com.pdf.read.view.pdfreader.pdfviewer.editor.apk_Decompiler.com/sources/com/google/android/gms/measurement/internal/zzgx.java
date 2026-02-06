package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.ironsource.d9;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import okhttp3.HttpUrl;

public final class zzgx {
    protected static final AtomicReference zza = new AtomicReference();
    protected static final AtomicReference zzb = new AtomicReference();
    protected static final AtomicReference zzc = new AtomicReference();
    private final zzgw zzd;

    public zzgx(zzgw zzgw) {
        this.zzd = zzgw;
    }

    private static final String zzg(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        Preconditions.checkNotNull(strArr);
        Preconditions.checkNotNull(strArr2);
        Preconditions.checkNotNull(atomicReference);
        Preconditions.checkArgument(strArr.length == strArr2.length);
        for (int i = 0; i < strArr.length; i++) {
            if (Objects.equals(str, strArr[i])) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        str2 = strArr3[i];
                        if (str2 == null) {
                            str2 = strArr2[i] + "(" + strArr[i] + ")";
                            strArr3[i] = str2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    public final String zza(Object[] objArr) {
        if (objArr == null) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(d9.i.d);
        for (Bundle bundle : objArr) {
            String zzb2 = bundle instanceof Bundle ? zzb(bundle) : String.valueOf(bundle);
            if (zzb2 != null) {
                if (OooOO0O.length() != 1) {
                    OooOO0O.append(", ");
                }
                OooOO0O.append(zzb2);
            }
        }
        OooOO0O.append(d9.i.e);
        return OooOO0O.toString();
    }

    public final String zzb(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        if (!this.zzd.zza()) {
            return bundle.toString();
        }
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O("Bundle[{");
        for (String next : bundle.keySet()) {
            if (OooOO0O.length() != 8) {
                OooOO0O.append(", ");
            }
            OooOO0O.append(zze(next));
            OooOO0O.append(d9.i.f4696b);
            Object obj = bundle.get(next);
            OooOO0O.append(obj instanceof Bundle ? zza(new Object[]{obj}) : obj instanceof Object[] ? zza((Object[]) obj) : obj instanceof ArrayList ? zza(((ArrayList) obj).toArray()) : String.valueOf(obj));
        }
        OooOO0O.append("}]");
        return OooOO0O.toString();
    }

    public final String zzc(zzbh zzbh) {
        zzgw zzgw = this.zzd;
        if (!zzgw.zza()) {
            return zzbh.toString();
        }
        StringBuilder sb = new StringBuilder("origin=");
        sb.append(zzbh.zzc);
        sb.append(",name=");
        sb.append(zzd(zzbh.zza));
        sb.append(",params=");
        zzbf zzbf = zzbh.zzb;
        sb.append(zzbf == null ? null : !zzgw.zza() ? zzbf.toString() : zzb(zzbf.zzc()));
        return sb.toString();
    }

    public final String zzd(String str) {
        if (str == null) {
            return null;
        }
        return !this.zzd.zza() ? str : zzg(str, zzjy.zzc, zzjy.zza, zza);
    }

    public final String zze(String str) {
        if (str == null) {
            return null;
        }
        return !this.zzd.zza() ? str : zzg(str, zzjz.zzb, zzjz.zza, zzb);
    }

    public final String zzf(String str) {
        if (str == null) {
            return null;
        }
        return !this.zzd.zza() ? str : str.startsWith("_exp_") ? OooOOO0.OooO00o("experiment_id(", str, ")") : zzg(str, zzka.zzb, zzka.zza, zzc);
    }
}
