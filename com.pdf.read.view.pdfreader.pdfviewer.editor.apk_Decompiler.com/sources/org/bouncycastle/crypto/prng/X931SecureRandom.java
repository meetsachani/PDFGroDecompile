package org.bouncycastle.crypto.prng;

import java.security.SecureRandom;
import oOOO0O0O.ooooO0oo.cWbN6pumKk;

public class X931SecureRandom extends SecureRandom {
    private final cWbN6pumKk drbg;
    private final boolean predictionResistant;
    private final SecureRandom randomSource;

    public X931SecureRandom(SecureRandom secureRandom, cWbN6pumKk cwbn6pumkk, boolean z) {
        this.randomSource = secureRandom;
        this.predictionResistant = z;
    }

    public byte[] generateSeed(int i) {
        throw null;
    }

    public void nextBytes(byte[] bArr) {
        synchronized (this) {
            throw null;
        }
    }

    public void setSeed(long j) {
        synchronized (this) {
            try {
                SecureRandom secureRandom = this.randomSource;
                if (secureRandom != null) {
                    secureRandom.setSeed(j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setSeed(byte[] bArr) {
        synchronized (this) {
            try {
                SecureRandom secureRandom = this.randomSource;
                if (secureRandom != null) {
                    secureRandom.setSeed(bArr);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
