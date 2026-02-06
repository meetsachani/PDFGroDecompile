package com.google.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* renamed from: com.google.protobuf.OoooO  reason: case insensitive filesystem */
public final class C5716OoooO extends C5721OoooOOO {
    private static final long SMALL_ADDRESS_MASK = -1;

    public C5716OoooO(Unsafe unsafe) {
        super(unsafe);
    }

    private static int smallAddress(long j) {
        return (int) j;
    }

    public void copyMemory(long j, byte[] bArr, long j2, long j3) {
        throw new UnsupportedOperationException();
    }

    public boolean getBoolean(Object obj, long j) {
        return C5722OoooOOo.IS_BIG_ENDIAN ? C5722OoooOOo.getBooleanBigEndian(obj, j) : C5722OoooOOo.getBooleanLittleEndian(obj, j);
    }

    public byte getByte(Object obj, long j) {
        if (C5722OoooOOo.IS_BIG_ENDIAN) {
            return C5722OoooOOo.getByteBigEndian(obj, j);
        }
        return C5722OoooOOo.getByteLittleEndian(obj, j);
    }

    public double getDouble(Object obj, long j) {
        return Double.longBitsToDouble(getLong(obj, j));
    }

    public float getFloat(Object obj, long j) {
        return Float.intBitsToFloat(getInt(obj, j));
    }

    public int getInt(long j) {
        throw new UnsupportedOperationException();
    }

    public long getLong(long j) {
        throw new UnsupportedOperationException();
    }

    public Object getStaticObject(Field field) {
        try {
            return field.get((Object) null);
        } catch (IllegalAccessException unused) {
            return null;
        }
    }

    public void putBoolean(Object obj, long j, boolean z) {
        if (C5722OoooOOo.IS_BIG_ENDIAN) {
            C5722OoooOOo.putBooleanBigEndian(obj, j, z);
        } else {
            C5722OoooOOo.putBooleanLittleEndian(obj, j, z);
        }
    }

    public void putByte(Object obj, long j, byte b2) {
        if (C5722OoooOOo.IS_BIG_ENDIAN) {
            C5722OoooOOo.putByteBigEndian(obj, j, b2);
        } else {
            C5722OoooOOo.putByteLittleEndian(obj, j, b2);
        }
    }

    public void putDouble(Object obj, long j, double d) {
        putLong(obj, j, Double.doubleToLongBits(d));
    }

    public void putFloat(Object obj, long j, float f) {
        putInt(obj, j, Float.floatToIntBits(f));
    }

    public void putInt(long j, int i) {
        throw new UnsupportedOperationException();
    }

    public void putLong(long j, long j2) {
        throw new UnsupportedOperationException();
    }

    public boolean supportsUnsafeByteBufferOperations() {
        return false;
    }

    public void copyMemory(byte[] bArr, long j, long j2, long j3) {
        throw new UnsupportedOperationException();
    }

    public byte getByte(long j) {
        throw new UnsupportedOperationException();
    }

    public void putByte(long j, byte b2) {
        throw new UnsupportedOperationException();
    }
}
