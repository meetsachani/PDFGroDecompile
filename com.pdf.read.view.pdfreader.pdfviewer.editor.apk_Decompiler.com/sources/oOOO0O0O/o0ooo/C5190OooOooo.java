package oOOO0O0O.o0Ooo;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

/* renamed from: oOOO0O0O.o0Ooo.OooOooo  reason: case insensitive filesystem */
public abstract class C5190OooOooo {
    private static final int BYTE_MASK = 255;
    private static final int BYTE_MAX_SIZE = 256;
    private static final int HASH_TABLE_BITS_MAX_BITS = 5;
    private static final int MIN_HASH_TABLE_SIZE = 4;
    private static final int SHORT_MASK = 65535;
    private static final int SHORT_MAX_SIZE = 65536;

    public static int BsUTWEAMAI(int i, Object obj) {
        return obj instanceof byte[] ? ((byte[]) obj)[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED : obj instanceof short[] ? ((short[]) obj)[i] & 65535 : ((int[]) obj)[i];
    }

    public static int DxDJysLV5r(Object obj, Object obj2, int i, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int i2;
        int i3;
        int eyd3OXAZgV = C5216Oooooo0.eyd3OXAZgV(obj);
        int i4 = eyd3OXAZgV & i;
        int BsUTWEAMAI = BsUTWEAMAI(i4, obj3);
        if (BsUTWEAMAI == 0) {
            return -1;
        }
        int i5 = ~i;
        int i6 = eyd3OXAZgV & i5;
        int i7 = -1;
        while (true) {
            i2 = BsUTWEAMAI - 1;
            i3 = iArr[i2];
            if ((i3 & i5) != i6 || !C4651Wja3o2vx62.OooOo00(obj, objArr[i2]) || (objArr2 != null && !C4651Wja3o2vx62.OooOo00(obj2, objArr2[i2]))) {
                int i8 = i3 & i;
                if (i8 == 0) {
                    return -1;
                }
                int i9 = i8;
                i7 = i2;
                BsUTWEAMAI = i9;
            }
        }
        int i10 = i3 & i;
        if (i7 == -1) {
            R7N8DF4OVS(i4, i10, obj3);
        } else {
            iArr[i7] = Wja3o2vx62(iArr[i7], i10, i);
        }
        return i2;
    }

    public static Object HISPj7KHQ7(int i) {
        if (i >= 2 && i <= 1073741824 && Integer.highestOneBit(i) == i) {
            return i <= 256 ? new byte[i] : i <= 65536 ? new short[i] : new int[i];
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "must be power of 2 between 2^1 and 2^30: "));
    }

    public static void R7N8DF4OVS(int i, int i2, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i] = (byte) i2;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i] = (short) i2;
        } else {
            ((int[]) obj)[i] = i2;
        }
    }

    public static int Wja3o2vx62(int i, int i2, int i3) {
        return (i & (~i3)) | (i2 & i3);
    }

    public static int cWbN6pumKk(int i) {
        return Math.max(4, C5216Oooooo0.HISPj7KHQ7(i + 1, 1.0d));
    }

    public static int eyd3OXAZgV(int i) {
        return (i + 1) * (i < 32 ? 4 : 2);
    }
}
