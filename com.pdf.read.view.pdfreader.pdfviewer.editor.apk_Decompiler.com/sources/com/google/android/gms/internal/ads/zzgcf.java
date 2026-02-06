package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgcc;
import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

public final /* synthetic */ class zzgcf implements PrivilegedExceptionAction {
    public final Object run() {
        int i = zzgcc.zzd.zzg;
        Class<Unsafe> cls = Unsafe.class;
        for (Field field : cls.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get((Object) null);
            if (cls.isInstance(obj)) {
                return cls.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }
}
