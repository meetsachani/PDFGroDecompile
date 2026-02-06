package oOOO0O0O.ooooO0oo;

import java.security.SecureRandom;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO00Ooo.C8939OooO00o;
import oOOO0O0O.oOO00o0.OooO00o;
import oOOO0O0O.oOO00o0o.C8958HISPj7KHQ7;
import org.bouncycastle.crypto.prng.SP800SecureRandom;

public final class R7N8DF4OVS {
    private int entropyBitsRequired = 256;
    private final C10029eyd3OXAZgV entropySourceProvider;
    private byte[] personalizationString;
    private final SecureRandom random = null;
    private int securityStrength = 256;

    public R7N8DF4OVS(C10029eyd3OXAZgV eyd3oxazgv) {
        this.entropySourceProvider = eyd3oxazgv;
    }

    public static String HISPj7KHQ7(C8939OooO00o oooO00o) {
        String eyd3OXAZgV = oooO00o.eyd3OXAZgV();
        int indexOf = eyd3OXAZgV.indexOf(45);
        if (indexOf <= 0 || eyd3OXAZgV.startsWith("SHA3")) {
            return eyd3OXAZgV;
        }
        return eyd3OXAZgV.substring(0, indexOf) + eyd3OXAZgV.substring(indexOf + 1);
    }

    public final void DxDJysLV5r(byte[] bArr) {
        this.personalizationString = C3607eyd3OXAZgV.OooO0o(bArr);
    }

    public final SP800SecureRandom Wja3o2vx62(C8958HISPj7KHQ7 hISPj7KHQ7, byte[] bArr) {
        return new SP800SecureRandom(this.random, this.entropySourceProvider.get(this.entropyBitsRequired), new C10026DxDJysLV5r(hISPj7KHQ7, bArr, this.personalizationString, this.securityStrength), false);
    }

    public final SP800SecureRandom eyd3OXAZgV(OooO00o oooO00o, byte[] bArr, boolean z) {
        return new SP800SecureRandom(this.random, this.entropySourceProvider.get(this.entropyBitsRequired), new BsUTWEAMAI(oooO00o, bArr, this.personalizationString, this.securityStrength), z);
    }
}
