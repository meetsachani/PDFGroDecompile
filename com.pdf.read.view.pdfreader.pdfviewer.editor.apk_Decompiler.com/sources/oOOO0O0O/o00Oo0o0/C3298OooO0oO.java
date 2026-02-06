package oOOO0O0O.o00oo0o0;

import com.airbnb.lottie.Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;
import oOOO0O0O.o00oo00O.C3245DxDJysLV5r;
import oOOO0O0O.o00oo00O.C3251OooOO0o;
import oOOO0O0O.o00oo0Oo.C3275SJowARcXwM;
import oOOO0O0O.o00oo0o.C3292eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00oo0o0.OooO0oO  reason: case insensitive filesystem */
public final class C3298OooO0oO implements C3304eyd3OXAZgV {
    private final boolean hidden;
    private final int index;
    private final String name;
    private final C3275SJowARcXwM shapePath;

    public C3298OooO0oO(String str, int i, C3275SJowARcXwM sJowARcXwM, boolean z) {
        this.name = str;
        this.index = i;
        this.shapePath = sJowARcXwM;
        this.hidden = z;
    }

    public final boolean DxDJysLV5r() {
        return this.hidden;
    }

    public final C3245DxDJysLV5r HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, C3203cWbN6pumKk cwbn6pumkk, C3292eyd3OXAZgV eyd3oxazgv) {
        return new C3251OooOO0o(wja3o2vx62, eyd3oxazgv, this);
    }

    public final String Wja3o2vx62() {
        return this.name;
    }

    public final C3275SJowARcXwM eyd3OXAZgV() {
        return this.shapePath;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapePath{name=");
        sb.append(this.name);
        sb.append(", index=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.index, '}');
    }
}
