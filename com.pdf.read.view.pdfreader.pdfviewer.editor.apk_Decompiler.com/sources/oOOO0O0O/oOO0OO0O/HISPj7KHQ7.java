package oOOO0O0O.oOO0OO0O;

import java.security.AlgorithmParameters;
import java.security.Provider;
import java.security.Security;
import java.security.Signature;
import javax.crypto.Cipher;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public final class HISPj7KHQ7 implements eyd3OXAZgV {
    private static volatile Provider bcProvider;
    public final Provider o0000OO0;

    public HISPj7KHQ7() {
        Provider provider;
        synchronized (HISPj7KHQ7.class) {
            try {
                provider = Security.getProvider(BouncyCastleProvider.PROVIDER_NAME);
                if (!(provider instanceof BouncyCastleProvider)) {
                    if (bcProvider == null) {
                        bcProvider = new BouncyCastleProvider();
                    }
                    provider = bcProvider;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.o0000OO0 = provider;
    }

    public final Signature HISPj7KHQ7(String str) {
        return Signature.getInstance(str, this.o0000OO0);
    }

    public final AlgorithmParameters OooO0O0(String str) {
        return AlgorithmParameters.getInstance(str, this.o0000OO0);
    }

    public final Cipher Wja3o2vx62(String str) {
        return Cipher.getInstance(str, this.o0000OO0);
    }
}
