package oOOO0O0O.o0Ooo0oO;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00O00o.C1944OooO0o0;

/* renamed from: oOOO0O0O.o0Ooo0oO.OooOoO0  reason: case insensitive filesystem */
public final class C5388OooOoO0 implements C5382OooOo {
    private static final C5382OooOo SUCCESSFULLY_COMPUTED = new C1944OooO0o0(4);
    private volatile C5382OooOo delegate;
    private Object value;

    public C5388OooOoO0(C5382OooOo oooOo) {
        this.delegate = oooOo;
    }

    public final Object get() {
        C5382OooOo oooOo = this.delegate;
        C5382OooOo oooOo2 = SUCCESSFULLY_COMPUTED;
        if (oooOo != oooOo2) {
            synchronized (this) {
                try {
                    if (this.delegate != oooOo2) {
                        Object obj = this.delegate.get();
                        this.value = obj;
                        this.delegate = oooOo2;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.value;
    }

    public final String toString() {
        Object obj = this.delegate;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == SUCCESSFULLY_COMPUTED) {
            obj = C0810OooO0o.OooOO0(new StringBuilder("<supplier that returned "), this.value, ">");
        }
        return C0810OooO0o.OooOO0(sb, obj, ")");
    }
}
