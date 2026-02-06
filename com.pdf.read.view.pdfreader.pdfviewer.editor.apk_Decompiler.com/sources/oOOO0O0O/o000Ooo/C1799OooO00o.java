package oOOO0O0O.o000ooO;

import java.io.Serializable;

/* renamed from: oOOO0O0O.o000ooO.OooO00o  reason: case insensitive filesystem */
public abstract class C1799OooO00o {
    private static final String TAG = "ExifInterfaceUtils";

    public static String HISPj7KHQ7(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte valueOf : bArr) {
            sb.append(String.format("%02x", new Object[]{Byte.valueOf(valueOf)}));
        }
        return sb.toString();
    }

    public static long[] Wja3o2vx62(Serializable serializable) {
        if (serializable instanceof int[]) {
            int[] iArr = (int[]) serializable;
            long[] jArr = new long[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                jArr[i] = (long) iArr[i];
            }
            return jArr;
        } else if (serializable instanceof long[]) {
            return (long[]) serializable;
        } else {
            return null;
        }
    }
}
