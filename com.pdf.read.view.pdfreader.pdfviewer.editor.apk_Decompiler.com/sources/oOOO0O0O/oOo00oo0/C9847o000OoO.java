package oOOO0O0O.oOo00Oo0;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.oOo00Oo0.o000OoO  reason: case insensitive filesystem */
public abstract class C9847o000OoO implements C9836o0000ooO {
    public boolean equals(Object obj) {
        if (obj instanceof C9836o0000ooO) {
            C9836o0000ooO o0000ooo = (C9836o0000ooO) obj;
            return getCount() == o0000ooo.getCount() && C9591OooOO0o.OooO0oo(getElement(), o0000ooo.getElement());
        }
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
