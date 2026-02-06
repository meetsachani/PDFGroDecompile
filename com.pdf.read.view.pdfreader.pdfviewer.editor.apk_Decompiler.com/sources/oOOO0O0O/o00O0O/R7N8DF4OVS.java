package oOOO0O0O.o00O0O;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0000oo0.C1371OooO00o;
import oOOO0O0O.o0000oo0.C1374OooO0Oo;
import oOOO0O0O.o0000oo0.C1376OooO0o0;
import oOOO0O0O.o0000oo0.C1388OyIbF7L6XB;

public final class R7N8DF4OVS {
    /* access modifiers changed from: private */
    public static final R7N8DF4OVS Default = new R7N8DF4OVS();
    private final boolean autoCorrect = true;
    private final int capitalization;
    private final int imeAction;
    private final int keyboardType;

    public R7N8DF4OVS() {
        int Wja3o2vx62 = C1374OooO0Oo.None;
        int SJowARcXwM = C1376OooO0o0.Text;
        int HISPj7KHQ7 = C1388OyIbF7L6XB.Default;
        this.capitalization = Wja3o2vx62;
        this.keyboardType = SJowARcXwM;
        this.imeAction = HISPj7KHQ7;
    }

    public final C1371OooO00o Wja3o2vx62(boolean z) {
        return new C1371OooO00o(this.capitalization, z, this.autoCorrect, this.keyboardType, this.imeAction);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R7N8DF4OVS)) {
            return false;
        }
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) obj;
        return C1374OooO0Oo.BsUTWEAMAI(this.capitalization, r7n8df4ovs.capitalization) && this.autoCorrect == r7n8df4ovs.autoCorrect && C1376OooO0o0.OooO00o(this.keyboardType, r7n8df4ovs.keyboardType) && C1388OyIbF7L6XB.OyIbF7L6XB(this.imeAction, r7n8df4ovs.imeAction);
    }

    public final int hashCode() {
        return Integer.hashCode(this.imeAction) + C0810OooO0o.Wja3o2vx62(this.keyboardType, C0810OooO0o.R7N8DF4OVS(Integer.hashCode(this.capitalization) * 31, 31, this.autoCorrect), 31);
    }

    public final String toString() {
        return "KeyboardOptions(capitalization=" + C1374OooO0Oo.R7N8DF4OVS(this.capitalization) + ", autoCorrect=" + this.autoCorrect + ", keyboardType=" + C1376OooO0o0.OooO0O0(this.keyboardType) + ", imeAction=" + C1388OyIbF7L6XB.OooO00o(this.imeAction) + ')';
    }
}
