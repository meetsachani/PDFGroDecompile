package org.bouncycastle.crypto.prng;

import java.security.SecureRandom;
import oOOO0O0O.oOO00oOO.C8963eyd3OXAZgV;
import oOOO0O0O.ooooO0oo.C10027HISPj7KHQ7;
import oOOO0O0O.ooooO0oo.C10028Wja3o2vx62;

public class SP800SecureRandom extends SecureRandom {
    private C8963eyd3OXAZgV drbg;
    private final C10027HISPj7KHQ7 drbgProvider;
    private final C10028Wja3o2vx62 entropySource;
    private final boolean predictionResistant;
    private final SecureRandom randomSource;

    public SP800SecureRandom(SecureRandom secureRandom, C10028Wja3o2vx62 wja3o2vx62, C10027HISPj7KHQ7 hISPj7KHQ7, boolean z) {
        this.randomSource = secureRandom;
        this.entropySource = wja3o2vx62;
        this.drbgProvider = hISPj7KHQ7;
        this.predictionResistant = z;
    }

    public byte[] generateSeed(int i) {
        C10028Wja3o2vx62 wja3o2vx62 = this.entropySource;
        byte[] bArr = new byte[i];
        if (i * 8 <= wja3o2vx62.eyd3OXAZgV()) {
            System.arraycopy(wja3o2vx62.Wja3o2vx62(), 0, bArr, 0, i);
        } else {
            int eyd3OXAZgV = wja3o2vx62.eyd3OXAZgV() / 8;
            for (int i2 = 0; i2 < i; i2 += eyd3OXAZgV) {
                byte[] Wja3o2vx62 = wja3o2vx62.Wja3o2vx62();
                int i3 = i - i2;
                if (Wja3o2vx62.length <= i3) {
                    System.arraycopy(Wja3o2vx62, 0, bArr, i2, Wja3o2vx62.length);
                } else {
                    System.arraycopy(Wja3o2vx62, 0, bArr, i2, i3);
                }
            }
        }
        return bArr;
    }

    public String getAlgorithm() {
        return this.drbgProvider.getAlgorithm();
    }

    public void nextBytes(byte[] bArr) {
        synchronized (this) {
            try {
                if (this.drbg == null) {
                    this.drbg = this.drbgProvider.HISPj7KHQ7(this.entropySource);
                }
                if (this.drbg.HISPj7KHQ7(this.predictionResistant, bArr) < 0) {
                    this.drbg.Wja3o2vx62((byte[]) null);
                    this.drbg.HISPj7KHQ7(this.predictionResistant, bArr);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void reseed(byte[] bArr) {
        synchronized (this) {
            try {
                if (this.drbg == null) {
                    this.drbg = this.drbgProvider.HISPj7KHQ7(this.entropySource);
                }
                this.drbg.Wja3o2vx62(bArr);
            } catch (Throwable th) {
                throw th;
            }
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
