package oOOO0O0O.oO00O;

import java.util.AbstractMap;
import java.util.Set;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.oO00O.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C7270OyIbF7L6XB extends AbstractMap {
    public final Object o0000OO;
    public final C7257DxDJysLV5r o0000OO0;

    public C7270OyIbF7L6XB(Object obj, boolean z) {
        this.o0000OO = obj;
        C7257DxDJysLV5r DxDJysLV5r = C7257DxDJysLV5r.DxDJysLV5r(obj.getClass(), z);
        this.o0000OO0 = DxDJysLV5r;
        if (!(!DxDJysLV5r.eyd3OXAZgV())) {
            throw new IllegalArgumentException();
        }
    }

    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    public final Set entrySet() {
        return new C7272SJowARcXwM(this);
    }

    public final Object get(Object obj) {
        C7260OooO00o HISPj7KHQ7;
        if ((obj instanceof String) && (HISPj7KHQ7 = this.o0000OO0.HISPj7KHQ7((String) obj)) != null) {
            return HISPj7KHQ7.eyd3OXAZgV(this.o0000OO);
        }
        return null;
    }

    public final Object put(Object obj, Object obj2) {
        String str = (String) obj;
        C7260OooO00o HISPj7KHQ7 = this.o0000OO0.HISPj7KHQ7(str);
        C8368OooOo0o.OooOOo(HISPj7KHQ7, "no field of key " + str);
        Object obj3 = this.o0000OO;
        Object eyd3OXAZgV = HISPj7KHQ7.eyd3OXAZgV(obj3);
        obj2.getClass();
        HISPj7KHQ7.cWbN6pumKk(obj3, obj2);
        return eyd3OXAZgV;
    }
}
