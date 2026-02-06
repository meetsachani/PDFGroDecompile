package oOOO0O0O.oO0O0O;

import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0O0O.OooOo0O  reason: case insensitive filesystem */
public final class C7709OooOo0O {
    private int index;
    @NotNull
    private final String source;

    public C7709OooOo0O(String str) {
        C8255OooO0o0.OooOOO0(str, "source");
        this.source = str;
    }

    public final String BsUTWEAMAI() {
        return this.source;
    }

    public final int DxDJysLV5r() {
        return this.index;
    }

    public final boolean HISPj7KHQ7(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "predicate");
        boolean R7N8DF4OVS = R7N8DF4OVS(function1);
        if (R7N8DF4OVS) {
            this.index++;
        }
        return R7N8DF4OVS;
    }

    public final boolean R7N8DF4OVS(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "predicate");
        return this.index < this.source.length() && ((Boolean) function1.invoke(Character.valueOf(this.source.charAt(this.index)))).booleanValue();
    }

    public final void Wja3o2vx62(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "predicate");
        if (R7N8DF4OVS(function1)) {
            while (R7N8DF4OVS(function1)) {
                this.index++;
            }
        }
    }

    public final boolean eyd3OXAZgV() {
        return this.index < this.source.length();
    }
}
