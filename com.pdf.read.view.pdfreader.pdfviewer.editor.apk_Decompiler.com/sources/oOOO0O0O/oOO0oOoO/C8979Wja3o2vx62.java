package oOOO0O0O.oOO0OOOo;

import java.math.BigInteger;
import java.security.SecureRandom;
import oOOO0O0O.oOOO00oO.C9195eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0OOOo.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C8979Wja3o2vx62 {
    private static final BigInteger ONE = BigInteger.valueOf(1);
    private static final BigInteger THREE = BigInteger.valueOf(3);
    private static final BigInteger TWO = BigInteger.valueOf(2);

    public static void HISPj7KHQ7(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 1 || bigInteger.bitLength() < 2) {
            throw new IllegalArgumentException("'candidate' must be non-null and >= 2");
        }
    }

    public static C8978HISPj7KHQ7 Wja3o2vx62(BigInteger bigInteger, SecureRandom secureRandom, int i) {
        boolean z;
        BigInteger bigInteger2;
        HISPj7KHQ7(bigInteger);
        if (i < 1) {
            throw new IllegalArgumentException("'iterations' must be > 0");
        } else if (bigInteger.bitLength() == 2) {
            return new C8978HISPj7KHQ7(false, (BigInteger) null);
        } else {
            if (!bigInteger.testBit(0)) {
                return new C8978HISPj7KHQ7(true, TWO);
            }
            BigInteger subtract = bigInteger.subtract(ONE);
            BigInteger subtract2 = bigInteger.subtract(TWO);
            int lowestSetBit = subtract.getLowestSetBit();
            BigInteger shiftRight = subtract.shiftRight(lowestSetBit);
            for (int i2 = 0; i2 < i; i2++) {
                BigInteger eyd3OXAZgV = C9195eyd3OXAZgV.eyd3OXAZgV(TWO, subtract2, secureRandom);
                BigInteger gcd = eyd3OXAZgV.gcd(bigInteger);
                BigInteger bigInteger3 = ONE;
                if (gcd.compareTo(bigInteger3) > 0) {
                    return new C8978HISPj7KHQ7(true, gcd);
                }
                BigInteger modPow = eyd3OXAZgV.modPow(shiftRight, bigInteger);
                if (!modPow.equals(bigInteger3) && !modPow.equals(subtract)) {
                    int i3 = 1;
                    while (true) {
                        if (i3 >= lowestSetBit) {
                            z = false;
                            bigInteger2 = modPow;
                            break;
                        }
                        bigInteger2 = modPow.modPow(TWO, bigInteger);
                        if (bigInteger2.equals(subtract)) {
                            z = true;
                            break;
                        } else if (bigInteger2.equals(ONE)) {
                            z = false;
                            break;
                        } else {
                            i3++;
                            modPow = bigInteger2;
                        }
                    }
                    if (!z) {
                        BigInteger bigInteger4 = ONE;
                        if (!bigInteger2.equals(bigInteger4)) {
                            modPow = bigInteger2.modPow(TWO, bigInteger);
                            if (modPow.equals(bigInteger4)) {
                                modPow = bigInteger2;
                            }
                        }
                        BigInteger gcd2 = modPow.subtract(bigInteger4).gcd(bigInteger);
                        return gcd2.compareTo(bigInteger4) > 0 ? new C8978HISPj7KHQ7(true, gcd2) : new C8978HISPj7KHQ7(true, (BigInteger) null);
                    }
                }
            }
            return new C8978HISPj7KHQ7(false, (BigInteger) null);
        }
    }

    public static boolean eyd3OXAZgV(BigInteger bigInteger, SecureRandom secureRandom, int i) {
        HISPj7KHQ7(bigInteger);
        if (i < 1) {
            throw new IllegalArgumentException("'iterations' must be > 0");
        } else if (bigInteger.bitLength() == 2) {
            return true;
        } else {
            if (!bigInteger.testBit(0)) {
                return false;
            }
            BigInteger subtract = bigInteger.subtract(ONE);
            BigInteger subtract2 = bigInteger.subtract(TWO);
            int lowestSetBit = subtract.getLowestSetBit();
            BigInteger shiftRight = subtract.shiftRight(lowestSetBit);
            loop0:
            for (int i2 = 0; i2 < i; i2++) {
                BigInteger modPow = C9195eyd3OXAZgV.eyd3OXAZgV(TWO, subtract2, secureRandom).modPow(shiftRight, bigInteger);
                if (!modPow.equals(ONE) && !modPow.equals(subtract)) {
                    int i3 = 1;
                    while (i3 < lowestSetBit) {
                        modPow = modPow.modPow(TWO, bigInteger);
                        if (modPow.equals(subtract)) {
                            continue;
                        } else if (modPow.equals(ONE)) {
                            break loop0;
                        } else {
                            i3++;
                        }
                    }
                    return false;
                }
            }
            return true;
        }
    }
}
