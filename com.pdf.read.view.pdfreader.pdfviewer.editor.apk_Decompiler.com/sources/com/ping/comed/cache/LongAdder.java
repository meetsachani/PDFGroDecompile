package com.ping.comed.cache;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import oOOO0O0O.oO00OOOo.C7308OooOoO0;
import oOOO0O0O.oO00OOOo.C7310OooOoo;

final class LongAdder extends Striped64 implements C7308OooOoO0, Serializable {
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
        OooO00o oooO00o;
        OooO00o[] oooO00oArr = this.cells;
        if (oooO00oArr == null) {
            long j2 = this.base;
            if (casBase(j2, j2 + j)) {
                return;
            }
        }
        C7310OooOoo oooOoo = (C7310OooOoo) Striped64.threadHashCode.get();
        int i = oooOoo.HISPj7KHQ7;
        boolean z = true;
        if (!(oooO00oArr == null || (length = oooO00oArr.length) < 1 || (oooO00o = oooO00oArr[i & (length - 1)]) == null)) {
            long j3 = oooO00o.HISPj7KHQ7;
            z = oooO00o.HISPj7KHQ7(j3, j3 + j);
            if (z) {
                return;
            }
        }
        retryUpdate(j, oooOoo, z);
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
        OooO00o[] oooO00oArr = this.cells;
        if (oooO00oArr != null) {
            for (OooO00o oooO00o : oooO00oArr) {
                if (oooO00o != null) {
                    j += oooO00o.HISPj7KHQ7;
                }
            }
        }
        return j;
    }

    public long sumThenReset() {
        long j = this.base;
        OooO00o[] oooO00oArr = this.cells;
        this.base = 0;
        if (oooO00oArr != null) {
            for (OooO00o oooO00o : oooO00oArr) {
                if (oooO00o != null) {
                    j += oooO00o.HISPj7KHQ7;
                    oooO00o.HISPj7KHQ7 = 0;
                }
            }
        }
        return j;
    }

    public String toString() {
        return Long.toString(sum());
    }
}
