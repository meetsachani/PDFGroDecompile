package oOOO0O0O.oOOO00oO;

import java.math.BigInteger;
import java.security.SecureRandom;

/* renamed from: oOOO0O0O.oOOO00oO.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C9195eyd3OXAZgV {
    public static final BigInteger HISPj7KHQ7 = BigInteger.valueOf(0);
    private static final int MAX_ITERATIONS = 1000;
    private static final int MAX_SMALL = BigInteger.valueOf(743).bitLength();
    private static final BigInteger SMALL_PRIMES_PRODUCT = new BigInteger("8138e8a0fcf3a4e84a771d40fd305d7f4aa59306d7251de54d98af8fe95729a1f73d893fa424cd2edc8636a6c3285e022b0e3866a565ae8108eed8591cd4fe8d2ce86165a978d719ebf647f362d33fca29cd179fb42401cbaf3df0c614056f9c8f3cfd51e474afb6bc6974f78db8aba8e9e517fded658591ab7502bd41849462f", 16);
    private static final BigInteger THREE = BigInteger.valueOf(3);
    public static final BigInteger Wja3o2vx62 = BigInteger.valueOf(1);

    static {
        BigInteger.valueOf(2);
    }

    public static int BsUTWEAMAI(BigInteger bigInteger) {
        if (bigInteger.bitLength() <= 31) {
            return bigInteger.intValue();
        }
        throw new ArithmeticException("BigInteger out of int range");
    }

    public static BigInteger DxDJysLV5r(int i, int i2, byte[] bArr) {
        if (!(i == 0 && i2 == bArr.length)) {
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            bArr = bArr2;
        }
        return new BigInteger(1, bArr);
    }

    public static byte[] HISPj7KHQ7(int i, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length == i) {
            return byteArray;
        }
        int i2 = 0;
        if (byteArray[0] == 0 && byteArray.length != 1) {
            i2 = 1;
        }
        int length = byteArray.length - i2;
        if (length <= i) {
            byte[] bArr = new byte[i];
            System.arraycopy(byteArray, i2, bArr, i - length, length);
            return bArr;
        }
        throw new IllegalArgumentException("standard length exceeded for value");
    }

    public static BigInteger Wja3o2vx62(int i, SecureRandom secureRandom) {
        if (i >= 1) {
            int i2 = (i + 7) / 8;
            byte[] bArr = new byte[i2];
            secureRandom.nextBytes(bArr);
            bArr[0] = (byte) (bArr[0] & ((byte) (255 >>> ((i2 * 8) - i))));
            return new BigInteger(1, bArr);
        }
        throw new IllegalArgumentException("bitLength must be at least 1");
    }

    public static BigInteger eyd3OXAZgV(BigInteger bigInteger, BigInteger bigInteger2, SecureRandom secureRandom) {
        BigInteger Wja3o2vx622;
        int compareTo = bigInteger.compareTo(bigInteger2);
        if (compareTo < 0) {
            if (bigInteger.bitLength() > bigInteger2.bitLength() / 2) {
                Wja3o2vx622 = eyd3OXAZgV(HISPj7KHQ7, bigInteger2.subtract(bigInteger), secureRandom);
            } else {
                for (int i = 0; i < 1000; i++) {
                    BigInteger Wja3o2vx623 = Wja3o2vx62(bigInteger2.bitLength(), secureRandom);
                    if (Wja3o2vx623.compareTo(bigInteger) >= 0 && Wja3o2vx623.compareTo(bigInteger2) <= 0) {
                        return Wja3o2vx623;
                    }
                }
                Wja3o2vx622 = Wja3o2vx62(bigInteger2.subtract(bigInteger).bitLength() - 1, secureRandom);
            }
            return Wja3o2vx622.add(bigInteger);
        } else if (compareTo <= 0) {
            return bigInteger;
        } else {
            throw new IllegalArgumentException("'min' may not be greater than 'max'");
        }
    }
}
