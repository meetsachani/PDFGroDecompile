package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import java.security.spec.InvalidKeySpecException;
import oOOO0O0O.ooooOoOO.C10064Wja3o2vx62;

class KeyFactorySpi$1 extends InvalidKeySpecException {
    final /* synthetic */ C10064Wja3o2vx62 this$0;
    final /* synthetic */ Exception val$e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public KeyFactorySpi$1(C10064Wja3o2vx62 wja3o2vx62, String str, Exception exc) {
        super(str);
        this.val$e = exc;
    }

    public Throwable getCause() {
        return this.val$e;
    }
}
