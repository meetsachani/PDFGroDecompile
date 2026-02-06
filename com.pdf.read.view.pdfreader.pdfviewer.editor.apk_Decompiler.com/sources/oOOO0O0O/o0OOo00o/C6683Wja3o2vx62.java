package oOOO0O0O.o0ooO00o;

import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URL;
import java.nio.ByteBuffer;
import java.security.PrivilegedAction;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.pqc.jcajce.provider.BouncyCastlePQCProvider;

/* renamed from: oOOO0O0O.o0ooO00o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6683Wja3o2vx62 implements PrivilegedAction {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ C6683Wja3o2vx62(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public final Object run() {
        switch (this.HISPj7KHQ7) {
            case 0:
                ByteBuffer byteBuffer = (ByteBuffer) this.Wja3o2vx62;
                Boolean bool = Boolean.FALSE;
                try {
                    Method method = byteBuffer.getClass().getMethod("cleaner", (Class[]) null);
                    method.setAccessible(true);
                    Object invoke = method.invoke(byteBuffer, (Object[]) null);
                    invoke.getClass().getMethod("clean", (Class[]) null).invoke(invoke, (Object[]) null);
                    return Boolean.TRUE;
                } catch (Exception unused) {
                    return bool;
                }
            case 1:
                try {
                    return ((URL) this.Wja3o2vx62).openStream();
                } catch (IOException unused2) {
                    throw new IllegalStateException("unable to open random source");
                }
            case 2:
                ((BouncyCastleProvider) this.Wja3o2vx62).setup();
                return null;
            default:
                ((BouncyCastlePQCProvider) this.Wja3o2vx62).setup();
                return null;
        }
    }
}
