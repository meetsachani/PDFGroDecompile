package oOOO0O0O.o00000Oo;

import android.graphics.Shader;

/* renamed from: oOOO0O0O.o00000Oo.Oooo0oO  reason: case insensitive filesystem */
public final class C1115Oooo0oO extends C1089OooO0Oo {
    private final long value;

    public C1115Oooo0oO(long j) {
        this.value = j;
    }

    public final void HISPj7KHQ7(float f, long j, OooOo oooOo) {
        long j2;
        C1086BsUTWEAMAI bsUTWEAMAI = (C1086BsUTWEAMAI) oooOo;
        bsUTWEAMAI.OooO0OO(1.0f);
        if (f == 1.0f) {
            j2 = this.value;
        } else {
            long j3 = this.value;
            j2 = OooOO0O.OyIbF7L6XB(j3, OooOO0O.OooO0O0(j3) * f);
        }
        bsUTWEAMAI.OooO0o0(j2);
        if (bsUTWEAMAI.cWbN6pumKk() != null) {
            bsUTWEAMAI.OooO((Shader) null);
        }
    }

    public final long Wja3o2vx62() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1115Oooo0oO) && OooOO0O.OooO00o(this.value, ((C1115Oooo0oO) obj).value);
    }

    public final int hashCode() {
        long j = this.value;
        int i = OooOO0O.HISPj7KHQ7;
        return Long.hashCode(j);
    }

    public final String toString() {
        return "SolidColor(value=" + OooOO0O.OooO0oO(this.value) + ')';
    }
}
