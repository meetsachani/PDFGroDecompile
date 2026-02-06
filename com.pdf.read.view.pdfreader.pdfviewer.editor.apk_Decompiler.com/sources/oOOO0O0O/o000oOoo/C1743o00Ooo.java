package oOOO0O0O.o000oOoo;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* renamed from: oOOO0O0O.o000oOoo.o00Ooo  reason: case insensitive filesystem */
public final class C1743o00Ooo implements PrivilegedExceptionAction {
    public static Unsafe HISPj7KHQ7() {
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

    public final /* bridge */ /* synthetic */ Object run() {
        return HISPj7KHQ7();
    }
}
