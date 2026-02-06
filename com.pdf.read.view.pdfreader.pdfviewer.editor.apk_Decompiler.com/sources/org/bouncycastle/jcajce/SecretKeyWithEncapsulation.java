package org.bouncycastle.jcajce;

import javax.crypto.SecretKey;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

public final class SecretKeyWithEncapsulation implements SecretKey {
    private final byte[] encapsulation;
    private final SecretKey secretKey;

    public SecretKeyWithEncapsulation(SecretKey secretKey2, byte[] bArr) {
        this.secretKey = secretKey2;
        this.encapsulation = C3607eyd3OXAZgV.OooO0o(bArr);
    }

    public boolean equals(Object obj) {
        return this.secretKey.equals(obj);
    }

    public String getAlgorithm() {
        return this.secretKey.getAlgorithm();
    }

    public byte[] getEncapsulation() {
        return C3607eyd3OXAZgV.OooO0o(this.encapsulation);
    }

    public byte[] getEncoded() {
        return this.secretKey.getEncoded();
    }

    public String getFormat() {
        return this.secretKey.getFormat();
    }

    public int hashCode() {
        return this.secretKey.hashCode();
    }
}
