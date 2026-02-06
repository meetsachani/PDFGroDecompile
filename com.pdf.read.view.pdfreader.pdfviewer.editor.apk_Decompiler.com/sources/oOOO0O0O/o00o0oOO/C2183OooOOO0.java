package oOOO0O0O.o00O0OoO;

import java.security.Signature;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.oOO0O0Oo.C8971HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00O0OoO.OooOOO0  reason: case insensitive filesystem */
public final class C2183OooOOO0 implements C8971HISPj7KHQ7 {
    public final String o0000OO0;

    public /* synthetic */ C2183OooOOO0(String str) {
        this.o0000OO0 = str;
    }

    public static C2183OooOOO0 Wja3o2vx62(C1913OooOOOo oooOOOo) {
        String str;
        oooOOOo.OooOooo(2);
        int OooOOo = oooOOOo.OooOOo();
        int i = OooOOo >> 1;
        int OooOOo2 = ((oooOOOo.OooOOo() >> 3) & 31) | ((OooOOo & 1) << 5);
        if (i == 4 || i == 5 || i == 7) {
            str = "dvhe";
        } else if (i == 8) {
            str = "hev1";
        } else if (i != 9) {
            return null;
        } else {
            str = "avc3";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String str2 = ".0";
        sb.append(str2);
        sb.append(i);
        if (OooOOo2 >= 10) {
            str2 = ".";
        }
        sb.append(str2);
        sb.append(OooOOo2);
        return new C2183OooOOO0(sb.toString());
    }

    public static C2183OooOOO0 eyd3OXAZgV(C4643OooOoo0 oooOoo0) {
        String str;
        oooOoo0.OooOoo0(2);
        int OooOOOo = oooOoo0.OooOOOo();
        int i = OooOOOo >> 1;
        int OooOOOo2 = ((oooOoo0.OooOOOo() >> 3) & 31) | ((OooOOOo & 1) << 5);
        if (i == 4 || i == 5 || i == 7) {
            str = "dvhe";
        } else if (i == 8) {
            str = "hev1";
        } else if (i != 9) {
            return null;
        } else {
            str = "avc3";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String str2 = ".0";
        sb.append(str2);
        sb.append(i);
        if (OooOOOo2 >= 10) {
            str2 = ".";
        }
        sb.append(str2);
        sb.append(OooOOOo2);
        return new C2183OooOOO0(sb.toString());
    }

    public Signature HISPj7KHQ7(String str) {
        String str2 = this.o0000OO0;
        return str2 != null ? Signature.getInstance(str, str2) : Signature.getInstance(str);
    }
}
