package org.bouncycastle.jcajce;

import java.io.IOException;
import java.security.MessageDigest;
import java.security.PublicKey;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooo0.C8886HISPj7KHQ7;
import oOOO0O0O.oO0oooo0.C8887Wja3o2vx62;
import oOOO0O0O.oOO00OOO.C8903OooO0o0;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO0OO0O.DxDJysLV5r;

public class ExternalPublicKey implements PublicKey {
    private final byte[] digest;
    private final HISPj7KHQ7 digestAlg;
    private final C8903OooO0o0 location;

    public ExternalPublicKey(PublicKey publicKey, C8903OooO0o0 oooO0o0, MessageDigest messageDigest) {
        this(oooO0o0, DxDJysLV5r.HISPj7KHQ7(messageDigest.getAlgorithm()), messageDigest.digest(publicKey.getEncoded()));
    }

    public String getAlgorithm() {
        return "ExternalKey";
    }

    public byte[] getEncoded() {
        try {
            return new OooOOO(new HISPj7KHQ7(C8886HISPj7KHQ7.OooOoO), (C8817OooO0o) new C8887Wja3o2vx62(this.location, this.digestAlg, this.digest)).SJowARcXwM();
        } catch (IOException e) {
            throw new IllegalStateException(C2371HISPj7KHQ7.SJowARcXwM(e, new StringBuilder("unable to encode composite key: ")));
        }
    }

    public String getFormat() {
        return "X.509";
    }

    public ExternalPublicKey(C8887Wja3o2vx62 wja3o2vx62) {
        this(wja3o2vx62.OooO0OO(), wja3o2vx62.OooO00o(), wja3o2vx62.OooO0O0().OooOO0o());
    }

    public ExternalPublicKey(C8903OooO0o0 oooO0o0, HISPj7KHQ7 hISPj7KHQ7, byte[] bArr) {
        this.location = oooO0o0;
        this.digestAlg = hISPj7KHQ7;
        this.digest = C3607eyd3OXAZgV.OooO0o(bArr);
    }
}
