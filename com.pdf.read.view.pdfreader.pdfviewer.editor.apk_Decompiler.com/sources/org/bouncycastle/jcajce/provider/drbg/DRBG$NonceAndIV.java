package org.bouncycastle.jcajce.provider.drbg;

import java.security.SecureRandom;
import java.security.SecureRandomSpi;

public class DRBG$NonceAndIV extends SecureRandomSpi {
    private static final SecureRandom random = Wja3o2vx62.HISPj7KHQ7(false);

    public byte[] engineGenerateSeed(int i) {
        return random.generateSeed(i);
    }

    public void engineNextBytes(byte[] bArr) {
        random.nextBytes(bArr);
    }

    public void engineSetSeed(byte[] bArr) {
        random.setSeed(bArr);
    }
}
