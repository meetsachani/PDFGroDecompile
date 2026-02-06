package org.bouncycastle.jcajce.provider.drbg;

import java.security.PrivilegedAction;
import java.security.SecureRandom;

public final class HISPj7KHQ7 implements PrivilegedAction {
    public final Object run() {
        try {
            return (SecureRandom) SecureRandom.class.getMethod("getInstanceStrong", (Class[]) null).invoke((Object) null, (Object[]) null);
        } catch (Exception unused) {
            return new DRBG$CoreSecureRandom(Wja3o2vx62.DxDJysLV5r());
        }
    }
}
