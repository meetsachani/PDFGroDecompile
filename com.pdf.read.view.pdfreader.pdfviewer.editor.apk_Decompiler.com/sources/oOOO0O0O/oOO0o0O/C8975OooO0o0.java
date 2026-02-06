package oOOO0O0O.oOO0O0o;

import java.io.InputStream;
import java.net.URL;
import java.security.AccessController;
import oOOO0O0O.o0ooO00o.C6683Wja3o2vx62;
import oOOO0O0O.ooooO0oo.C10028Wja3o2vx62;
import oOOO0O0O.ooooO0oo.C10029eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0O0o.OooO0o0  reason: case insensitive filesystem */
public final class C8975OooO0o0 implements C10029eyd3OXAZgV {
    /* access modifiers changed from: private */
    public final InputStream seedStream;

    public C8975OooO0o0(URL url) {
        this.seedStream = (InputStream) AccessController.doPrivileged(new C6683Wja3o2vx62(url, 1));
    }

    public final C10028Wja3o2vx62 get(int i) {
        return new C8974OooO0Oo(this, i);
    }
}
