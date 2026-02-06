package com.google.android.gms.internal.ads;

import oOOO0O0O.o000ooo0.OooOOO0;

final class zzfxn {
    public static int zza(int i, String str) {
        if (i >= 0) {
            return i;
        }
        throw new IllegalArgumentException(OooOOO0.OyIbF7L6XB(str, " cannot be negative but was: ", i));
    }

    public static void zzb(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
        } else if (obj2 == null) {
            throw new NullPointerException(OooOOO0.OooO00o("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
