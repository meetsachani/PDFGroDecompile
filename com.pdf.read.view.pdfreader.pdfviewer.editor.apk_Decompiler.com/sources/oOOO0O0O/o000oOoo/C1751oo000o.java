package oOOO0O0O.o000oOoo;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* renamed from: oOOO0O0O.o000oOoo.oo000o  reason: case insensitive filesystem */
public final class C1751oo000o extends C1746o00oO0o {
    public final byte BsUTWEAMAI(long j) {
        return this.HISPj7KHQ7.getByte(j);
    }

    public final boolean DxDJysLV5r(Object obj, long j) {
        return this.HISPj7KHQ7.getBoolean(obj, j);
    }

    public final long OooO00o(long j) {
        return this.HISPj7KHQ7.getLong(j);
    }

    public final void OooO0o(Object obj, long j, byte b2) {
        this.HISPj7KHQ7.putByte(obj, j, b2);
    }

    public final void OooO0o0(Object obj, long j, boolean z) {
        this.HISPj7KHQ7.putBoolean(obj, j, z);
    }

    public final void OooO0oO(Object obj, long j, double d) {
        this.HISPj7KHQ7.putDouble(obj, j, d);
    }

    public final void OooO0oo(Object obj, long j, float f) {
        this.HISPj7KHQ7.putFloat(obj, j, f);
    }

    public final boolean OooOO0o() {
        Class<Object> cls = Object.class;
        if (!super.OooOO0o()) {
            return false;
        }
        try {
            Class<?> cls2 = this.HISPj7KHQ7.getClass();
            Class cls3 = Long.TYPE;
            cls2.getMethod("getByte", new Class[]{cls, cls3});
            cls2.getMethod("putByte", new Class[]{cls, cls3, Byte.TYPE});
            cls2.getMethod("getBoolean", new Class[]{cls, cls3});
            cls2.getMethod("putBoolean", new Class[]{cls, cls3, Boolean.TYPE});
            cls2.getMethod("getFloat", new Class[]{cls, cls3});
            cls2.getMethod("putFloat", new Class[]{cls, cls3, Float.TYPE});
            cls2.getMethod("getDouble", new Class[]{cls, cls3});
            cls2.getMethod("putDouble", new Class[]{cls, cls3, Double.TYPE});
            return true;
        } catch (Throwable th) {
            C1745o00oO0O.HISPj7KHQ7(th);
            return false;
        }
    }

    public final boolean OooOOO0() {
        Class<Object> cls = Object.class;
        Unsafe unsafe = this.HISPj7KHQ7;
        if (unsafe != null) {
            try {
                Class<?> cls2 = unsafe.getClass();
                cls2.getMethod("objectFieldOffset", new Class[]{Field.class});
                Class cls3 = Long.TYPE;
                cls2.getMethod("getLong", new Class[]{cls, cls3});
                if (C1745o00oO0O.R7N8DF4OVS() != null) {
                    try {
                        Class<?> cls4 = this.HISPj7KHQ7.getClass();
                        cls4.getMethod("getByte", new Class[]{cls3});
                        cls4.getMethod("putByte", new Class[]{cls3, Byte.TYPE});
                        cls4.getMethod("getInt", new Class[]{cls3});
                        cls4.getMethod("putInt", new Class[]{cls3, Integer.TYPE});
                        cls4.getMethod("getLong", new Class[]{cls3});
                        cls4.getMethod("putLong", new Class[]{cls3, cls3});
                        cls4.getMethod("copyMemory", new Class[]{cls3, cls3, cls3});
                        cls4.getMethod("copyMemory", new Class[]{cls, cls3, cls, cls3, cls3});
                        return true;
                    } catch (Throwable th) {
                        C1745o00oO0O.HISPj7KHQ7(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                C1745o00oO0O.HISPj7KHQ7(th2);
            }
        }
        return false;
    }

    public final byte R7N8DF4OVS(Object obj, long j) {
        return this.HISPj7KHQ7.getByte(obj, j);
    }

    public final float SJowARcXwM(Object obj, long j) {
        return this.HISPj7KHQ7.getFloat(obj, j);
    }

    public final double cWbN6pumKk(Object obj, long j) {
        return this.HISPj7KHQ7.getDouble(obj, j);
    }

    public final void eyd3OXAZgV(long j, byte[] bArr, long j2, long j3) {
        this.HISPj7KHQ7.copyMemory((Object) null, j, bArr, C1745o00oO0O.HISPj7KHQ7 + j2, j3);
    }
}
