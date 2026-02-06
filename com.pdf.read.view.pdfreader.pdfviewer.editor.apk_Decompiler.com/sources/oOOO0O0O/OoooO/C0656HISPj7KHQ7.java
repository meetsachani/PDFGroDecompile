package oOOO0O0O.OoooO;

import java.util.HashMap;

/* renamed from: oOOO0O0O.OoooO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C0656HISPj7KHQ7 extends C0657R7N8DF4OVS {
    private final HashMap<Object, C0659eyd3OXAZgV> mHashMap = new HashMap<>();

    public final C0659eyd3OXAZgV OooO00o(Object obj) {
        if (this.mHashMap.containsKey(obj)) {
            return this.mHashMap.get(obj).o0000OOo;
        }
        return null;
    }

    public final Object SJowARcXwM(Object obj) {
        Object SJowARcXwM = super.SJowARcXwM(obj);
        this.mHashMap.remove(obj);
        return SJowARcXwM;
    }

    public final C0659eyd3OXAZgV Wja3o2vx62(Object obj) {
        return this.mHashMap.get(obj);
    }

    public final Object cWbN6pumKk(Object obj, Object obj2) {
        C0659eyd3OXAZgV Wja3o2vx62 = Wja3o2vx62(obj);
        if (Wja3o2vx62 != null) {
            return Wja3o2vx62.o0000OO;
        }
        this.mHashMap.put(obj, R7N8DF4OVS(obj, obj2));
        return null;
    }

    public final boolean contains(Object obj) {
        return this.mHashMap.containsKey(obj);
    }
}
