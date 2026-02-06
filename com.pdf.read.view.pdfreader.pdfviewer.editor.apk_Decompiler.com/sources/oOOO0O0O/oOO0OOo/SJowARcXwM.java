package oOOO0O0O.oOO0OOo;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Hashtable;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oOO0Oo.C8997HISPj7KHQ7;
import oOOO0O0O.oOOO00oO.C9195eyd3OXAZgV;

public abstract class SJowARcXwM {
    public BigInteger BsUTWEAMAI;
    public BigInteger DxDJysLV5r;
    public final C8997HISPj7KHQ7 HISPj7KHQ7;
    public int R7N8DF4OVS = 0;
    public C8982OooO0Oo Wja3o2vx62;
    public C8982OooO0Oo eyd3OXAZgV;

    public SJowARcXwM(C8997HISPj7KHQ7 hISPj7KHQ7) {
        this.HISPj7KHQ7 = hISPj7KHQ7;
    }

    public final OooO BsUTWEAMAI(byte[] bArr) {
        OooO oooO;
        int OyIbF7L6XB = (OyIbF7L6XB() + 7) / 8;
        boolean z = false;
        byte b2 = bArr[0];
        if (b2 != 0) {
            if (b2 == 2 || b2 == 3) {
                if (bArr.length == OyIbF7L6XB + 1) {
                    oooO = R7N8DF4OVS(b2 & 1, C9195eyd3OXAZgV.DxDJysLV5r(1, OyIbF7L6XB, bArr));
                    if (!oooO.OooO0O0(true, true)) {
                        throw new IllegalArgumentException("Invalid point");
                    }
                } else {
                    throw new IllegalArgumentException("Incorrect length for compressed encoding");
                }
            } else if (b2 != 4) {
                if (b2 != 6 && b2 != 7) {
                    throw new IllegalArgumentException("Invalid point encoding 0x" + Integer.toString(b2, 16));
                } else if (bArr.length == (OyIbF7L6XB * 2) + 1) {
                    BigInteger DxDJysLV5r2 = C9195eyd3OXAZgV.DxDJysLV5r(1, OyIbF7L6XB, bArr);
                    BigInteger DxDJysLV5r3 = C9195eyd3OXAZgV.DxDJysLV5r(OyIbF7L6XB + 1, OyIbF7L6XB, bArr);
                    boolean testBit = DxDJysLV5r3.testBit(0);
                    if (b2 == 7) {
                        z = true;
                    }
                    if (testBit == z) {
                        oooO = OooO0oO(DxDJysLV5r2, DxDJysLV5r3);
                    } else {
                        throw new IllegalArgumentException("Inconsistent Y coordinate in hybrid encoding");
                    }
                } else {
                    throw new IllegalArgumentException("Incorrect length for hybrid encoding");
                }
            } else if (bArr.length == (OyIbF7L6XB * 2) + 1) {
                oooO = OooO0oO(C9195eyd3OXAZgV.DxDJysLV5r(1, OyIbF7L6XB, bArr), C9195eyd3OXAZgV.DxDJysLV5r(OyIbF7L6XB + 1, OyIbF7L6XB, bArr));
            } else {
                throw new IllegalArgumentException("Incorrect length for uncompressed encoding");
            }
        } else if (bArr.length == 1) {
            oooO = OooO00o();
        } else {
            throw new IllegalArgumentException("Incorrect length for infinity encoding");
        }
        if (b2 == 0 || !oooO.OooO0OO()) {
            return oooO;
        }
        throw new IllegalArgumentException("Invalid infinity encoding");
    }

    public abstract OooO DxDJysLV5r(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2);

    public abstract SJowARcXwM HISPj7KHQ7();

    public abstract OooO OooO00o();

    public OooO OooO0O0(OooO oooO) {
        if (this == oooO.HISPj7KHQ7) {
            return oooO;
        }
        if (oooO.OooO0OO()) {
            return OooO00o();
        }
        OooO OooO0o = oooO.OooO0o();
        return eyd3OXAZgV(OooO0o.Wja3o2vx62.OooOO0O(), OooO0o.OyIbF7L6XB().OooOO0O());
    }

