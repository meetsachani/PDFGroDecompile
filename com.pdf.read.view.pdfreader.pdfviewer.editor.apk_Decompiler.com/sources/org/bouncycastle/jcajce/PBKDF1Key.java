package org.bouncycastle.jcajce;

import oOOO0O0O.oOO00Ooo.C8947Wja3o2vx62;

public class PBKDF1Key implements PBKDFKey {
    private final C8947Wja3o2vx62 converter;
    private final char[] password;

    public PBKDF1Key(char[] cArr, C8947Wja3o2vx62 wja3o2vx62) {
        char[] cArr2 = new char[cArr.length];
        this.password = cArr2;
        this.converter = wja3o2vx62;
        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
    }

    public String getAlgorithm() {
        return "PBKDF1";
    }

    public byte[] getEncoded() {
        return this.converter.convert(this.password);
    }

    public String getFormat() {
        return this.converter.getType();
    }

    public char[] getPassword() {
        return this.password;
    }
}
