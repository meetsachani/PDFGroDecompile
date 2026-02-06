package oOOO0O0O.o0Ooo;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

public abstract class o000OOo0 implements C5250o000OO0o {
    public boolean equals(Object obj) {
        if (!(obj instanceof C5250o000OO0o)) {
            return false;
        }
        C5250o000OO0o o000oo0o = (C5250o000OO0o) obj;
        return getCount() == o000oo0o.getCount() && C4651Wja3o2vx62.OooOo00(getElement(), o000oo0o.getElement());
    }

    public int hashCode() {
        Object element = getElement();
        return (element == null ? 0 : element.hashCode()) ^ getCount();
    }

    public String toString() {
        String valueOf = String.valueOf(getElement());
        int count = getCount();
        return count == 1 ? valueOf : OooOOO0.OyIbF7L6XB(valueOf, " x ", count);
    }
}
