package oOOO0O0O.o0O0OO0O;

import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class cWbN6pumKk implements SJowARcXwM {
    public final /* synthetic */ SJowARcXwM HISPj7KHQ7;
    private volatile Object instance;

    public cWbN6pumKk(SJowARcXwM sJowARcXwM) {
        this.HISPj7KHQ7 = sJowARcXwM;
    }

    public final Object get() {
        if (this.instance == null) {
            synchronized (this) {
                try {
                    if (this.instance == null) {
                        Object obj = this.HISPj7KHQ7.get();
                        C8368OooOo0o.OooOOo0(obj, "Argument must not be null");
                        this.instance = obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.instance;
    }
}
