package oOOO0O0O.o000oOoo;

import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.DxDJysLV5r;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.SJowARcXwM;

/* renamed from: oOOO0O0O.o000oOoo.OooO0oo  reason: case insensitive filesystem */
public abstract class C1681OooO0oo {
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    private static final int DEFAULT_SIZE_LIMIT = Integer.MAX_VALUE;
    private static volatile int defaultRecursionLimit = 100;
    public SJowARcXwM DxDJysLV5r;
    public int HISPj7KHQ7;
    public final int Wja3o2vx62 = defaultRecursionLimit;
    public final int eyd3OXAZgV = Integer.MAX_VALUE;
    private boolean shouldDiscardUnknownFields = false;

    public static DxDJysLV5r R7N8DF4OVS(byte[] bArr, int i, int i2, boolean z) {
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(bArr, i, i2, z);
        try {
            dxDJysLV5r.SJowARcXwM(i2);
            return dxDJysLV5r;
        } catch (InvalidProtocolBufferException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int Wja3o2vx62(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long eyd3OXAZgV(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public abstract boolean BsUTWEAMAI();

    public abstract int DxDJysLV5r();

    public abstract void HISPj7KHQ7(int i);

    public abstract int OooO();

    public abstract ByteString OooO00o();

    public abstract double OooO0O0();

    public abstract int OooO0OO();

    public abstract int OooO0Oo();

    public abstract float OooO0o();

    public abstract long OooO0o0();

    public abstract int OooO0oO();

    public abstract long OooO0oo();

    public abstract long OooOO0();

    public abstract int OooOO0O();

    public abstract long OooOO0o();

    public abstract String OooOOO();

    public abstract String OooOOO0();

    public abstract int OooOOOO();

    public abstract int OooOOOo();

    public abstract boolean OooOOo(int i);

    public abstract long OooOOo0();

    public final void OooOOoo() {
        int OooOOOO;
        do {
            OooOOOO = OooOOOO();
            if (OooOOOO != 0) {
                int i = this.HISPj7KHQ7;
                if (i < this.Wja3o2vx62) {
                    this.HISPj7KHQ7 = i + 1;
                    this.HISPj7KHQ7--;
                } else {
                    throw InvalidProtocolBufferException.recursionLimitExceeded();
                }
            } else {
                return;
            }
        } while (OooOOo(OooOOOO));
    }

    public abstract boolean OyIbF7L6XB();

    public abstract int SJowARcXwM(int i);

    public abstract void cWbN6pumKk(int i);
}
