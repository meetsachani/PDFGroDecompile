package org.bouncycastle.util.test;

import com.artifex.sonui.editor.R;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.SecureRandomSpi;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;
import oOOO0O0O.oOOO0O0o.HISPj7KHQ7;
import oOOO0O0O.oOOO0O0o.eyd3OXAZgV;

public class FixedSecureRandom extends SecureRandom {
    private static BigInteger ANDROID = new BigInteger("1111111105060708ffffffff01020304", 16);
    private static BigInteger CLASSPATH = new BigInteger("3020104ffffffff05060708111111", 16);
    private static BigInteger REGULAR = new BigInteger("01020304ffffffff0506070811111111", 16);
    private static final boolean isAndroidStyle;
    private static final boolean isClasspathStyle;
    private static final boolean isRegularStyle;
    private byte[] _data;
    private int _index;

    public static class DummyProvider extends Provider {
        public DummyProvider() {
            super("BCFIPS_FIXED_RNG", 1.0d, "BCFIPS Fixed Secure Random Provider");
        }
    }

    public static class RandomChecker extends SecureRandom {
        byte[] data = C9200eyd3OXAZgV.HISPj7KHQ7("01020304ffffffff0506070811111111");
        int index = 0;

        public RandomChecker() {
            super((SecureRandomSpi) null, new DummyProvider());
        }

        public void nextBytes(byte[] bArr) {
            System.arraycopy(this.data, this.index, bArr, 0, bArr.length);
            this.index += bArr.length;
        }
    }

    static {
        BigInteger bigInteger = new BigInteger(128, new RandomChecker());
        BigInteger bigInteger2 = new BigInteger(R.styleable.AppCompatTheme_windowNoTitle, new RandomChecker());
        isAndroidStyle = bigInteger.equals(ANDROID);
        isRegularStyle = bigInteger.equals(REGULAR);
        isClasspathStyle = bigInteger2.equals(CLASSPATH);
    }

