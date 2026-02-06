package oOOO0O0O.o0Ooo;

import java.lang.reflect.Field;

/* renamed from: oOOO0O0O.o0Ooo.o000o00O  reason: case insensitive filesystem */
public final class C5265o000o00O {
    private final Field field;

    public C5265o000o00O(Field field2) {
        this.field = field2;
        field2.setAccessible(true);
    }

    public final void HISPj7KHQ7(int i, Object obj) {
        try {
            this.field.set(obj, Integer.valueOf(i));
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        }
    }

    public final void Wja3o2vx62(Object obj, Object obj2) {
        try {
            this.field.set(obj, obj2);
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        }
    }
}
