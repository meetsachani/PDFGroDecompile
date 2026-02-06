package oOOO0O0O.o0OoooOO;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* renamed from: oOOO0O0O.o0OoooOO.OooO00o  reason: case insensitive filesystem */
public final class C5480OooO00o implements PrivilegedExceptionAction {
    public static Unsafe HISPj7KHQ7() {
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

    public final /* bridge */ /* synthetic */ Object run() {
        return HISPj7KHQ7();
    }
}
