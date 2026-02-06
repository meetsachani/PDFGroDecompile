package oOOO0O0O.ooooO000;

import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.NoSuchPaddingException;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oOO00OO0.eyd3OXAZgV;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOo00o00.C9873BsUTWEAMAI;
import oOOO0O0O.oOo00o00.OooO;
import oOOO0O0O.oOo00o00.OooO00o;
import oOOO0O0O.ooooOoOo.C10065BsUTWEAMAI;
import oOOO0O0O.ooooOoOo.C10068R7N8DF4OVS;
import oOOO0O0O.ooooOoOo.C10071eyd3OXAZgV;
import org.bouncycastle.cms.CMSException;

/* renamed from: oOOO0O0O.ooooO000.OooO0oO  reason: case insensitive filesystem */
public final class C10014OooO0oO extends OooOOO0 {
    private OooO00o info;

    public C10014OooO0oO(OooO00o oooO00o, HISPj7KHQ7 hISPj7KHQ7, C10008BsUTWEAMAI bsUTWEAMAI) {
        super(oooO00o.OooO0OO(), hISPj7KHQ7, bsUTWEAMAI);
        OooO0o oooO0o;
        this.info = oooO00o;
        OooO OooO0Oo = oooO00o.OooO0Oo();
        boolean OooO0OO = OooO0Oo.OooO0OO();
        C8817OooO0o OooO00o = OooO0Oo.OooO00o();
        if (OooO0OO) {
            oooO0o = new OooO0o((eyd3OXAZgV) null, (BigInteger) null, C8821OooOO0.OooOO0O(OooO00o).o0000OO0);
        } else {
            C9873BsUTWEAMAI OooO00o2 = C9873BsUTWEAMAI.OooO00o(OooO00o);
            oooO0o = new OooO0o(OooO00o2.OooO0O0(), OooO00o2.OooO0OO().OooOOO0(), (byte[]) null);
        }
        this.HISPj7KHQ7 = oooO0o;
    }

    public final OooOOOO Wja3o2vx62(C10068R7N8DF4OVS r7n8df4ovs) {
        byte[] bArr = this.info.OooO00o().o0000OO0;
        HISPj7KHQ7 hISPj7KHQ7 = this.Wja3o2vx62;
        HISPj7KHQ7 hISPj7KHQ72 = this.eyd3OXAZgV;
        Key HISPj7KHQ7 = r7n8df4ovs.HISPj7KHQ7(hISPj7KHQ7, hISPj7KHQ72, bArr);
        C10071eyd3OXAZgV eyd3oxazgv = r7n8df4ovs.Wja3o2vx62;
        eyd3oxazgv.getClass();
        try {
            return new OooOOOO(new C10065BsUTWEAMAI(new R7N8DF4OVS(eyd3oxazgv, hISPj7KHQ72, HISPj7KHQ7, false, 20).OooO00o()));
        } catch (NoSuchAlgorithmException e) {
            throw new CMSException("can't find algorithm.", e);
        } catch (InvalidKeyException e2) {
            throw new CMSException("key invalid in message.", e2);
        } catch (NoSuchProviderException e3) {
            throw new CMSException("can't find provider.", e3);
        } catch (NoSuchPaddingException e4) {
            throw new CMSException("required padding not supported.", e4);
        } catch (InvalidAlgorithmParameterException e5) {
            throw new CMSException("algorithm parameters invalid.", e5);
        } catch (InvalidParameterSpecException e6) {
            throw new CMSException("MAC algorithm parameter spec invalid.", e6);
        }
    }
}
