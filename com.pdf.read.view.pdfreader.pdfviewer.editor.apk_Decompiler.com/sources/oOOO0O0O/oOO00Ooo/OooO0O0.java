package oOOO0O0O.oOO00OOO;

import com.ironsource.d9;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8874R7N8DF4OVS;
import oOOO0O0O.oOOO00oO.OooO00o;

public final class OooO0O0 extends C8817OooO0o implements C8874R7N8DF4OVS {
    public int o0000OO;
    public C8817OooO0o o0000OO0;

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

    public final C8825OooOOO0 BsUTWEAMAI() {
        return new C8833OooOo00(2, 128, this.o0000OO, this.o0000OO0);
    }

    public final String toString() {
        String obj;
        String str;
        String Wja3o2vx62 = OooO00o.Wja3o2vx62();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("DistributionPointName: [");
        stringBuffer.append(Wja3o2vx62);
        int i = this.o0000OO;
        C8817OooO0o oooO0o = this.o0000OO0;
        if (i == 0) {
            obj = oooO0o.toString();
            str = "fullName";
        } else {
            obj = oooO0o.toString();
            str = "nameRelativeToCRLIssuer";
        }
        OooO00o(stringBuffer, Wja3o2vx62, str, obj);
        stringBuffer.append(d9.i.e);
        stringBuffer.append(Wja3o2vx62);
        return stringBuffer.toString();
    }
}
