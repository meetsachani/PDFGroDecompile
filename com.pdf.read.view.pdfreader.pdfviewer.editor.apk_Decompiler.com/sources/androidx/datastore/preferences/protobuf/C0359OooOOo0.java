package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import oOOO0O0O.o000oOoo.C1671DxDJysLV5r;
import oOOO0O0O.o000oOoo.C1745o00oO0O;
import oOOO0O0O.o000oOoo.C1749o0ooOO0;

/* renamed from: androidx.datastore.preferences.protobuf.OooOOo0  reason: case insensitive filesystem */
public abstract class C0359OooOOo0 {
    private static final long ASCII_MASK_LONG = -9187201950435737472L;
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final int UNSAFE_COUNT_ASCII_THRESHOLD = 16;
    private static final C1749o0ooOO0 processor = ((!C1745o00oO0O.OooOO0o() || !C1745o00oO0O.OooOOO0() || C1671DxDJysLV5r.Wja3o2vx62()) ? new C0358OooOOOo(0) : new C0358OooOOOo(1));

    public static int BsUTWEAMAI(String str, byte[] bArr, int i, int i2) {
        return processor.DxDJysLV5r(str, bArr, i, i2);
    }

    public static String DxDJysLV5r(byte[] bArr, int i, int i2) {
        return processor.HISPj7KHQ7(bArr, i, i2);
    }

    public static int HISPj7KHQ7(byte[] bArr, int i, int i2) {
        byte b2 = bArr[i - 1];
        int i3 = i2 - i;
        if (i3 == 0) {
            if (b2 > -12) {
                b2 = -1;
            }
            return b2;
        } else if (i3 == 1) {
            return cWbN6pumKk(b2, bArr[i]);
        } else {
            if (i3 == 2) {
                return SJowARcXwM(b2, bArr[i], bArr[i + 1]);
            }
            throw new AssertionError();
        }
    }

    public static boolean OooO00o(byte[] bArr, int i, int i2) {
        return processor.R7N8DF4OVS(0, bArr, i, i2) == 0;
    }

    public static int OooO0O0(int i, ByteBuffer byteBuffer, int i2, int i3) {
        return processor.BsUTWEAMAI(i, byteBuffer, i2, i3);
    }

    public static int OooO0OO(int i, byte[] bArr, int i2, int i3) {
        return processor.R7N8DF4OVS(i, bArr, i2, i3);
    }

    public static boolean OyIbF7L6XB(ByteBuffer byteBuffer) {
        return processor.BsUTWEAMAI(0, byteBuffer, byteBuffer.position(), byteBuffer.remaining()) == 0;
    }

    public static int R7N8DF4OVS(String str) {
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length && str.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (true) {
            if (i2 >= length) {
                break;
            }
            char charAt = str.charAt(i2);
            if (charAt < 2048) {
                i3 += (127 - charAt) >>> 31;
                i2++;
            } else {
                int length2 = str.length();
                while (i2 < length2) {
                    char charAt2 = str.charAt(i2);
                    if (charAt2 < 2048) {
                        i += (127 - charAt2) >>> 31;
                    } else {
                        i += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(str, i2) >= 65536) {
                                i2++;
                            } else {
                                throw new Utf8$UnpairedSurrogateException(i2, length2);
                            }
                        }
                    }
                    i2++;
                }
                i3 += i;
            }
        }
        if (i3 >= length) {
            return i3;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i3) + 4294967296L));
    }

    public static int SJowARcXwM(int i, int i2, int i3) {
        if (i > -12 || i2 > -65 || i3 > -65) {
            return -1;
        }
        return (i ^ (i2 << 8)) ^ (i3 << 16);
    }

    public static int Wja3o2vx62(ByteBuffer byteBuffer, int i, int i2, int i3) {
        if (i3 == 0) {
            if (i > -12) {
                i = -1;
            }
            return i;
        } else if (i3 == 1) {
            return cWbN6pumKk(i, byteBuffer.get(i2));
        } else {
            if (i3 == 2) {
                return SJowARcXwM(i, byteBuffer.get(i2), byteBuffer.get(i2 + 1));
            }
            throw new AssertionError();
        }
    }

    public static int cWbN6pumKk(int i, int i2) {
        if (i > -12 || i2 > -65) {
            return -1;
        }
        return i ^ (i2 << 8);
    }

    public static String eyd3OXAZgV(ByteBuffer byteBuffer, int i, int i2) {
        C1749o0ooOO0 o0oooo0 = processor;
        o0oooo0.getClass();
        if (!byteBuffer.hasArray()) {
            return byteBuffer.isDirect() ? o0oooo0.eyd3OXAZgV(byteBuffer, i, i2) : C1749o0ooOO0.Wja3o2vx62(byteBuffer, i, i2);
        }
        return o0oooo0.HISPj7KHQ7(byteBuffer.array(), byteBuffer.arrayOffset() + i, i2);
    }
}
