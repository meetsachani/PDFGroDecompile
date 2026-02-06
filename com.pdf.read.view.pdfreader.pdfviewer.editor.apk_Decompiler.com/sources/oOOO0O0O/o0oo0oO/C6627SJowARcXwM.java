package oOOO0O0O.o0oo0oo;

import com.ironsource.d9;
import oOOO0O0O.OoooOoo.C0810OooO0o;

/* renamed from: oOOO0O0O.o0oo0oo.SJowARcXwM  reason: case insensitive filesystem */
public final class C6627SJowARcXwM extends C6622OooO00o {
    public double o0000OO;
    public double o0000OO0;
    public double o0000OOO;
    public double o0000OOo;

    public final double getHeight() {
        return this.o0000OOo;
    }

    public final double getWidth() {
        return this.o0000OOO;
    }

    public final double getX() {
        return this.o0000OO0;
    }

    public final double getY() {
        return this.o0000OO;
    }

    public final boolean isEmpty() {
        return this.o0000OOO <= 0.0d || this.o0000OOo <= 0.0d;
    }

    public final int outcode(double d, double d2) {
        int i;
        double d3 = this.o0000OOO;
        if (d3 <= 0.0d) {
            i = 5;
        } else {
            double d4 = this.o0000OO0;
            i = d < d4 ? 1 : d > d4 + d3 ? 4 : 0;
        }
        double d5 = this.o0000OOo;
        if (d5 <= 0.0d) {
            return i | 10;
        }
        double d6 = this.o0000OO;
        return d2 < d6 ? i | 2 : d2 > d6 + d5 ? i | 8 : i;
    }

    public final void setRect(double d, double d2, double d3, double d4) {
        this.o0000OO0 = d;
        this.o0000OO = d2;
        this.o0000OOO = d3;
        this.o0000OOo = d4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        C0810OooO0o.OooOOo0(C6627SJowARcXwM.class, sb, "[x=");
        sb.append(this.o0000OO0);
        sb.append(",y=");
        sb.append(this.o0000OO);
        sb.append(",width=");
        sb.append(this.o0000OOO);
        sb.append(",height=");
        sb.append(this.o0000OOo);
        sb.append(d9.i.e);
        return sb.toString();
    }

    public final void setRect(C6622OooO00o oooO00o) {
        this.o0000OO0 = oooO00o.getX();
        this.o0000OO = oooO00o.getY();
        this.o0000OOO = oooO00o.getWidth();
        this.o0000OOo = oooO00o.getHeight();
    }
}
