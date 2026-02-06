package oOOO0O0O.oOO0OOo;

import java.math.BigInteger;
import java.util.Random;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;
import oOOO0O0O.oOO0OoO0.Wja3o2vx62;
import oOOO0O0O.oOOO00oO.C9195eyd3OXAZgV;

public final class OooO0OO extends OooO00o {
    public final BigInteger R7N8DF4OVS;
    public final BigInteger SJowARcXwM;
    public final BigInteger cWbN6pumKk;

    public OooO0OO(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.R7N8DF4OVS = bigInteger;
        this.cWbN6pumKk = bigInteger2;
        this.SJowARcXwM = bigInteger3;
    }

    public final C8982OooO0Oo DxDJysLV5r(C8982OooO0Oo oooO0Oo) {
        return new OooO0OO(this.R7N8DF4OVS, this.cWbN6pumKk, OooOOO0(this.SJowARcXwM, OooOO0o(oooO0Oo.OooOO0O())));
    }

    public final C8982OooO0Oo HISPj7KHQ7(C8982OooO0Oo oooO0Oo) {
        BigInteger add = this.SJowARcXwM.add(oooO0Oo.OooOO0O());
        BigInteger bigInteger = this.R7N8DF4OVS;
        if (add.compareTo(bigInteger) >= 0) {
            add = add.subtract(bigInteger);
        }
        return new OooO0OO(bigInteger, this.cWbN6pumKk, add);
    }

    public final C8982OooO0Oo OooO(C8982OooO0Oo oooO0Oo) {
        BigInteger subtract = this.SJowARcXwM.subtract(oooO0Oo.OooOO0O());
        int signum = subtract.signum();
        BigInteger bigInteger = this.R7N8DF4OVS;
        if (signum < 0) {
            subtract = subtract.add(bigInteger);
        }
        return new OooO0OO(bigInteger, this.cWbN6pumKk, subtract);
    }

    public final C8982OooO0Oo OooO00o(C8982OooO0Oo oooO0Oo) {
        return new OooO0OO(this.R7N8DF4OVS, this.cWbN6pumKk, OooOOO0(this.SJowARcXwM, oooO0Oo.OooOO0O()));
    }

    public final C8982OooO0Oo OooO0O0(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2, C8982OooO0Oo oooO0Oo3) {
        return new OooO0OO(this.R7N8DF4OVS, this.cWbN6pumKk, OooOOO(this.SJowARcXwM.multiply(oooO0Oo.OooOO0O()).subtract(oooO0Oo2.OooOO0O().multiply(oooO0Oo3.OooOO0O()))));
    }

    public final C8982OooO0Oo OooO0OO(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2, C8982OooO0Oo oooO0Oo3) {
        return new OooO0OO(this.R7N8DF4OVS, this.cWbN6pumKk, OooOOO(this.SJowARcXwM.multiply(oooO0Oo.OooOO0O()).add(oooO0Oo2.OooOO0O().multiply(oooO0Oo3.OooOO0O()))));
    }

    public final C8982OooO0Oo OooO0Oo() {
        BigInteger bigInteger = this.SJowARcXwM;
        if (bigInteger.signum() == 0) {
            return this;
        }
        BigInteger bigInteger2 = this.cWbN6pumKk;
        BigInteger bigInteger3 = this.R7N8DF4OVS;
        return new OooO0OO(bigInteger3, bigInteger2, bigInteger3.subtract(bigInteger));
    }

    public final C8982OooO0Oo OooO0o() {
        BigInteger bigInteger = this.SJowARcXwM;
        return new OooO0OO(this.R7N8DF4OVS, this.cWbN6pumKk, OooOOO0(bigInteger, bigInteger));
    }

