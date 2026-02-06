package oOOO0O0O.oOo00Oo0;

import java.util.Arrays;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.oOo00Oo0.o000Oo00  reason: case insensitive filesystem */
public abstract class C9844o000Oo00 implements o000OOo0 {
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o000OOo0)) {
            return false;
        }
        o000OOo0 o000ooo0 = (o000OOo0) obj;
        return C9591OooOO0o.OooO0oo(getRowKey(), o000ooo0.getRowKey()) && C9591OooOO0o.OooO0oo(getColumnKey(), o000ooo0.getColumnKey()) && C9591OooOO0o.OooO0oo(getValue(), o000ooo0.getValue());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{getRowKey(), getColumnKey(), getValue()});
    }

    public String toString() {
        return "(" + getRowKey() + "," + getColumnKey() + ")=" + getValue();
    }
}
