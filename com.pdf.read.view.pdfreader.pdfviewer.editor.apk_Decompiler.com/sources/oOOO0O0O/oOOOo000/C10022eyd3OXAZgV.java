package oOOO0O0O.ooooO000;

import java.io.IOException;
import oOOO0O0O.oO0oooOo.C8815OooO0OO;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOOO00oO.C9191DxDJysLV5r;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00o00.C9874DxDJysLV5r;
import oOOO0O0O.oOo00o00.C9880Wja3o2vx62;
import oOOO0O0O.oOo00o00.C9881eyd3OXAZgV;
import org.bouncycastle.cms.CMSException;

/* renamed from: oOOO0O0O.ooooO000.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C10022eyd3OXAZgV implements C9191DxDJysLV5r {
    private HISPj7KHQ7 encAlg;
    public final C9880Wja3o2vx62 o0000OO;
    public final OooOOO o0000OO0;
    private C10015OooO0oo originatorInfo;
    private C8829OooOOo0 unprotectedAttributes;

    public C10022eyd3OXAZgV(byte[] bArr) {
        int i = C10011OooO00o.HISPj7KHQ7;
        try {
            C9880Wja3o2vx62 OooO0O0 = C9880Wja3o2vx62.OooO0O0(new C8815OooO0OO(bArr).OooO0oo());
            if (OooO0O0 != null) {
                this.o0000OO = OooO0O0;
                try {
                    C9874DxDJysLV5r OooO0O02 = C9874DxDJysLV5r.OooO0O0(OooO0O0.OooO00o());
                    if (OooO0O02.OooO0OO() != null) {
                        this.originatorInfo = new C10015OooO0oo(OooO0O02.OooO0OO());
                    }
                    C8829OooOOo0 OooO0Oo = OooO0O02.OooO0Oo();
                    C9881eyd3OXAZgV OooO00o = OooO0O02.OooO00o();
                    this.encAlg = OooO00o.OooO00o();
                    this.o0000OO0 = C9591OooOO0o.OooO00o(OooO0Oo, this.encAlg, new C10008BsUTWEAMAI(this.encAlg, OooO00o.OooO0O0(), new C10018R7N8DF4OVS(OooO00o.OooO0OO().o0000OO0)));
                    this.unprotectedAttributes = OooO0O02.OooO0o0();
                } catch (ClassCastException e) {
                    throw new CMSException("Malformed content.", e);
                } catch (IllegalArgumentException e2) {
                    throw new CMSException("Malformed content.", e2);
                }
            } else {
                throw new CMSException("No content found.");
            }
        } catch (IOException e3) {
            throw new CMSException("IOException reading content.", e3);
        } catch (ClassCastException e4) {
            throw new CMSException("Malformed content.", e4);
        } catch (IllegalArgumentException e5) {
            throw new CMSException("Malformed content.", e5);
        }
    }

    public final byte[] getEncoded() {
        return this.o0000OO.getEncoded();
    }
}
