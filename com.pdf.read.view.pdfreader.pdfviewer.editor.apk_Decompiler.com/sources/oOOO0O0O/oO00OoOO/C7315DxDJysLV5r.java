package oOOO0O0O.oO00OOoO;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* renamed from: oOOO0O0O.oO00OOoO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C7315DxDJysLV5r implements PrivilegedExceptionAction {
    public static Unsafe HISPj7KHQ7() {
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get((Object) null);
            if (Unsafe.class.isInstance(obj)) {
                return Unsafe.class.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }

    public final /* bridge */ /* synthetic */ Object run() {
        return HISPj7KHQ7();
    }
}
