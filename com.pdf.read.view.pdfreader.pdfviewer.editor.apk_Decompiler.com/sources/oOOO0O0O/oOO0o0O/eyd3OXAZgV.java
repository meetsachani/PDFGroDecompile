package oOOO0O0O.oOO0O0o;

import java.security.PrivilegedAction;
import java.security.Security;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.ooooO0oo.C10029eyd3OXAZgV;
import org.bouncycastle.jcajce.provider.drbg.Wja3o2vx62;

public final class eyd3OXAZgV implements PrivilegedAction {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ String Wja3o2vx62;

    public /* synthetic */ eyd3OXAZgV(String str, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = str;
    }

    public final Object run() {
        switch (this.HISPj7KHQ7) {
            case 0:
                String str = this.Wja3o2vx62;
                try {
                    return (C10029eyd3OXAZgV) oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOOO0(Wja3o2vx62.class, str).newInstance();
                } catch (Exception e) {
                    throw new IllegalStateException(C3038OoooO.OooO0Oo(e, C2371HISPj7KHQ7.OooOOO0("entropy source ", str, " not created: ")), e);
                }
            case 1:
                try {
                    return Class.forName(this.Wja3o2vx62);
                } catch (Exception unused) {
                    return null;
                }
            case 2:
                try {
                    return Class.forName(this.Wja3o2vx62);
                } catch (Exception unused2) {
                    return null;
                }
            case 3:
                return Security.getProperty(this.Wja3o2vx62);
            default:
                return System.getProperty(this.Wja3o2vx62);
        }
    }
}
