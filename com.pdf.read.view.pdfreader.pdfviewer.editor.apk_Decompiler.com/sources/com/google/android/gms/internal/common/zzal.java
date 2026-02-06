package com.google.android.gms.internal.common;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzal {
    public static Object[] zza(Object[] objArr, int i) {
        int i2 = 0;
        while (i2 < i) {
            if (objArr[i2] != null) {
                i2++;
            } else {
                throw new NullPointerException(C2371HISPj7KHQ7.cWbN6pumKk(i2, "at index "));
            }
        }
        return objArr;
    }
}
