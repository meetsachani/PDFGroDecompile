package org.bouncycastle.jcajce;

import oOOO0O0O.oOO00Ooo.C8947Wja3o2vx62;

public class PBKDF2Key implements PBKDFKey {
    private final C8947Wja3o2vx62 converter;
    private final char[] password;

    public PBKDF2Key(char[] cArr, C8947Wja3o2vx62 wja3o2vx62) {
        this.password = cArr == null ? null : (char[]) cArr.clone();
        this.converter = wja3o2vx62;
    }

    public String getAlgorithm() {
        return "PBKDF2";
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
