package oOOO0O0O.ooooOoOo;

import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.SecretKey;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO.OyIbF7L6XB;
import oOOO0O0O.oO.SJowARcXwM;
import oOOO0O0O.oO.cWbN6pumKk;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO0OO0.eyd3OXAZgV;
import oOOO0O0O.oOO0OO0O.Wja3o2vx62;
import oOOO0O0O.oOO0o0OO.C9062HISPj7KHQ7;
import oOOO0O0O.oOO0o0OO.C9063Wja3o2vx62;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.operator.OperatorException;

/* renamed from: oOOO0O0O.ooooOoOo.cWbN6pumKk  reason: case insensitive filesystem */
public abstract class C10070cWbN6pumKk {
    public final C10071eyd3OXAZgV HISPj7KHQ7;
    public final C10071eyd3OXAZgV Wja3o2vx62;
    public final HashMap eyd3OXAZgV = new HashMap();
    private PrivateKey recipientKey;

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.ooooOoOo.DxDJysLV5r, oOOO0O0O.oOO0OO0O.Wja3o2vx62] */
    public C10070cWbN6pumKk(PrivateKey privateKey) {
        C10071eyd3OXAZgV eyd3oxazgv = new C10071eyd3OXAZgV(new Wja3o2vx62(0));
        this.HISPj7KHQ7 = eyd3oxazgv;
        this.Wja3o2vx62 = eyd3oxazgv;
        this.recipientKey = C10067HISPj7KHQ7.HISPj7KHQ7(privateKey);
    }

    public final Key HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72, byte[] bArr) {
        if (C10067HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7.OooO00o())) {
            try {
                SJowARcXwM sJowARcXwM = bArr instanceof SJowARcXwM ? (SJowARcXwM) bArr : bArr != null ? new SJowARcXwM(C8827OooOOOo.OooOOO0(bArr)) : null;
                OyIbF7L6XB OooO0O0 = sJowARcXwM.OooO0O0();
                PublicKey generatePublic = this.HISPj7KHQ7.BsUTWEAMAI(hISPj7KHQ7.OooO00o()).generatePublic(new X509EncodedKeySpec(OooO0O0.OooO0O0().getEncoded()));
                KeyAgreement DxDJysLV5r = this.HISPj7KHQ7.DxDJysLV5r(hISPj7KHQ7.OooO00o());
                DxDJysLV5r.init(this.recipientKey, new eyd3OXAZgV(OooO0O0.OooO0OO()));
                DxDJysLV5r.doPhase(generatePublic, true);
                C8812OooO oooO = oOOO0O0O.oO.HISPj7KHQ7.eyd3OXAZgV;
                SecretKey generateSecret = DxDJysLV5r.generateSecret(oooO.OooOOO());
                Cipher eyd3OXAZgV2 = this.HISPj7KHQ7.eyd3OXAZgV(oooO);
                eyd3OXAZgV2.init(4, generateSecret, new oOOO0O0O.oOO0OO0.Wja3o2vx62(OooO0O0.OooO00o(), OooO0O0.OooO0OO()));
                cWbN6pumKk OooO00o = sJowARcXwM.OooO00o();
                byte[] OooOOO0 = C3607eyd3OXAZgV.OooOOO0(OooO00o.OooO00o(), OooO00o.OooO0O0());
                C10071eyd3OXAZgV eyd3oxazgv = this.HISPj7KHQ7;
                C8812OooO OooO00o2 = hISPj7KHQ72.OooO00o();
                eyd3oxazgv.getClass();
                String str = (String) C10071eyd3OXAZgV.HISPj7KHQ7.get(OooO00o2);
                if (str == null) {
                    str = OooO00o2.OooOOO();
                }
                return eyd3OXAZgV2.unwrap(OooOOO0, str, 3);
            } catch (Exception e) {
                throw new CMSException(C3038OoooO.OooO0Oo(e, new StringBuilder("exception unwrapping key: ")), e);
            }
        } else {
            C9062HISPj7KHQ7 Wja3o2vx622 = this.HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, this.recipientKey);
            Wja3o2vx622.DxDJysLV5r();
            HashMap hashMap = this.eyd3OXAZgV;
            if (!hashMap.isEmpty()) {
                for (C8812OooO oooO2 : hashMap.keySet()) {
                    Wja3o2vx622.eyd3OXAZgV((String) hashMap.get(oooO2), oooO2);
                }
            }
            try {
                C10071eyd3OXAZgV eyd3oxazgv2 = this.HISPj7KHQ7;
                C8812OooO OooO00o3 = hISPj7KHQ72.OooO00o();
                C9063Wja3o2vx62 Wja3o2vx623 = Wja3o2vx622.Wja3o2vx62(hISPj7KHQ72, bArr);
                eyd3oxazgv2.getClass();
                return C10071eyd3OXAZgV.R7N8DF4OVS(OooO00o3, Wja3o2vx623);
            } catch (OperatorException e2) {
                throw new CMSException("exception unwrapping key: " + e2.getMessage(), e2);
            }
        }
    }
}
