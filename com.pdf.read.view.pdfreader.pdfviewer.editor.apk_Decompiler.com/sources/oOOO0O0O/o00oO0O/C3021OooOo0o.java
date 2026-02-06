package oOOO0O0O.o00oO0o;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oO0o.OooOo0o  reason: case insensitive filesystem */
public final class C3021OooOo0o implements C3065o00000o0 {
    private final C3036Oooo0oO state;

    public C3021OooOo0o(C3036Oooo0oO oooo0oO) {
        this.state = oooo0oO;
    }

    public final Object HISPj7KHQ7(C3041OoooO0O ooooO0O) {
        return this.state.getValue();
    }

    public final C3036Oooo0oO Wja3o2vx62() {
        return this.state;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3021OooOo0o) && C8255OooO0o0.OooO0o(this.state, ((C3021OooOo0o) obj).state);
    }

    public final int hashCode() {
        return this.state.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.state + ')';
    }
}
