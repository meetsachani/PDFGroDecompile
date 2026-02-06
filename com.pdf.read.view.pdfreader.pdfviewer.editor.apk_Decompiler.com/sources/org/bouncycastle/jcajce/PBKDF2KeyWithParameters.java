package org.bouncycastle.jcajce;

import javax.crypto.interfaces.PBEKey;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO00Ooo.C8947Wja3o2vx62;

public class PBKDF2KeyWithParameters extends PBKDF2Key implements PBEKey {
    private final int iterationCount;
    private final byte[] salt;

    public PBKDF2KeyWithParameters(char[] cArr, C8947Wja3o2vx62 wja3o2vx62, byte[] bArr, int i) {
        super(cArr, wja3o2vx62);
        this.salt = C3607eyd3OXAZgV.OooO0o(bArr);
        this.iterationCount = i;
    }

    public int getIterationCount() {
        return this.iterationCount;
    }

    public byte[] getSalt() {
        return this.salt;
    }
}
