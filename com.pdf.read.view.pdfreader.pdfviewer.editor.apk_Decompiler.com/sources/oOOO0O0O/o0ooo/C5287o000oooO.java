package oOOO0O0O.o0Ooo;

import java.util.Arrays;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

/* renamed from: oOOO0O0O.o0Ooo.o000oooO  reason: case insensitive filesystem */
public abstract class C5287o000oooO implements C5280o000oo0O {
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5280o000oo0O)) {
            return false;
        }
        C5280o000oo0O o000oo0o = (C5280o000oo0O) obj;
        return C4651Wja3o2vx62.OooOo00(getRowKey(), o000oo0o.getRowKey()) && C4651Wja3o2vx62.OooOo00(getColumnKey(), o000oo0o.getColumnKey()) && C4651Wja3o2vx62.OooOo00(getValue(), o000oo0o.getValue());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{getRowKey(), getColumnKey(), getValue()});
    }

    public String toString() {
        return "(" + getRowKey() + "," + getColumnKey() + ")=" + getValue();
    }
}
