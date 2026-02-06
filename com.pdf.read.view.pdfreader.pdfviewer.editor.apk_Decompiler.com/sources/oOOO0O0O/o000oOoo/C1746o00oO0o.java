package oOOO0O0O.o000oOoo;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* renamed from: oOOO0O0O.o000oOoo.o00oO0o  reason: case insensitive filesystem */
public abstract class C1746o00oO0o {
    public final Unsafe HISPj7KHQ7;

    public C1746o00oO0o(Unsafe unsafe) {
        this.HISPj7KHQ7 = unsafe;
    }

    public abstract byte BsUTWEAMAI(long j);

    public abstract boolean DxDJysLV5r(Object obj, long j);

    public final int HISPj7KHQ7(Class cls) {
        return this.HISPj7KHQ7.arrayBaseOffset(cls);
    }

    public final void OooO(Object obj, long j, int i) {
        this.HISPj7KHQ7.putInt(obj, j, i);
    }

    public abstract long OooO00o(long j);

    public final long OooO0O0(Object obj, long j) {
        return this.HISPj7KHQ7.getLong(obj, j);
    }

    public final Object OooO0OO(Object obj, long j) {
        return this.HISPj7KHQ7.getObject(obj, j);
    }

    public final long OooO0Oo(Field field) {
        return this.HISPj7KHQ7.objectFieldOffset(field);
    }

    public abstract void OooO0o(Object obj, long j, byte b2);

    public abstract void OooO0o0(Object obj, long j, boolean z);

    public abstract void OooO0oO(Object obj, long j, double d);

    public abstract void OooO0oo(Object obj, long j, float f);

    public final void OooOO0(Object obj, long j, long j2) {
        this.HISPj7KHQ7.putLong(obj, j, j2);
    }

    public final void OooOO0O(Object obj, long j, Object obj2) {
        this.HISPj7KHQ7.putObject(obj, j, obj2);
    }

    public boolean OooOO0o() {
        Class<Class> cls = Class.class;
        Class<Object> cls2 = Object.class;
        Unsafe unsafe = this.HISPj7KHQ7;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls3 = unsafe.getClass();
            cls3.getMethod("objectFieldOffset", new Class[]{Field.class});
            cls3.getMethod("arrayBaseOffset", new Class[]{cls});
            cls3.getMethod("arrayIndexScale", new Class[]{cls});
            Class cls4 = Long.TYPE;
            cls3.getMethod("getInt", new Class[]{cls2, cls4});
            cls3.getMethod("putInt", new Class[]{cls2, cls4, Integer.TYPE});
            cls3.getMethod("getLong", new Class[]{cls2, cls4});
            cls3.getMethod("putLong", new Class[]{cls2, cls4, cls4});
            cls3.getMethod("getObject", new Class[]{cls2, cls4});
            cls3.getMethod("putObject", new Class[]{cls2, cls4, cls2});
            return true;
        } catch (Throwable th) {
            C1745o00oO0O.HISPj7KHQ7(th);
            return false;
        }
    }

    public abstract boolean OooOOO0();

    public final int OyIbF7L6XB(Object obj, long j) {
        return this.HISPj7KHQ7.getInt(obj, j);
    }

    public abstract byte R7N8DF4OVS(Object obj, long j);

    public abstract float SJowARcXwM(Object obj, long j);

    public final int Wja3o2vx62(Class cls) {
        return this.HISPj7KHQ7.arrayIndexScale(cls);
    }

    public abstract double cWbN6pumKk(Object obj, long j);

    public abstract void eyd3OXAZgV(long j, byte[] bArr, long j2, long j3);
}
