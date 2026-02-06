package oOOO0O0O.oOO00OOO;

import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOOO00oO.OooO00o;

public final class OooO0o extends C8817OooO0o {
    private final C8903OooO0o0[] names;

    public OooO0o(C8827OooOOOo oooOOOo) {
        this.names = new C8903OooO0o0[oooOOOo.size()];
        for (int i = 0; i != oooOOOo.size(); i++) {
            this.names[i] = C8903OooO0o0.OooO00o(oooOOOo.OooOOOO(i));
        }
    }

    public static OooO0o OooO00o(Object obj) {
        if (obj instanceof OooO0o) {
            return (OooO0o) obj;
        }
        if (obj != null) {
            return new OooO0o(C8827OooOOOo.OooOOO0(obj));
        }
        return null;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        return new C8862OoooOoO((C8877cWbN6pumKk[]) this.names);
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("GeneralNames:");
        String Wja3o2vx62 = OooO00o.Wja3o2vx62();
        stringBuffer.append(Wja3o2vx62);
        for (int i = 0; i != this.names.length; i++) {
            stringBuffer.append("    ");
            stringBuffer.append(this.names[i]);
            stringBuffer.append(Wja3o2vx62);
        }
        return stringBuffer.toString();
    }

    public OooO0o(C8903OooO0o0 oooO0o0) {
        this.names = new C8903OooO0o0[]{oooO0o0};
    }
}
