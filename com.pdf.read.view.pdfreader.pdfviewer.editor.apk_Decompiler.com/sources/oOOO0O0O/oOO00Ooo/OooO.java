package oOOO0O0O.oOO00OOO;

import com.ironsource.d9;
import com.itextpdf.text.pdf.PdfBoolean;
import oOOO0O0O.oO0oooOo.C8809BsUTWEAMAI;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8876Wja3o2vx62;
import oOOO0O0O.oO0oooOo.C8878eyd3OXAZgV;
import oOOO0O0O.oOOO00oO.OooO00o;

public final class OooO extends C8817OooO0o {
    private OooO0O0 distributionPoint;
    private boolean indirectCRL;
    private boolean onlyContainsAttributeCerts;
    private boolean onlyContainsCACerts;
    private boolean onlyContainsUserCerts;
    private C8906OooOO0o onlySomeReasons;
    private C8827OooOOOo seq;

    public static void OooO00o(StringBuffer stringBuffer, String str, String str2, String str3) {
        stringBuffer.append("    ");
        stringBuffer.append(str2);
        stringBuffer.append(":");
        stringBuffer.append(str);
        stringBuffer.append("    ");
        stringBuffer.append("    ");
        stringBuffer.append(str3);
        stringBuffer.append(str);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oOO00OOO.OooO, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r4v7, types: [oOOO0O0O.oOO00OOO.OooO0O0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r4v8, types: [oOOO0O0O.oO0oooOo.eyd3OXAZgV, oOOO0O0O.oOO00OOO.OooOO0o] */
    public static OooO OooO0O0(C8825OooOOO0 oooOOO0) {
        OooO0O0 oooO0O0;
        if (oooOOO0 == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(oooOOO0);
        ? obj = new Object();
        obj.seq = OooOOO0;
        for (int i = 0; i != OooOOO0.size(); i++) {
            C8833OooOo00 OooOOO02 = C8833OooOo00.OooOOO0(OooOOO0.OooOOOO(i));
            int i2 = OooOOO02.o0000OOO;
            if (i2 != 0) {
                C8876Wja3o2vx62 wja3o2vx62 = C8809BsUTWEAMAI.o0000OO0;
                if (i2 == 1) {
                    obj.onlyContainsUserCerts = ((C8809BsUTWEAMAI) wja3o2vx62.OooO0oo(OooOOO02, false)).OooOOO0();
                } else if (i2 == 2) {
                    obj.onlyContainsCACerts = ((C8809BsUTWEAMAI) wja3o2vx62.OooO0oo(OooOOO02, false)).OooOOO0();
                } else if (i2 == 3) {
                    C8878eyd3OXAZgV eyd3oxazgv = (C8878eyd3OXAZgV) C8878eyd3OXAZgV.o0000OO.OooO0oo(OooOOO02, false);
                    obj.onlySomeReasons = new C8878eyd3OXAZgV(eyd3oxazgv.OooOO0o(), eyd3oxazgv.Wja3o2vx62());
                } else if (i2 == 4) {
                    obj.indirectCRL = ((C8809BsUTWEAMAI) wja3o2vx62.OooO0oo(OooOOO02, false)).OooOOO0();
                } else if (i2 == 5) {
                    obj.onlyContainsAttributeCerts = ((C8809BsUTWEAMAI) wja3o2vx62.OooO0oo(OooOOO02, false)).OooOOO0();
                } else {
                    throw new IllegalArgumentException("unknown tag in IssuingDistributionPoint");
                }
            } else if (128 != OooOOO02.o0000OO) {
                throw new IllegalStateException("this method only valid for CONTEXT_SPECIFIC tags");
            } else if (OooOOO02.OooOOOo()) {
                C8825OooOOO0 BsUTWEAMAI = OooOOO02.o0000OOo.BsUTWEAMAI();
                if (BsUTWEAMAI instanceof C8833OooOo00) {
                    C8833OooOo00 oooOo00 = (C8833OooOo00) BsUTWEAMAI;
                    if (oooOo00 != null) {
                        ? obj2 = new Object();
                        int i3 = oooOo00.o0000OOO;
                        obj2.o0000OO = i3;
                        if (i3 == 0) {
                            obj2.o0000OO0 = new OooO0o((C8827OooOOOo) C8827OooOOOo.o0000OO.OooO0oo(oooOo00, false));
                            oooO0O0 = obj2;
                        } else {
                            obj2.o0000OO0 = (C8829OooOOo0) C8829OooOOo0.o0000OOO.OooO0oo(oooOo00, false);
                            oooO0O0 = obj2;
                        }
                    } else {
                        oooO0O0 = (OooO0O0) oooOo00;
                    }
                    obj.distributionPoint = oooO0O0;
                } else {
                    throw new IllegalStateException("unexpected object: ".concat(BsUTWEAMAI.getClass().getName()));
                }
            } else {
                throw new IllegalStateException("object implicit - explicit expected.");
            }
        }
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        return this.seq;
    }

    public final boolean OooO0OO() {
        return this.indirectCRL;
    }

    public final String toString() {
        String Wja3o2vx62 = OooO00o.Wja3o2vx62();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("IssuingDistributionPoint: [");
        stringBuffer.append(Wja3o2vx62);
        OooO0O0 oooO0O0 = this.distributionPoint;
        if (oooO0O0 != null) {
            OooO00o(stringBuffer, Wja3o2vx62, "distributionPoint", oooO0O0.toString());
        }
        boolean z = this.onlyContainsUserCerts;
        String str = PdfBoolean.FALSE;
        if (z) {
            OooO00o(stringBuffer, Wja3o2vx62, "onlyContainsUserCerts", z ? "true" : str);
        }
        boolean z2 = this.onlyContainsCACerts;
        if (z2) {
            OooO00o(stringBuffer, Wja3o2vx62, "onlyContainsCACerts", z2 ? "true" : str);
        }
        C8906OooOO0o oooOO0o = this.onlySomeReasons;
        if (oooOO0o != null) {
            OooO00o(stringBuffer, Wja3o2vx62, "onlySomeReasons", oooOO0o.R7N8DF4OVS());
        }
        boolean z3 = this.onlyContainsAttributeCerts;
        if (z3) {
            OooO00o(stringBuffer, Wja3o2vx62, "onlyContainsAttributeCerts", z3 ? "true" : str);
        }
        boolean z4 = this.indirectCRL;
        if (z4) {
            if (z4) {
                str = "true";
            }
            OooO00o(stringBuffer, Wja3o2vx62, "indirectCRL", str);
        }
        stringBuffer.append(d9.i.e);
        stringBuffer.append(Wja3o2vx62);
        return stringBuffer.toString();
    }
}
