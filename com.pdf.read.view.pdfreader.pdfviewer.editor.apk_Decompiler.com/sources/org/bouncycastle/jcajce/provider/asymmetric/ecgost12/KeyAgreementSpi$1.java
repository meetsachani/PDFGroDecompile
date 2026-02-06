package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import java.security.InvalidKeyException;
import oOOO0O0O.oOO0O00o.C8970HISPj7KHQ7;

class KeyAgreementSpi$1 extends InvalidKeyException {
    final /* synthetic */ C8970HISPj7KHQ7 this$0;
    final /* synthetic */ Exception val$e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public KeyAgreementSpi$1(C8970HISPj7KHQ7 hISPj7KHQ7, String str, Exception exc) {
        super(str);
        this.val$e = exc;
    }

    public Throwable getCause() {
        return this.val$e;
    }
}
