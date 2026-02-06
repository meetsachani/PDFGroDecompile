package androidx.datastore.preferences.protobuf;

import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o000oOoo.C1672HISPj7KHQ7;
import oOOO0O0O.o000oOoo.C1683OooOO0O;
import oOOO0O0O.o000oOoo.C1703OooOooo;
import oOOO0O0O.o000oOoo.C1731Oooooo0;
import oOOO0O0O.o000oOoo.C1734OyIbF7L6XB;
import oOOO0O0O.o000oOoo.C1740o000oOoO;
import oOOO0O0O.o000oOoo.C1745o00oO0O;

public abstract class OooO0O0 extends C1734OyIbF7L6XB {
    /* access modifiers changed from: private */
    public static final boolean HAS_UNSAFE_ARRAY_OPERATIONS = C1745o00oO0O.OooOO0o();
    public static final /* synthetic */ int Wja3o2vx62 = 0;
    private static final Logger logger = Logger.getLogger(OooO0O0.class.getName());
    public C1683OooOO0O HISPj7KHQ7;
    private boolean serializationDeterministic;

    public static int BsUTWEAMAI(int i, ByteString byteString) {
        return R7N8DF4OVS(byteString) + OooOOO(i);
    }

    public static int DxDJysLV5r(int i) {
        return OooOOO(i) + 1;
    }

    public static int OooO(int i) {
        return OooOOOo((i >> 31) ^ (i << 1));
    }

    public static int OooO00o(int i) {
        return OooOOO(i) + 8;
    }

    public static int OooO0O0(int i) {
        return OooOOO(i) + 4;
    }

    public static int OooO0OO(int i, C1740o000oOoO o000oooo, C1731Oooooo0 oooooo0) {
        return ((C1672HISPj7KHQ7) o000oooo).HISPj7KHQ7(oooooo0) + (OooOOO(i) * 2);
    }

    public static int OooO0Oo(int i, int i2) {
        return OooOOo((long) i2) + OooOOO(i);
    }

    public static int OooO0o(int i) {
        return OooOOO(i) + 4;
    }

    public static int OooO0o0(int i, long j) {
        return OooOOo(j) + OooOOO(i);
    }

    public static int OooO0oO(int i) {
        return OooOOO(i) + 8;
    }

    public static int OooO0oo(int i, int i2) {
        return OooO(i2) + OooOOO(i);
    }

    public static int OooOO0(int i, long j) {
        return OooOO0O(j) + OooOOO(i);
    }

    public static int OooOO0O(long j) {
        return OooOOo((j >> 63) ^ (j << 1));
    }

    public static int OooOO0o(int i, String str) {
        return OooOOO0(str) + OooOOO(i);
    }

    public static int OooOOO(int i) {
        return OooOOOo(i << 3);
    }

    public static int OooOOO0(String str) {
        int i;
        try {
            i = C0359OooOOo0.R7N8DF4OVS(str);
        } catch (Utf8$UnpairedSurrogateException unused) {
            i = str.getBytes(C1703OooOooo.HISPj7KHQ7).length;
        }
        return OooOOOo(i) + i;
    }

    public static int OooOOOO(int i, int i2) {
        return OooOOOo(i2) + OooOOO(i);
    }

    public static int OooOOOo(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int OooOOo(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static int OooOOo0(int i, long j) {
        return OooOOo(j) + OooOOO(i);
    }

    public static int OyIbF7L6XB(int i) {
        return OooOOO(i) + 4;
    }

    public static int R7N8DF4OVS(ByteString byteString) {
        int size = byteString.size();
        return OooOOOo(size) + size;
    }

    public static int SJowARcXwM(int i, int i2) {
        return OooOOo((long) i2) + OooOOO(i);
    }

    public static int cWbN6pumKk(int i) {
        return OooOOO(i) + 8;
    }

    public final void OooOOoo(String str, Utf8$UnpairedSurrogateException utf8$UnpairedSurrogateException) {
        logger.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", utf8$UnpairedSurrogateException);
        byte[] bytes = str.getBytes(C1703OooOooo.HISPj7KHQ7);
        try {
            Oooo0o(bytes.length);
            Wja3o2vx62(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException((Throwable) e);
        }
    }

    public abstract void OooOo(int i, byte[] bArr);

    public abstract int OooOo0();

    public final boolean OooOo00() {
        return this.serializationDeterministic;
    }

    public abstract void OooOo0O(byte b2);

    public abstract void OooOo0o(int i, boolean z);

    public abstract void OooOoO(ByteString byteString);

    public abstract void OooOoO0(int i, ByteString byteString);

    public abstract void OooOoOO(int i, int i2);

    public abstract void OooOoo(int i, long j);

    public abstract void OooOoo0(int i);

    public abstract void OooOooO(long j);

    public abstract void OooOooo(int i, int i2);

    public abstract void Oooo0(int i, String str);

    public abstract void Oooo000(int i);

    public abstract void Oooo00O(int i, C1740o000oOoO o000oooo, C1731Oooooo0 oooooo0);

    public abstract void Oooo00o(C1740o000oOoO o000oooo);

    public abstract void Oooo0O0(String str);

    public abstract void Oooo0OO(int i, int i2);

    public abstract void Oooo0o(int i);

    public abstract void Oooo0o0(int i, int i2);

    public abstract void Oooo0oO(int i, long j);

    public abstract void Oooo0oo(long j);
}
