package oOOO0O0O.ooooO0oo;

import oOOO0O0O.oOO00Ooo.C8941OooO0OO;
import oOOO0O0O.oOO00o0o.C8958HISPj7KHQ7;
import oOOO0O0O.oOO00oOO.C8961HISPj7KHQ7;
import oOOO0O0O.oOO00oOO.C8963eyd3OXAZgV;

/* renamed from: oOOO0O0O.ooooO0oo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C10026DxDJysLV5r implements C10027HISPj7KHQ7 {
    private final C8941OooO0OO hMac;
    private final byte[] nonce;
    private final byte[] personalizationString;
    private final int securityStrength;

    public C10026DxDJysLV5r(C8958HISPj7KHQ7 hISPj7KHQ7, byte[] bArr, byte[] bArr2, int i) {
        this.hMac = hISPj7KHQ7;
        this.nonce = bArr;
        this.personalizationString = bArr2;
        this.securityStrength = i;
    }

    public final C8963eyd3OXAZgV HISPj7KHQ7(C10028Wja3o2vx62 wja3o2vx62) {
        return new C8961HISPj7KHQ7(this.hMac, this.securityStrength, wja3o2vx62, this.personalizationString, this.nonce);
    }

    public final String getAlgorithm() {
        StringBuilder sb;
        String Wja3o2vx62;
        if (this.hMac instanceof C8958HISPj7KHQ7) {
            sb = new StringBuilder("HMAC-DRBG-");
            Wja3o2vx62 = R7N8DF4OVS.HISPj7KHQ7(((C8958HISPj7KHQ7) this.hMac).DxDJysLV5r());
        } else {
            sb = new StringBuilder("HMAC-DRBG-");
            Wja3o2vx62 = ((C8958HISPj7KHQ7) this.hMac).Wja3o2vx62();
        }
        sb.append(Wja3o2vx62);
        return sb.toString();
    }
}
