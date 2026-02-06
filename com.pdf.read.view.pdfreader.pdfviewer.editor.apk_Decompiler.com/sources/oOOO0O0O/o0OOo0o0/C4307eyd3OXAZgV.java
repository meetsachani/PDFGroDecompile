package oOOO0O0O.o0OOo0o0;

import android.media.MediaCodec;

/* renamed from: oOOO0O0O.o0OOo0o0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4307eyd3OXAZgV {
    private final MediaCodec.CryptoInfo frameworkCryptoInfo;
    private final MediaCodec.CryptoInfo.Pattern pattern = new MediaCodec.CryptoInfo.Pattern(0, 0);

    public C4307eyd3OXAZgV(MediaCodec.CryptoInfo cryptoInfo) {
        this.frameworkCryptoInfo = cryptoInfo;
    }

    public static void HISPj7KHQ7(C4307eyd3OXAZgV eyd3oxazgv, int i, int i2) {
        eyd3oxazgv.pattern.set(i, i2);
        eyd3oxazgv.frameworkCryptoInfo.setPattern(eyd3oxazgv.pattern);
    }
}