    public final C8982OooO0Oo OooO0o0() {
        BigInteger bigInteger;
        BigInteger bigInteger2;
        if (OyIbF7L6XB() || SJowARcXwM()) {
            return this;
        }
        BigInteger bigInteger3 = this.R7N8DF4OVS;
        if (bigInteger3.testBit(0)) {
            int i = 1;
            boolean testBit = bigInteger3.testBit(1);
            BigInteger bigInteger4 = this.cWbN6pumKk;
            BigInteger bigInteger5 = this.SJowARcXwM;
            Object obj = null;
            BigInteger bigInteger6 = C8981HISPj7KHQ7.Wja3o2vx62;
            if (testBit) {
                OooO0OO oooO0OO = new OooO0OO(bigInteger3, bigInteger4, bigInteger5.modPow(bigInteger3.shiftRight(2).add(bigInteger6), bigInteger3));
                if (oooO0OO.OooO0o().equals(this)) {
                    return oooO0OO;
                }
                return null;
            }
            boolean testBit2 = bigInteger3.testBit(2);
            BigInteger bigInteger7 = C8981HISPj7KHQ7.eyd3OXAZgV;
            if (testBit2) {
                BigInteger modPow = bigInteger5.modPow(bigInteger3.shiftRight(3), bigInteger3);
                BigInteger OooOOO0 = OooOOO0(modPow, bigInteger5);
                if (OooOOO0(OooOOO0, modPow).equals(bigInteger6)) {
                    OooO0OO oooO0OO2 = new OooO0OO(bigInteger3, bigInteger4, OooOOO0);
                    if (oooO0OO2.OooO0o().equals(this)) {
                        return oooO0OO2;
                    }
                    return null;
                }
                OooO0OO oooO0OO3 = new OooO0OO(bigInteger3, bigInteger4, OooOOO(OooOOO0.multiply(bigInteger7.modPow(bigInteger3.shiftRight(2), bigInteger3))));
                if (oooO0OO3.OooO0o().equals(this)) {
                    return oooO0OO3;
                }
                return null;
            }
            BigInteger shiftRight = bigInteger3.shiftRight(1);
            if (!bigInteger5.modPow(shiftRight, bigInteger3).equals(bigInteger6)) {
                return null;
            }
            BigInteger shiftLeft = bigInteger5.shiftLeft(1);
            BigInteger bigInteger8 = this.R7N8DF4OVS;
            if (shiftLeft.compareTo(bigInteger8) >= 0) {
                shiftLeft = shiftLeft.subtract(bigInteger8);
            }
            BigInteger shiftLeft2 = shiftLeft.shiftLeft(1);
            BigInteger bigInteger9 = this.R7N8DF4OVS;
            if (shiftLeft2.compareTo(bigInteger9) >= 0) {
                shiftLeft2 = shiftLeft2.subtract(bigInteger9);
            }
            BigInteger add = shiftRight.add(bigInteger6);
            BigInteger subtract = bigInteger3.subtract(bigInteger6);
            Random random = new Random();
            while (true) {
                BigInteger bigInteger10 = new BigInteger(bigInteger3.bitLength(), random);
                if (bigInteger10.compareTo(bigInteger3) >= 0 || !OooOOO(bigInteger10.multiply(bigInteger10).subtract(shiftLeft2)).modPow(shiftRight, bigInteger3).equals(subtract)) {
                    BigInteger bigInteger11 = shiftRight;
                    Object obj2 = obj;
                    int i2 = i;
                    obj = obj2;
                    shiftRight = bigInteger11;
                } else {
                    int bitLength = add.bitLength();
                    int lowestSetBit = add.getLowestSetBit();
                    int i3 = bitLength - i;
                    BigInteger bigInteger12 = shiftRight;
                    BigInteger bigInteger13 = bigInteger6;
                    BigInteger bigInteger14 = bigInteger13;
                    BigInteger bigInteger15 = bigInteger14;
                    BigInteger bigInteger16 = bigInteger7;
                    Random random2 = random;
                    BigInteger bigInteger17 = bigInteger10;
                    while (true) {
                        bigInteger = subtract;
                        int i4 = lowestSetBit + 1;
                        bigInteger13 = OooOOO0(bigInteger13, bigInteger14);
                        if (i3 < i4) {
                            break;
                        }
                        if (add.testBit(i3)) {
                            bigInteger14 = OooOOO0(bigInteger13, bigInteger5);
                            BigInteger OooOOO02 = OooOOO0(bigInteger15, bigInteger17);
                            bigInteger7 = OooOOO(bigInteger17.multiply(bigInteger7).subtract(bigInteger10.multiply(bigInteger13)));
                            bigInteger17 = OooOOO(bigInteger17.multiply(bigInteger17).subtract(bigInteger14.shiftLeft(1)));
                            bigInteger15 = OooOOO02;
                        } else {
                            BigInteger OooOOO = OooOOO(bigInteger15.multiply(bigInteger7).subtract(bigInteger13));
                            BigInteger OooOOO2 = OooOOO(bigInteger17.multiply(bigInteger7).subtract(bigInteger10.multiply(bigInteger13)));
                            bigInteger7 = OooOOO(bigInteger7.multiply(bigInteger7).subtract(bigInteger13.shiftLeft(1)));
                            bigInteger17 = OooOOO2;
                            bigInteger15 = OooOOO;
                            bigInteger14 = bigInteger13;
                        }
                        i3--;
                        subtract = bigInteger;
                    }
                    BigInteger OooOOO03 = OooOOO0(bigInteger13, bigInteger5);
                    BigInteger OooOOO3 = OooOOO(bigInteger15.multiply(bigInteger7).subtract(bigInteger13));
                    BigInteger OooOOO4 = OooOOO(bigInteger17.multiply(bigInteger7).subtract(bigInteger10.multiply(bigInteger13)));
                    BigInteger OooOOO5 = OooOOO(bigInteger13.multiply(OooOOO03));
                    for (int i5 = 1; i5 <= lowestSetBit; i5++) {
                        OooOOO3 = OooOOO0(OooOOO3, OooOOO4);
                        OooOOO4 = OooOOO(OooOOO4.multiply(OooOOO4).subtract(OooOOO5.shiftLeft(1)));
                        OooOOO5 = OooOOO(OooOOO5.multiply(OooOOO5));
                    }
                    BigInteger[] bigIntegerArr = {OooOOO3, OooOOO4};
                    BigInteger bigInteger18 = bigIntegerArr[0];
                    BigInteger bigInteger19 = bigIntegerArr[1];
                    if (OooOOO0(bigInteger19, bigInteger19).equals(shiftLeft2)) {
                        if (bigInteger19.testBit(0)) {
                            bigInteger19 = bigInteger3.subtract(bigInteger19);
                        }
                        return new OooO0OO(bigInteger3, bigInteger4, bigInteger19.shiftRight(1));
                    }
                    if (!bigInteger18.equals(bigInteger6)) {
                        BigInteger bigInteger20 = bigInteger;
                        if (!bigInteger18.equals(bigInteger20)) {
                            return null;
                        }
                        subtract = bigInteger20;
                        i = 1;
                        shiftRight = bigInteger12;
                        bigInteger2 = bigInteger16;
                        random = random2;
                    } else {
                        i = 1;
                        shiftRight = bigInteger12;
                        bigInteger2 = bigInteger16;
                        random = random2;
                        subtract = bigInteger;
                    }
                    obj = null;
                }
            }
        } else {
            throw new RuntimeException("not done yet");
        }
    }

