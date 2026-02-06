package oOOO0O0O.o0o00oo0;

import okhttp3.internal.http2.Settings;

/* renamed from: oOOO0O0O.o0o00oo0.OooOo0o  reason: case insensitive filesystem */
public final class C6124OooOo0o {
    private final int number;
    private final Object object;

    public C6124OooOo0o(Object obj, int i) {
        this.object = obj;
        this.number = i;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C6124OooOo0o)) {
            return false;
        }
        C6124OooOo0o oooOo0o = (C6124OooOo0o) obj;
        return this.object == oooOo0o.object && this.number == oooOo0o.number;
    }

    public int hashCode() {
        return (System.identityHashCode(this.object) * Settings.DEFAULT_INITIAL_WINDOW_SIZE) + this.number;
    }
}
