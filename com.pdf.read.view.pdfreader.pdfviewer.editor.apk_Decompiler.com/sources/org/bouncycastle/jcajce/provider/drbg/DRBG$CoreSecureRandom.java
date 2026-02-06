package org.bouncycastle.jcajce.provider.drbg;

import java.security.SecureRandom;

class DRBG$CoreSecureRandom extends SecureRandom {
    public DRBG$CoreSecureRandom(Object[] objArr) {
        super(objArr[1], objArr[0]);
    }
}
