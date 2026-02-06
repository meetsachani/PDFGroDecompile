package org.bouncycastle.jcajce;

import javax.crypto.interfaces.PBEKey;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

public class PKCS12KeyWithParameters extends PKCS12Key implements PBEKey {
    private final int iterationCount;
    private final byte[] salt;

    public PKCS12KeyWithParameters(char[] cArr, boolean z, byte[] bArr, int i) {
        super(cArr, z);
        this.salt = C3607eyd3OXAZgV.OooO0o(bArr);
        this.iterationCount = i;
    }

    public int getIterationCount() {
        return this.iterationCount;
    }

    public byte[] getSalt() {
        return this.salt;
    }

    public PKCS12KeyWithParameters(char[] cArr, byte[] bArr, int i) {
        super(cArr);
        this.salt = C3607eyd3OXAZgV.OooO0o(bArr);
        this.iterationCount = i;
    }
}
