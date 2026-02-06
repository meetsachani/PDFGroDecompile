package oOOO0O0O.oO0oOo00;

import oOOO0O0O.oO0oO0.cWbN6pumKk;

/* renamed from: oOOO0O0O.oO0oOo00.OooO0Oo  reason: case insensitive filesystem */
public final class C8330OooO0Oo extends cWbN6pumKk {
    public final /* synthetic */ OooO0o o0000OO0;

    public C8330OooO0Oo(OooO0o oooO0o) {
        this.o0000OO0 = oooO0o;
    }

    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return super.contains((String) obj);
    }

    public final Object get(int i) {
        String group = OooO0o.HISPj7KHQ7(this.o0000OO0).group(i);
        return group == null ? "" : group;
    }

    public final int getSize() {
        return OooO0o.HISPj7KHQ7(this.o0000OO0).groupCount() + 1;
    }

    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof String)) {
            return -1;
        }
        return super.indexOf((String) obj);
    }

    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof String)) {
            return -1;
        }
        return super.lastIndexOf((String) obj);
    }
}