    public FixedSecureRandom(byte[] bArr) {
        this(new eyd3OXAZgV[]{new eyd3OXAZgV(bArr)});
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: oOOO0O0O.oOOO0O0o.Wja3o2vx62[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static oOOO0O0O.oOOO0O0o.Wja3o2vx62[] buildDataArray(byte[][] r4) {
        /*
            int r0 = r4.length
            oOOO0O0O.oOOO0O0o.Wja3o2vx62[] r0 = new oOOO0O0O.oOOO0O0o.Wja3o2vx62[r0]
            r1 = 0
        L_0x0004:
            int r2 = r4.length
            if (r1 == r2) goto L_0x0013
            oOOO0O0O.oOOO0O0o.Wja3o2vx62 r2 = new oOOO0O0O.oOOO0O0o.Wja3o2vx62
            r3 = r4[r1]
            r2.<init>(r3)
            r0[r1] = r2
            int r1 = r1 + 1
            goto L_0x0004
        L_0x0013:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.test.FixedSecureRandom.buildDataArray(byte[][]):oOOO0O0O.oOOO0O0o.Wja3o2vx62[]");
    }

    /* access modifiers changed from: private */
    public static byte[] expandToBitLength(int i, byte[] bArr) {
        int i2;
        int i3;
        int i4 = (i + 7) / 8;
        if (i4 > bArr.length) {
            byte[] bArr2 = new byte[i4];
            System.arraycopy(bArr, 0, bArr2, i4 - bArr.length, bArr.length);
            if (isAndroidStyle && (i3 = i % 8) != 0) {
                C4651Wja3o2vx62.OooOoo0(C4651Wja3o2vx62.OooO0Oo(0, bArr2) << (8 - i3), 0, bArr2);
            }
            return bArr2;
        }
        if (isAndroidStyle && i < bArr.length * 8 && (i2 = i % 8) != 0) {
            C4651Wja3o2vx62.OooOoo0(C4651Wja3o2vx62.OooO0Oo(0, bArr) << (8 - i2), 0, bArr);
        }
        return bArr;
    }

    private int nextValue() {
        byte[] bArr = this._data;
        int i = this._index;
        this._index = i + 1;
        return bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public byte[] generateSeed(int i) {
        byte[] bArr = new byte[i];
        nextBytes(bArr);
        return bArr;
    }

    public boolean isExhausted() {
        return this._index == this._data.length;
    }

    public void nextBytes(byte[] bArr) {
        System.arraycopy(this._data, this._index, bArr, 0, bArr.length);
        this._index += bArr.length;
    }

    public int nextInt() {
        return (nextValue() << 24) | (nextValue() << 16) | (nextValue() << 8) | nextValue();
    }

    public long nextLong() {
        return (((long) nextValue()) << 56) | (((long) nextValue()) << 48) | (((long) nextValue()) << 40) | (((long) nextValue()) << 32) | (((long) nextValue()) << 24) | (((long) nextValue()) << 16) | (((long) nextValue()) << 8) | ((long) nextValue());
    }

    public FixedSecureRandom(eyd3OXAZgV[] eyd3oxazgvArr) {
        super((SecureRandomSpi) null, new DummyProvider());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        if (isRegularStyle) {
            if (isClasspathStyle) {
                while (i != eyd3oxazgvArr.length) {
                    try {
                        eyd3OXAZgV eyd3oxazgv = eyd3oxazgvArr[i];
                        if (eyd3oxazgv instanceof HISPj7KHQ7) {
                            byte[] bArr = eyd3oxazgv.HISPj7KHQ7;
                            int length = bArr.length - (bArr.length % 4);
                            for (int length2 = (bArr.length - length) - 1; length2 >= 0; length2--) {
                                byteArrayOutputStream.write(bArr[length2]);
                            }
                            for (int length3 = bArr.length - length; length3 < bArr.length; length3 += 4) {
                                byteArrayOutputStream.write(bArr, length3, 4);
                            }
                        } else {
                            byteArrayOutputStream.write(eyd3oxazgv.HISPj7KHQ7);
                        }
                        i++;
                    } catch (IOException unused) {
                        throw new IllegalArgumentException("can't save value source.");
                    }
                }
            } else {
                while (i != eyd3oxazgvArr.length) {
                    try {
                        byteArrayOutputStream.write(eyd3oxazgvArr[i].HISPj7KHQ7);
                        i++;
                    } catch (IOException unused2) {
                        throw new IllegalArgumentException("can't save value source.");
                    }
                }
            }
        } else if (isAndroidStyle) {
            int i2 = 0;
            while (i2 != eyd3oxazgvArr.length) {
                try {
                    eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgvArr[i2];
                    if (eyd3oxazgv2 instanceof HISPj7KHQ7) {
                        byte[] bArr2 = eyd3oxazgv2.HISPj7KHQ7;
                        int length4 = bArr2.length - (bArr2.length % 4);
                        int i3 = 0;
                        while (i3 < length4) {
                            i3 += 4;
                            byteArrayOutputStream.write(bArr2, bArr2.length - i3, 4);
                        }
                        if (bArr2.length - length4 != 0) {
                            for (int i4 = 0; i4 != 4 - (bArr2.length - length4); i4++) {
                                byteArrayOutputStream.write(0);
                            }
                        }
                        for (int i5 = 0; i5 != bArr2.length - length4; i5++) {
                            byteArrayOutputStream.write(bArr2[length4 + i5]);
                        }
                    } else {
                        byteArrayOutputStream.write(eyd3oxazgv2.HISPj7KHQ7);
                    }
                    i2++;
                } catch (IOException unused3) {
                    throw new IllegalArgumentException("can't save value source.");
                }
            }
        } else {
            throw new IllegalStateException("Unrecognized BigInteger implementation");
        }
        this._data = byteArrayOutputStream.toByteArray();
    }

    public FixedSecureRandom(byte[][] bArr) {
        this((eyd3OXAZgV[]) buildDataArray(bArr));
    }
}
