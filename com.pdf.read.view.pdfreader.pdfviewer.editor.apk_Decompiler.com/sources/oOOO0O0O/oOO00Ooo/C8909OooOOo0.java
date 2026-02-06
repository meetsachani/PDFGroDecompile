package oOOO0O0O.oOO00OOO;

import java.util.Enumeration;

/* renamed from: oOOO0O0O.oOO00OOO.OooOOo0  reason: case insensitive filesystem */
public final class C8909OooOOo0 implements Enumeration {
    private final Enumeration en;

    public C8909OooOOo0(Enumeration enumeration) {
        this.en = enumeration;
    }

    public final boolean hasMoreElements() {
        return this.en.hasMoreElements();
    }

    public final Object nextElement() {
        return OooOOOO.OooO00o(this.en.nextElement());
    }
}
