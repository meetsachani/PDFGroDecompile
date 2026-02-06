package oOOO0O0O.Ooooo00;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo00.OooOooo  reason: case insensitive filesystem */
public final class C0863OooOooo implements C0862OooOooO {
    private final Object initialState;
    private final Object targetState;

    public C0863OooOooo(Object obj, Object obj2) {
        this.initialState = obj;
        this.targetState = obj2;
    }

    public final Object HISPj7KHQ7() {
        return this.targetState;
    }

    public final Object Wja3o2vx62() {
        return this.initialState;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0862OooOooO) {
            C0862OooOooO oooOooO = (C0862OooOooO) obj;
            return C8255OooO0o0.OooO0o(this.initialState, oooOooO.Wja3o2vx62()) && C8255OooO0o0.OooO0o(this.targetState, oooOooO.HISPj7KHQ7());
        }
    }

    public final int hashCode() {
        Object obj = this.initialState;
        int i = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.targetState;
        if (obj2 != null) {
            i = obj2.hashCode();
        }
        return hashCode + i;
    }
}
