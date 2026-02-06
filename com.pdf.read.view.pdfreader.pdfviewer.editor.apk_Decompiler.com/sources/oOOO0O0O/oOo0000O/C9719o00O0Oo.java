package oOOO0O0O.oOo0000O;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.logging.Logger;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.o0Oooo.C5437BsUTWEAMAI;
import oOOO0O0O.oO00ooOo.C7596OoooOO0;
import oOOO0O0O.oO00ooOo.o0OO00O;

/* renamed from: oOOO0O0O.oOo0000O.o00O0Oo  reason: case insensitive filesystem */
public abstract class C9719o00O0Oo {
    private static final byte[] binaryHeaderSuffixBytes = "-bin".getBytes(C5391OyIbF7L6XB.HISPj7KHQ7);
    private static final Logger logger = Logger.getLogger(C9719o00O0Oo.class.getName());

    public static boolean HISPj7KHQ7(byte[] bArr, byte[] bArr2) {
        int length = bArr.length - bArr2.length;
        if (length < 0) {
            return false;
        }
        for (int i = length; i < bArr.length; i++) {
            if (bArr[i] != bArr2[i - length]) {
                return false;
            }
        }
        return true;
    }

    public static byte[][] Wja3o2vx62(o0OO00O o0oo00o) {
        Charset charset = C7596OoooOO0.HISPj7KHQ7;
        byte[][] SJowARcXwM = o0oo00o.SJowARcXwM();
        int i = 0;
        for (int i2 = 0; i2 < SJowARcXwM.length; i2 += 2) {
            byte[] bArr = SJowARcXwM[i2];
            byte[] bArr2 = SJowARcXwM[i2 + 1];
            if (HISPj7KHQ7(bArr, binaryHeaderSuffixBytes)) {
                SJowARcXwM[i] = bArr;
                SJowARcXwM[i + 1] = C7596OoooOO0.Wja3o2vx62.BsUTWEAMAI(bArr2).getBytes(C5391OyIbF7L6XB.HISPj7KHQ7);
            } else {
                for (byte b2 : bArr2) {
                    if (b2 < 32 || b2 > 126) {
                        String str = new String(bArr, C5391OyIbF7L6XB.HISPj7KHQ7);
                        Logger logger2 = logger;
                        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Metadata key=", str, ", value=");
                        OooOOO0.append(Arrays.toString(bArr2));
                        OooOOO0.append(" contains invalid ASCII characters");
                        logger2.warning(OooOOO0.toString());
                        break;
                    }
                }
                SJowARcXwM[i] = bArr;
                SJowARcXwM[i + 1] = bArr2;
            }
            i += 2;
        }
        return i == SJowARcXwM.length ? SJowARcXwM : (byte[][]) Arrays.copyOfRange(SJowARcXwM, 0, i);
    }

    public static byte[][] eyd3OXAZgV(byte[][] bArr) {
        int i = 0;
        while (i < bArr.length) {
            byte[] bArr2 = bArr[i];
            int i2 = i + 1;
            byte[] bArr3 = bArr[i2];
            if (HISPj7KHQ7(bArr2, binaryHeaderSuffixBytes)) {
                for (byte b2 : bArr3) {
                    if (b2 == 44) {
                        ArrayList arrayList = new ArrayList(bArr.length + 10);
                        for (int i3 = 0; i3 < i; i3++) {
                            arrayList.add(bArr[i3]);
                        }
                        while (i < bArr.length) {
                            byte[] bArr4 = bArr[i];
                            byte[] bArr5 = bArr[i + 1];
                            if (!HISPj7KHQ7(bArr4, binaryHeaderSuffixBytes)) {
                                arrayList.add(bArr4);
                                arrayList.add(bArr5);
                            } else {
                                int i4 = 0;
                                for (int i5 = 0; i5 <= bArr5.length; i5++) {
                                    if (i5 == bArr5.length || bArr5[i5] == 44) {
                                        byte[] eyd3OXAZgV = C5437BsUTWEAMAI.Wja3o2vx62().eyd3OXAZgV(new String(bArr5, i4, i5 - i4, C5391OyIbF7L6XB.HISPj7KHQ7));
                                        arrayList.add(bArr4);
                                        arrayList.add(eyd3OXAZgV);
                                        i4 = i5 + 1;
                                    }
                                }
                            }
                            i += 2;
                        }
                        return (byte[][]) arrayList.toArray(new byte[0][]);
                    }
                }
                bArr[i2] = C5437BsUTWEAMAI.Wja3o2vx62().eyd3OXAZgV(new String(bArr3, C5391OyIbF7L6XB.HISPj7KHQ7));
            }
            i += 2;
        }
        return bArr;
    }
}
