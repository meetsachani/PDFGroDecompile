package oOOO0O0O.o00oo0O;

import oOOO0O0O.OoooOo0.C0772OooO00o;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;

/* renamed from: oOOO0O0O.o00oo0O.cWbN6pumKk  reason: case insensitive filesystem */
public final class C3261cWbN6pumKk {
    private static final C3261cWbN6pumKk INSTANCE = new C3261cWbN6pumKk();
    private final C0772OooO00o cache = new C0772OooO00o(20);

    public static C3261cWbN6pumKk Wja3o2vx62() {
        return INSTANCE;
    }

    public final C3203cWbN6pumKk HISPj7KHQ7(String str) {
        if (str == null) {
            return null;
        }
        return (C3203cWbN6pumKk) this.cache.get(str);
    }

    public final void eyd3OXAZgV(String str, C3203cWbN6pumKk cwbn6pumkk) {
        if (str != null) {
            this.cache.put(str, cwbn6pumkk);
        }
    }
}
