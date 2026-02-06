package androidx.test.internal.platform.reflect;

import java.lang.reflect.Field;

public class ReflectiveField<T> {
    private final String className;
    private final Class<?> clazz = null;
    private Field field;
    private final String fieldName;
    private boolean initialized = false;

    public ReflectiveField(String str, String str2) {
        this.className = str;
        this.fieldName = str2;
    }

    public final Object HISPj7KHQ7(Object obj) {
        try {
            Wja3o2vx62();
            return this.field.get(obj);
        } catch (ClassNotFoundException e) {
            throw new ReflectionException(e);
        } catch (NoSuchFieldException e2) {
            throw new ReflectionException(e2);
        } catch (IllegalAccessException e3) {
            throw new ReflectionException(e3);
        }
    }

    public final synchronized void Wja3o2vx62() {
        if (!this.initialized) {
            Class<?> cls = this.clazz;
            if (cls == null) {
                cls = Class.forName(this.className);
            }
            Field declaredField = cls.getDeclaredField(this.fieldName);
            this.field = declaredField;
            declaredField.setAccessible(true);
            this.initialized = true;
        }
    }
}
