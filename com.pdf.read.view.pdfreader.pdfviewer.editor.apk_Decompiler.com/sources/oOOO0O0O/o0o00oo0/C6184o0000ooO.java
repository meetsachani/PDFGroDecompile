package oOOO0O0O.o0o00oo0;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* renamed from: oOOO0O0O.o0o00oo0.o0000ooO  reason: case insensitive filesystem */
public final class C6184o0000ooO implements PrivilegedExceptionAction {
    public Unsafe run() throws Exception {
        Class<Unsafe> cls = Unsafe.class;
        for (Field field : cls.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get((Object) null);
            if (cls.isInstance(obj)) {
                return cls.cast(obj);
            }
        }
        return null;
    }
}
