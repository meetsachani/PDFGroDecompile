package oOOO0O0O.ooooO0oo;

import oOOO0O0O.oOO00Ooo.C8939OooO00o;
import oOOO0O0O.oOO00o0.OooO00o;
import oOOO0O0O.oOO00oOO.C8962Wja3o2vx62;
import oOOO0O0O.oOO00oOO.C8963eyd3OXAZgV;

public final class BsUTWEAMAI implements C10027HISPj7KHQ7 {
    private final C8939OooO00o digest;
    private final byte[] nonce;
    private final byte[] personalizationString;
    private final int securityStrength;

    public BsUTWEAMAI(OooO00o oooO00o, byte[] bArr, byte[] bArr2, int i) {
        this.digest = oooO00o;
        this.nonce = bArr;
        this.personalizationString = bArr2;
        this.securityStrength = i;
    }

    public final C8963eyd3OXAZgV HISPj7KHQ7(C10028Wja3o2vx62 wja3o2vx62) {
        return new C8962Wja3o2vx62(this.digest, this.securityStrength, wja3o2vx62, this.personalizationString, this.nonce);
    }

    public final String getAlgorithm() {
        return "HASH-DRBG-" + R7N8DF4OVS.HISPj7KHQ7(this.digest);
    }
}
