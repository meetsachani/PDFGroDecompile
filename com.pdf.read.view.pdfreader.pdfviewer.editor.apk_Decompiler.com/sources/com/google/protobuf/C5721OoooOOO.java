package com.google.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* renamed from: com.google.protobuf.OoooOOO  reason: case insensitive filesystem */
public abstract class C5721OoooOOO {
    Unsafe unsafe;

    public C5721OoooOOO(Unsafe unsafe2) {
        this.unsafe = unsafe2;
    }

    public final int arrayBaseOffset(Class<?> cls) {
        return this.unsafe.arrayBaseOffset(cls);
    }

    public final int arrayIndexScale(Class<?> cls) {
        return this.unsafe.arrayIndexScale(cls);
    }

    public abstract void copyMemory(long j, byte[] bArr, long j2, long j3);

    public abstract void copyMemory(byte[] bArr, long j, long j2, long j3);

    public abstract boolean getBoolean(Object obj, long j);

    public abstract byte getByte(long j);

    public abstract byte getByte(Object obj, long j);

    public abstract double getDouble(Object obj, long j);

    public abstract float getFloat(Object obj, long j);

    public abstract int getInt(long j);

    public final int getInt(Object obj, long j) {
        return this.unsafe.getInt(obj, j);
    }

    public abstract long getLong(long j);

    public final long getLong(Object obj, long j) {
        return this.unsafe.getLong(obj, j);
    }

    public final Object getObject(Object obj, long j) {
        return this.unsafe.getObject(obj, j);
    }

    public abstract Object getStaticObject(Field field);

    public final long objectFieldOffset(Field field) {
        return this.unsafe.objectFieldOffset(field);
    }

    public abstract void putBoolean(Object obj, long j, boolean z);

    public abstract void putByte(long j, byte b2);

    public abstract void putByte(Object obj, long j, byte b2);

    public abstract void putDouble(Object obj, long j, double d);

    public abstract void putFloat(Object obj, long j, float f);

    public abstract void putInt(long j, int i);

    public final void putInt(Object obj, long j, int i) {
        this.unsafe.putInt(obj, j, i);
    }

    public abstract void putLong(long j, long j2);

    public final void putLong(Object obj, long j, long j2) {
        this.unsafe.putLong(obj, j, j2);
    }

    public final void putObject(Object obj, long j, Object obj2) {
        this.unsafe.putObject(obj, j, obj2);
    }

    public boolean supportsUnsafeArrayOperations() {
        Class<Class> cls = Class.class;
        Class<Object> cls2 = Object.class;
        Unsafe unsafe2 = this.unsafe;
        if (unsafe2 == null) {
            return false;
        }
        try {
            Class<?> cls3 = unsafe2.getClass();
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
            C5722OoooOOo.logMissingMethod(th);
            return false;
        }
    }

    public boolean supportsUnsafeByteBufferOperations() {
        Unsafe unsafe2 = this.unsafe;
        if (unsafe2 == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe2.getClass();
            cls.getMethod("objectFieldOffset", new Class[]{Field.class});
            cls.getMethod("getLong", new Class[]{Object.class, Long.TYPE});
            return C5722OoooOOo.bufferAddressField() != null;
        } catch (Throwable th) {
            C5722OoooOOo.logMissingMethod(th);
            return false;
        }
    }
}
