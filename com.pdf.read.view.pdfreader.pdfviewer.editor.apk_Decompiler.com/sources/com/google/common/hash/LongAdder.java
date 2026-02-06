package com.google.common.hash;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import oOOO0O0O.o0Oooo0o.C5451OooO0OO;

final class LongAdder extends Striped64 implements Serializable, C5451OooO0OO {
    private static final long serialVersionUID = 7249069246863182397L;

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.busy = 0;
        this.cells = null;
        this.base = objectInputStream.readLong();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeLong(sum());
    }

    public void add(long j) {
        int length;
        SJowARcXwM sJowARcXwM;
        SJowARcXwM[] sJowARcXwMArr = this.cells;
        if (sJowARcXwMArr == null) {
            long j2 = this.base;
            if (casBase(j2, j2 + j)) {
                return;
            }
        }
        int[] iArr = Striped64.threadHashCode.get();
        boolean z = true;
        if (!(iArr == null || sJowARcXwMArr == null || (length = sJowARcXwMArr.length) < 1 || (sJowARcXwM = sJowARcXwMArr[(length - 1) & iArr[0]]) == null)) {
            long j3 = sJowARcXwM.HISPj7KHQ7;
            z = sJowARcXwM.HISPj7KHQ7(j3, j3 + j);
            if (z) {
                return;
            }
        }
        retryUpdate(j, iArr, z);
    }

    public void decrement() {
        add(-1);
    }

    public double doubleValue() {
        return (double) sum();
    }

    public float floatValue() {
        return (float) sum();
    }

    public final long fn(long j, long j2) {
        return j + j2;
    }

    public void increment() {
        add(1);
    }

    public int intValue() {
        return (int) sum();
    }

    public long longValue() {
        return sum();
    }

    public void reset() {
        internalReset(0);
    }

    public long sum() {
        long j = this.base;
        SJowARcXwM[] sJowARcXwMArr = this.cells;
        if (sJowARcXwMArr != null) {
            for (SJowARcXwM sJowARcXwM : sJowARcXwMArr) {
                if (sJowARcXwM != null) {
                    j += sJowARcXwM.HISPj7KHQ7;
                }
            }
        }
        return j;
    }

    public long sumThenReset() {
        long j = this.base;
        SJowARcXwM[] sJowARcXwMArr = this.cells;
        this.base = 0;
        if (sJowARcXwMArr != null) {
            for (SJowARcXwM sJowARcXwM : sJowARcXwMArr) {
                if (sJowARcXwM != null) {
                    j += sJowARcXwM.HISPj7KHQ7;
                    sJowARcXwM.HISPj7KHQ7 = 0;
                }
            }
        }
        return j;
    }

    public String toString() {
        return Long.toString(sum());
    }
}
