package androidx.compose.runtime;

import java.util.concurrent.atomic.AtomicInteger;

public final class AtomicInt extends AtomicInteger {
    public static final int $stable = 0;

    public AtomicInt(int i) {
        super(i);
    }

    public final int add(int i) {
        return addAndGet(i);
    }

    public final /* bridge */ byte byteValue() {
        return toByte();
    }

    public final /* bridge */ double doubleValue() {
        return toDouble();
    }

    public final /* bridge */ float floatValue() {
        return toFloat();
    }

    public final /* bridge */ int intValue() {
        return toInt();
    }

    public final /* bridge */ long longValue() {
        return toLong();
    }

    public final /* bridge */ short shortValue() {
        return toShort();
    }

    public byte toByte() {
        return (byte) intValue();
    }

    public char toChar() {
        return (char) intValue();
    }

    public /* bridge */ double toDouble() {
        return super.doubleValue();
    }

    public /* bridge */ float toFloat() {
        return super.floatValue();
    }

    public /* bridge */ int toInt() {
        return super.intValue();
    }

    public /* bridge */ long toLong() {
        return super.longValue();
    }

    public short toShort() {
        return (short) intValue();
    }
}
