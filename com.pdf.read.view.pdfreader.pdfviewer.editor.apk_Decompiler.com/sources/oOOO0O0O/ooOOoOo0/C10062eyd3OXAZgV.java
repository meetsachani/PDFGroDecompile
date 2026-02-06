package oOOO0O0O.ooooOOo0;

import java.math.BigInteger;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;
import oOOO0O0O.oOOO00oO.cWbN6pumKk;

/* renamed from: oOOO0O0O.ooooOOo0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C10062eyd3OXAZgV implements C8949eyd3OXAZgV {
    private static final int DEFAULT_MINIMUM_LENGTH = 160;
    private BigInteger g;
    private BigInteger j;
    private int l;
    private int m;
    private BigInteger p;
    private BigInteger q;
    private C10058R7N8DF4OVS validation;

    public C10062eyd3OXAZgV(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, 0);
    }

    public final BigInteger BsUTWEAMAI() {
        return this.p;
    }

    public final int DxDJysLV5r() {
        return this.m;
    }

    public final BigInteger HISPj7KHQ7() {
        return this.g;
    }

    public final BigInteger R7N8DF4OVS() {
        return this.q;
    }

    public final BigInteger Wja3o2vx62() {
        return this.j;
    }

    public final C10058R7N8DF4OVS cWbN6pumKk() {
        return this.validation;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10062eyd3OXAZgV)) {
            return false;
        }
        C10062eyd3OXAZgV eyd3oxazgv = (C10062eyd3OXAZgV) obj;
        BigInteger bigInteger = this.q;
        if (bigInteger != null) {
            if (!bigInteger.equals(eyd3oxazgv.q)) {
                return false;
            }
        } else if (eyd3oxazgv.q != null) {
            return false;
        }
        return eyd3oxazgv.p.equals(this.p) && eyd3oxazgv.g.equals(this.g);
    }

    public final int eyd3OXAZgV() {
        return this.l;
    }

    public final int hashCode() {
        int hashCode = this.p.hashCode() ^ this.g.hashCode();
        BigInteger bigInteger = this.q;
        return hashCode ^ (bigInteger != null ? bigInteger.hashCode() : 0);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C10062eyd3OXAZgV(java.math.BigInteger r10, java.math.BigInteger r11, int r12) {
        /*
            r9 = this;
            r0 = 160(0xa0, float:2.24E-43)
            if (r12 != 0) goto L_0x0006
        L_0x0004:
            r5 = r0
            goto L_0x000a
        L_0x0006:
            if (r12 >= r0) goto L_0x0004
            r0 = r12
            goto L_0x0004
        L_0x000a:
            r7 = 0
            r8 = 0
            r4 = 0
            r1 = r9
            r2 = r10
            r3 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.ooooOOo0.C10062eyd3OXAZgV.<init>(java.math.BigInteger, java.math.BigInteger, int):void");
    }

    public C10062eyd3OXAZgV(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i, int i2, BigInteger bigInteger4, C10058R7N8DF4OVS r7n8df4ovs) {
        if (i2 != 0) {
            if (i2 > bigInteger.bitLength()) {
                throw new IllegalArgumentException("when l value specified, it must satisfy 2^(l-1) <= p");
            } else if (i2 < i) {
                throw new IllegalArgumentException("when l value specified, it may not be less than m value");
            }
        }
        if (i <= bigInteger.bitLength() || cWbN6pumKk.Wja3o2vx62("org.bouncycastle.dh.allow_unsafe_p_value")) {
            this.g = bigInteger2;
            this.p = bigInteger;
            this.q = bigInteger3;
            this.m = i;
            this.l = i2;
            this.j = bigInteger4;
            this.validation = r7n8df4ovs;
            return;
        }
        throw new IllegalArgumentException("unsafe p value so small specific l required");
    }
}
