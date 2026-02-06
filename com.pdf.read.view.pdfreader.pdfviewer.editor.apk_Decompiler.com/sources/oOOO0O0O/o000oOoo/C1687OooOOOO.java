package oOOO0O0O.o000oOoo;

import okhttp3.internal.http2.Settings;

/* renamed from: oOOO0O0O.o000oOoo.OooOOOO  reason: case insensitive filesystem */
public final class C1687OooOOOO {
    private final int number;
    private final Object object;

    public C1687OooOOOO(Object obj, int i) {
        this.object = obj;
        this.number = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1687OooOOOO)) {
            return false;
        }
        C1687OooOOOO oooOOOO = (C1687OooOOOO) obj;
        return this.object == oooOOOO.object && this.number == oooOOOO.number;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.object) * Settings.DEFAULT_INITIAL_WINDOW_SIZE) + this.number;
    }
}
