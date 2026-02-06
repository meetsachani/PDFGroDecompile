package oOOO0O0O.o00O00Oo;

import android.media.MediaCodec;

/* renamed from: oOOO0O0O.o00O00Oo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C1934eyd3OXAZgV {
    private final MediaCodec.CryptoInfo frameworkCryptoInfo;
    private final MediaCodec.CryptoInfo.Pattern pattern = new MediaCodec.CryptoInfo.Pattern(0, 0);

    public C1934eyd3OXAZgV(MediaCodec.CryptoInfo cryptoInfo) {
        this.frameworkCryptoInfo = cryptoInfo;
    }

    public static void HISPj7KHQ7(C1934eyd3OXAZgV eyd3oxazgv, int i, int i2) {
        eyd3oxazgv.pattern.set(i, i2);
        eyd3oxazgv.frameworkCryptoInfo.setPattern(eyd3oxazgv.pattern);
    }
}
