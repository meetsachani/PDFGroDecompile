package oOOO0O0O.oOo00Oo0;

import java.lang.reflect.Field;

public final class o000OO0O {
    private final Field field;

    public o000OO0O(Field field2) {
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