    public final void OooO0OO(OooO[] oooOArr) {
        int length = oooOArr.length;
        if (length < 0 || oooOArr.length - length < 0) {
            throw new IllegalArgumentException("invalid range specified for 'points'");
        }
        int i = 0;
        while (i < length) {
            OooO oooO = oooOArr[i];
            if (oooO == null || this == oooO.HISPj7KHQ7) {
                i++;
            } else {
                throw new IllegalArgumentException("'points' entries must be null or on this curve");
            }
        }
        int i2 = this.R7N8DF4OVS;
        if (i2 != 0 && i2 != 5) {
            C8982OooO0Oo[] oooO0OoArr = new C8982OooO0Oo[length];
            int[] iArr = new int[length];
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                OooO oooO2 = oooOArr[i4];
                if (oooO2 != null && !oooO2.OooO0Oo()) {
                    oooO0OoArr[i3] = oooO2.OooO00o();
                    iArr[i3] = i4;
                    i3++;
                }
            }
            if (i3 != 0) {
                C8982OooO0Oo[] oooO0OoArr2 = new C8982OooO0Oo[i3];
                oooO0OoArr2[0] = oooO0OoArr[0];
                int i5 = 0;
                while (true) {
                    int i6 = i5 + 1;
                    if (i6 >= i3) {
                        break;
                    }
                    oooO0OoArr2[i6] = oooO0OoArr2[i5].OooO00o(oooO0OoArr[i6]);
                    i5 = i6;
                }
                C8982OooO0Oo cWbN6pumKk = oooO0OoArr2[i5].cWbN6pumKk();
                while (i5 > 0) {
                    int i7 = i5 - 1;
                    C8982OooO0Oo oooO0Oo = oooO0OoArr[i5];
                    oooO0OoArr[i5] = oooO0OoArr2[i7].OooO00o(cWbN6pumKk);
                    cWbN6pumKk = cWbN6pumKk.OooO00o(oooO0Oo);
                    i5 = i7;
                }
                oooO0OoArr[0] = cWbN6pumKk;
                for (int i8 = 0; i8 < i3; i8++) {
                    int i9 = iArr[i8];
                    oooOArr[i9] = oooOArr[i9].OooO0oO(oooO0OoArr[i8]);
                }
            }
        }
    }

    public final OooOOO0 OooO0Oo(OooO oooO, String str, C8986OooOO0o oooOO0o) {
        Hashtable hashtable;
        OooOOO0 OooOOOO;
        if (oooO == null || this != oooO.HISPj7KHQ7) {
            throw new IllegalArgumentException("'point' must be non-null and on this curve");
        }
        synchronized (oooO) {
            try {
                hashtable = oooO.BsUTWEAMAI;
                if (hashtable == null) {
                    hashtable = new Hashtable(4);
                    oooO.BsUTWEAMAI = hashtable;
                }
            } finally {
                while (true) {
                }
            }
        }
        synchronized (hashtable) {
            try {
                OooOOO0 oooOOO0 = (OooOOO0) hashtable.get(str);
                OooOOOO = oooOO0o.OooOOOO(oooOOO0);
                if (OooOOOO != oooOOO0) {
                    hashtable.put(str, OooOOOO);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return OooOOOO;
    }

    public abstract boolean OooO0o(int i);

    public abstract C8982OooO0Oo OooO0o0(SecureRandom secureRandom);

    public final OooO OooO0oO(BigInteger bigInteger, BigInteger bigInteger2) {
        OooO eyd3OXAZgV2 = eyd3OXAZgV(bigInteger, bigInteger2);
        if (eyd3OXAZgV2.OooO0O0(false, true)) {
            return eyd3OXAZgV2;
        }
        throw new IllegalArgumentException("Invalid point coordinates");
    }

    public abstract int OyIbF7L6XB();

    public abstract OooO R7N8DF4OVS(int i, BigInteger bigInteger);

    public abstract C8982OooO0Oo SJowARcXwM(BigInteger bigInteger);

    public HISPj7KHQ7 Wja3o2vx62(OooO[] oooOArr, int i) {
        int OyIbF7L6XB = (OyIbF7L6XB() + 7) >>> 3;
        byte[] bArr = new byte[(i * OyIbF7L6XB * 2)];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            OooO oooO = oooOArr[i3];
            byte[] byteArray = oooO.Wja3o2vx62.OooOO0O().toByteArray();
            byte[] byteArray2 = oooO.eyd3OXAZgV.OooOO0O().toByteArray();
            int i4 = 1;
            int i5 = byteArray.length > OyIbF7L6XB ? 1 : 0;
            int length = byteArray.length - i5;
            if (byteArray2.length <= OyIbF7L6XB) {
                i4 = 0;
            }
            int length2 = byteArray2.length - i4;
            int i6 = i2 + OyIbF7L6XB;
            System.arraycopy(byteArray, i5, bArr, i6 - length, length);
            i2 = i6 + OyIbF7L6XB;
            System.arraycopy(byteArray2, i4, bArr, i2 - length2, length2);
        }
        return new C8988Wja3o2vx62(this, i, OyIbF7L6XB, bArr);
    }

    public final boolean cWbN6pumKk(SJowARcXwM sJowARcXwM) {
        if (this != sJowARcXwM) {
            if (sJowARcXwM != null) {
                if (!this.HISPj7KHQ7.equals(sJowARcXwM.HISPj7KHQ7) || !this.Wja3o2vx62.OooOO0O().equals(sJowARcXwM.Wja3o2vx62.OooOO0O()) || !this.eyd3OXAZgV.OooOO0O().equals(sJowARcXwM.eyd3OXAZgV.OooOO0O())) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        return this == obj || ((obj instanceof SJowARcXwM) && cWbN6pumKk((SJowARcXwM) obj));
    }

    public OooO eyd3OXAZgV(BigInteger bigInteger, BigInteger bigInteger2) {
        return DxDJysLV5r(SJowARcXwM(bigInteger), SJowARcXwM(bigInteger2));
    }

    public final int hashCode() {
        return (this.HISPj7KHQ7.hashCode() ^ Integer.rotateLeft(this.Wja3o2vx62.OooOO0O().hashCode(), 8)) ^ Integer.rotateLeft(this.eyd3OXAZgV.OooOO0O().hashCode(), 16);
    }
}
