package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.security.InvalidKeyException;
import javax.crypto.BadPaddingException;
import oOOO0O0O.oOO0O0OO.Wja3o2vx62;

class BaseCipherSpi$1 extends InvalidKeyException {
    final /* synthetic */ Wja3o2vx62 this$0;
    final /* synthetic */ BadPaddingException val$e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BaseCipherSpi$1(Wja3o2vx62 wja3o2vx62, String str, BadPaddingException badPaddingException) {
        super(str);
        this.val$e = badPaddingException;
    }

    public synchronized Throwable getCause() {
        return this.val$e;
    }
}
