package com.google.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

public final class o000oOoO extends C5721OoooOOO {
    public o000oOoO(Unsafe unsafe) {
        super(unsafe);
    }

    public void copyMemory(long j, byte[] bArr, long j2, long j3) {
        this.unsafe.copyMemory((Object) null, j, bArr, C5722OoooOOo.BYTE_ARRAY_BASE_OFFSET + j2, j3);
    }

    public boolean getBoolean(Object obj, long j) {
        return this.unsafe.getBoolean(obj, j);
    }

    public byte getByte(Object obj, long j) {
        return this.unsafe.getByte(obj, j);
    }

    public double getDouble(Object obj, long j) {
        return this.unsafe.getDouble(obj, j);
    }

    public float getFloat(Object obj, long j) {
        return this.unsafe.getFloat(obj, j);
    }

    public int getInt(long j) {
        return this.unsafe.getInt(j);
    }

    public long getLong(long j) {
        return this.unsafe.getLong(j);
    }

    public Object getStaticObject(Field field) {
        return getObject(this.unsafe.staticFieldBase(field), this.unsafe.staticFieldOffset(field));
    }

    public void putBoolean(Object obj, long j, boolean z) {
        this.unsafe.putBoolean(obj, j, z);
    }

    public void putByte(Object obj, long j, byte b2) {
        this.unsafe.putByte(obj, j, b2);
    }

    public void putDouble(Object obj, long j, double d) {
        this.unsafe.putDouble(obj, j, d);
    }

    public void putFloat(Object obj, long j, float f) {
        this.unsafe.putFloat(obj, j, f);
    }

    public void putInt(long j, int i) {
        this.unsafe.putInt(j, i);
    }

    public void putLong(long j, long j2) {
        this.unsafe.putLong(j, j2);
    }

    public boolean supportsUnsafeArrayOperations() {
        Class<Object> cls = Object.class;
        if (!super.supportsUnsafeArrayOperations()) {
            return false;
        }
        try {
            Class<?> cls2 = this.unsafe.getClass();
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
            C5722OoooOOo.logMissingMethod(th);
            return false;
        }
    }

    public boolean supportsUnsafeByteBufferOperations() {
        Class<Object> cls = Object.class;
        if (!super.supportsUnsafeByteBufferOperations()) {
            return false;
        }
        try {
            Class<?> cls2 = this.unsafe.getClass();
            Class cls3 = Long.TYPE;
            cls2.getMethod("getByte", new Class[]{cls3});
            cls2.getMethod("putByte", new Class[]{cls3, Byte.TYPE});
            cls2.getMethod("getInt", new Class[]{cls3});
            cls2.getMethod("putInt", new Class[]{cls3, Integer.TYPE});
            cls2.getMethod("getLong", new Class[]{cls3});
            cls2.getMethod("putLong", new Class[]{cls3, cls3});
            cls2.getMethod("copyMemory", new Class[]{cls3, cls3, cls3});
            cls2.getMethod("copyMemory", new Class[]{cls, cls3, cls, cls3, cls3});
            return true;
        } catch (Throwable th) {
            C5722OoooOOo.logMissingMethod(th);
            return false;
        }
    }

    public void copyMemory(byte[] bArr, long j, long j2, long j3) {
        this.unsafe.copyMemory(bArr, C5722OoooOOo.BYTE_ARRAY_BASE_OFFSET + j, (Object) null, j2, j3);
    }

    public byte getByte(long j) {
        return this.unsafe.getByte(j);
    }

    public void putByte(long j, byte b2) {
        this.unsafe.putByte(j, b2);
    }
}
