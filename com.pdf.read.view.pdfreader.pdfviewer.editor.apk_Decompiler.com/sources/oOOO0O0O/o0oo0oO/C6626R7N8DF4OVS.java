package oOOO0O0O.o0oo0oo;

import com.ironsource.d9;
import oOOO0O0O.OoooOoo.C0810OooO0o;

/* renamed from: oOOO0O0O.o0oo0oo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C6626R7N8DF4OVS extends C6629cWbN6pumKk {
    public float o0000OO;
    public float o0000OO0;

    public C6626R7N8DF4OVS(float f, float f2) {
        this.o0000OO0 = f;
        this.o0000OO = f2;
    }

    public final double getX() {
        return (double) this.o0000OO0;
    }

    public final double getY() {
        return (double) this.o0000OO;
    }

    public final void setLocation(double d, double d2) {
        this.o0000OO0 = (float) d;
        this.o0000OO = (float) d2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        C0810OooO0o.OooOOo0(C6626R7N8DF4OVS.class, sb, "[x=");
        sb.append(this.o0000OO0);
        sb.append(",y=");
        sb.append(this.o0000OO);
        sb.append(d9.i.e);
        return sb.toString();
    }
}
