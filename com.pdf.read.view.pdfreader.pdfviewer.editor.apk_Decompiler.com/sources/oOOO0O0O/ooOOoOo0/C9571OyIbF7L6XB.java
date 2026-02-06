package oOOO0O0O.oOOoOOO0;

import java.io.OutputStream;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00Ooo0.C7390Wja3o2vx62;

/* renamed from: oOOO0O0O.oOOoOOO0.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C9571OyIbF7L6XB extends C9561OooO0OO {
    private static final int HIGH = 256;
    private static final int LOW = -100;
    private static final C9571OyIbF7L6XB[] STATIC = new C9571OyIbF7L6XB[357];
    public static final C9571OyIbF7L6XB o0000OO = Oooo00O(3);
    public static final C9571OyIbF7L6XB o0000OO0 = Oooo00O(0);
    public static final C9571OyIbF7L6XB o0000OOO = new C9571OyIbF7L6XB(Long.MAX_VALUE, false);
    public static final C9571OyIbF7L6XB o0000OOo = new C9571OyIbF7L6XB(Long.MIN_VALUE, false);
    private final boolean isValid;
    private final long value;

    static {
        Oooo00O(1);
        Oooo00O(2);
    }

    public C9571OyIbF7L6XB(long j, boolean z) {
        this.value = j;
        this.isValid = z;
    }

    public static C9571OyIbF7L6XB Oooo00O(long j) {
        if (-100 > j || j > 256) {
            return new C9571OyIbF7L6XB(j, true);
        }
        int i = ((int) j) + 100;
        C9571OyIbF7L6XB[] oyIbF7L6XBArr = STATIC;
        if (oyIbF7L6XBArr[i] == null) {
            oyIbF7L6XBArr[i] = new C9571OyIbF7L6XB(j, true);
        }
        return oyIbF7L6XBArr[i];
    }

    public final Object OooO0O0(C9568OooOO0O oooOO0O) {
        ((C7390Wja3o2vx62) oooOO0O).OooOoOO(this);
        return null;
    }

    public final float OooOOOo() {
        return (float) this.value;
    }

    public final int OooOoOO() {
        return (int) this.value;
    }

    public final long Oooo000() {
        return this.value;
    }

    public final boolean Oooo0o0() {
        return this.isValid;
    }

    public final void OoooO00(OutputStream outputStream) {
        outputStream.write(String.valueOf(this.value).getBytes("ISO-8859-1"));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C9571OyIbF7L6XB) && ((int) ((C9571OyIbF7L6XB) obj).value) == ((int) this.value);
    }

    public final int hashCode() {
        long j = this.value;
        return (int) (j ^ (j >> 32));
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0o(new StringBuilder("COSInt{"), this.value, "}");
    }
}
