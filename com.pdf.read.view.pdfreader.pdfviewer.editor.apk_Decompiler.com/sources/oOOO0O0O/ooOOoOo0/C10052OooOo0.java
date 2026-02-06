package oOOO0O0O.ooooOOo0;

import java.math.BigInteger;
import oOOO0O0O.oOO00Ooo.C8944OyIbF7L6XB;
import oOOO0O0O.oOO0OOOo.C8979Wja3o2vx62;
import oOOO0O0O.oOOO00oO.C9194Wja3o2vx62;
import oOOO0O0O.oOOO00oO.cWbN6pumKk;

/* renamed from: oOOO0O0O.ooooOOo0.OooOo0  reason: case insensitive filesystem */
public class C10052OooOo0 extends C10032HISPj7KHQ7 {
    private static final BigInteger ONE = BigInteger.valueOf(1);
    private static final BigInteger SMALL_PRIMES_PRODUCT = new BigInteger("8138e8a0fcf3a4e84a771d40fd305d7f4aa59306d7251de54d98af8fe95729a1f73d893fa424cd2edc8636a6c3285e022b0e3866a565ae8108eed8591cd4fe8d2ce86165a978d719ebf647f362d33fca29cd179fb42401cbaf3df0c614056f9c8f3cfd51e474afb6bc6974f78db8aba8e9e517fded658591ab7502bd41849462f", 16);
    private static final C9194Wja3o2vx62 validated = new C9194Wja3o2vx62();
    private BigInteger exponent;
    private BigInteger modulus;

    public C10052OooOo0(boolean z, BigInteger bigInteger, BigInteger bigInteger2) {
        super(z);
        if (z || (bigInteger2.intValue() & 1) != 0) {
            C9194Wja3o2vx62 wja3o2vx62 = validated;
            if (!wja3o2vx62.Wja3o2vx62(bigInteger)) {
                if ((bigInteger.intValue() & 1) == 0) {
                    throw new IllegalArgumentException("RSA modulus is even");
                } else if (!cWbN6pumKk.Wja3o2vx62("org.bouncycastle.rsa.allow_unsafe_mod")) {
                    String HISPj7KHQ7 = cWbN6pumKk.HISPj7KHQ7("org.bouncycastle.rsa.max_size");
                    if ((HISPj7KHQ7 != null ? Integer.parseInt(HISPj7KHQ7) : 15360) < bigInteger.bitLength()) {
                        throw new IllegalArgumentException("modulus value out of range");
                    } else if (bigInteger.gcd(SMALL_PRIMES_PRODUCT).equals(ONE)) {
                        int bitLength = bigInteger.bitLength() / 2;
                        if (C8979Wja3o2vx62.Wja3o2vx62(bigInteger, C8944OyIbF7L6XB.Wja3o2vx62(), bitLength >= 1536 ? 3 : bitLength >= 1024 ? 4 : bitLength >= 512 ? 7 : 50).HISPj7KHQ7()) {
                            wja3o2vx62.HISPj7KHQ7(bigInteger);
                        } else {
                            throw new IllegalArgumentException("RSA modulus is not composite");
                        }
                    } else {
                        throw new IllegalArgumentException("RSA modulus has a small prime factor");
                    }
                }
            }
            this.modulus = bigInteger;
            this.exponent = bigInteger2;
            return;
        }
        throw new IllegalArgumentException("RSA publicExponent is even");
    }

    public final BigInteger HISPj7KHQ7() {
        return this.exponent;
    }

    public final BigInteger Wja3o2vx62() {
        return this.modulus;
    }
}
