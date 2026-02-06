package oOOO0O0O.o0O00Oo;

import java.security.MessageDigest;
import oOOO0O0O.o000OooO.C1502DxDJysLV5r;
import oOOO0O0O.o00OO0o.C2264OooO0o0;
import oOOO0O0O.o0O0OO.C3779BsUTWEAMAI;
import oOOO0O0O.o0O0OO0O.OooO0O0;
import oOOO0O0O.o0O0OO0O.OooO0o;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0O00Oo.OooO  reason: case insensitive filesystem */
public final class C3639OooO {
    private final C1502DxDJysLV5r digestPool = C3779BsUTWEAMAI.HISPj7KHQ7(10, new C2264OooO0o0(27));
    private final OooO0O0 loadIdToSafeHash = new OooO0O0(1000);

    public final String HISPj7KHQ7(C4724BsUTWEAMAI bsUTWEAMAI) {
        String str;
        synchronized (this.loadIdToSafeHash) {
            str = (String) this.loadIdToSafeHash.HISPj7KHQ7(bsUTWEAMAI);
        }
        if (str == null) {
            Object Wja3o2vx62 = this.digestPool.Wja3o2vx62();
            C8368OooOo0o.OooOOo0(Wja3o2vx62, "Argument must not be null");
            C3647OooO0oo oooO0oo = (C3647OooO0oo) Wja3o2vx62;
            MessageDigest messageDigest = oooO0oo.o0000OO0;
            try {
                bsUTWEAMAI.HISPj7KHQ7(messageDigest);
                str = OooO0o.OooO00o(messageDigest.digest());
            } finally {
                this.digestPool.HISPj7KHQ7(oooO0oo);
            }
        }
        synchronized (this.loadIdToSafeHash) {
            this.loadIdToSafeHash.BsUTWEAMAI(bsUTWEAMAI, str);
        }
        return str;
    }
}