    public final C8982OooO0Oo OooO0oO(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2) {
        BigInteger OooOO0O = oooO0Oo.OooOO0O();
        BigInteger OooOO0O2 = oooO0Oo2.OooOO0O();
        BigInteger bigInteger = this.SJowARcXwM;
        return new OooO0OO(this.R7N8DF4OVS, this.cWbN6pumKk, OooOOO(bigInteger.multiply(bigInteger).add(OooOO0O.multiply(OooOO0O2))));
    }

    public final BigInteger OooOO0O() {
        return this.SJowARcXwM;
    }

    public final BigInteger OooOO0o(BigInteger bigInteger) {
        BigInteger bigInteger2 = C9195eyd3OXAZgV.HISPj7KHQ7;
        BigInteger bigInteger3 = this.R7N8DF4OVS;
        if (!bigInteger3.testBit(0)) {
            throw new IllegalArgumentException("'M' must be odd");
        } else if (bigInteger3.signum() == 1) {
            if (bigInteger.signum() < 0 || bigInteger.compareTo(bigInteger3) >= 0) {
                bigInteger = bigInteger.mod(bigInteger3);
            }
            int bitLength = bigInteger3.bitLength();
            int[] OooO0O0 = SJowARcXwM.OooO0O0(bitLength, bigInteger3);
            int[] OooO0O02 = SJowARcXwM.OooO0O0(bitLength, bigInteger);
            int length = OooO0O0.length;
            int[] iArr = new int[length];
            if (Wja3o2vx62.BsUTWEAMAI(OooO0O0, OooO0O02, iArr) != 0) {
                return SJowARcXwM.OooOo00(length, iArr);
            }
            throw new ArithmeticException("BigInteger not invertible.");
        } else {
            throw new ArithmeticException("BigInteger: modulus not positive");
        }
    }

