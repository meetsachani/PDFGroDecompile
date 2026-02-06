package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.security.Signature;
import oOOO0O0O.oOO0O0Oo.C8971HISPj7KHQ7;

public final class HISPj7KHQ7 implements C8971HISPj7KHQ7 {
    public final /* synthetic */ X509CertificateImpl o0000OO0;

    public HISPj7KHQ7(X509CertificateImpl x509CertificateImpl) {
        this.o0000OO0 = x509CertificateImpl;
    }

    public final Signature HISPj7KHQ7(String str) {
        try {
            return this.o0000OO0.bcHelper.HISPj7KHQ7(str);
        } catch (Exception unused) {
            return Signature.getInstance(str);
        }
    }
}
