package oOOO0O0O.oOo0000O;

/* renamed from: oOOO0O0O.oOo0000O.o00O00o  reason: case insensitive filesystem */
public final class C9715o00O00o extends C9714o00O00Oo {
    public final boolean HISPj7KHQ7(C9716o00O00oO o00o00oo) {
        synchronized (o00o00oo) {
            try {
                if (o00o00oo.runState != 0) {
                    return false;
                }
                o00o00oo.runState = -1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Wja3o2vx62(C9716o00O00oO o00o00oo) {
        synchronized (o00o00oo) {
            o00o00oo.runState = 0;
        }
    }
}