    public final BigInteger OooOOO(BigInteger bigInteger) {
        BigInteger bigInteger2 = this.R7N8DF4OVS;
        BigInteger bigInteger3 = this.cWbN6pumKk;
        if (bigInteger3 == null) {
            return bigInteger.mod(bigInteger2);
        }
        boolean z = bigInteger.signum() < 0;
        if (z) {
            bigInteger = bigInteger.abs();
        }
        int bitLength = bigInteger2.bitLength();
        boolean equals = bigInteger3.equals(C8981HISPj7KHQ7.Wja3o2vx62);
        while (bigInteger.bitLength() > bitLength + 1) {
            BigInteger shiftRight = bigInteger.shiftRight(bitLength);
            BigInteger subtract = bigInteger.subtract(shiftRight.shiftLeft(bitLength));
            if (!equals) {
                shiftRight = shiftRight.multiply(bigInteger3);
            }
            bigInteger = shiftRight.add(subtract);
        }
        while (bigInteger.compareTo(bigInteger2) >= 0) {
            bigInteger = bigInteger.subtract(bigInteger2);
        }
        return (!z || bigInteger.signum() == 0) ? bigInteger : bigInteger2.subtract(bigInteger);
    }

    public final BigInteger OooOOO0(BigInteger bigInteger, BigInteger bigInteger2) {
        return OooOOO(bigInteger.multiply(bigInteger2));
    }

    public final int R7N8DF4OVS() {
        return this.R7N8DF4OVS.bitLength();
    }

    public final C8982OooO0Oo Wja3o2vx62() {
        BigInteger add = this.SJowARcXwM.add(C8981HISPj7KHQ7.Wja3o2vx62);
        BigInteger bigInteger = this.R7N8DF4OVS;
        if (add.compareTo(bigInteger) == 0) {
            add = C8981HISPj7KHQ7.HISPj7KHQ7;
        }
        return new OooO0OO(bigInteger, this.cWbN6pumKk, add);
    }

    public final C8982OooO0Oo cWbN6pumKk() {
        return new OooO0OO(this.R7N8DF4OVS, this.cWbN6pumKk, OooOO0o(this.SJowARcXwM));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OooO0OO)) {
            return false;
        }
        OooO0OO oooO0OO = (OooO0OO) obj;
        return this.R7N8DF4OVS.equals(oooO0OO.R7N8DF4OVS) && this.SJowARcXwM.equals(oooO0OO.SJowARcXwM);
    }

    public final int hashCode() {
        return this.R7N8DF4OVS.hashCode() ^ this.SJowARcXwM.hashCode();
    }
}
