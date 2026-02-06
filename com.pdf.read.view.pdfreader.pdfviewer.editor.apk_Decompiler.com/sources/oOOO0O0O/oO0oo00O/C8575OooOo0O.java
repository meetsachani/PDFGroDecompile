package oOOO0O0O.oO0oo00O;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.o0OOO0o;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oo00O.OooOo0O  reason: case insensitive filesystem */
public final class C8575OooOo0O {
    public final C9869SJowARcXwM HISPj7KHQ7;
    @NotNull
    private final o0OOO0o[] elements;
    private int i;
    @NotNull
    private final Object[] values;

    public C8575OooOo0O(int i2, C9869SJowARcXwM sJowARcXwM) {
        this.HISPj7KHQ7 = sJowARcXwM;
        this.values = new Object[i2];
        this.elements = new o0OOO0o[i2];
    }

    public final void HISPj7KHQ7(o0OOO0o o0ooo0o, Object obj) {
        Object[] objArr = this.values;
        int i2 = this.i;
        objArr[i2] = obj;
        o0OOO0o[] o0ooo0oArr = this.elements;
        this.i = i2 + 1;
        C8255OooO0o0.OooOO0O(o0ooo0o, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        o0ooo0oArr[i2] = o0ooo0o;
    }

    public final void Wja3o2vx62(C9869SJowARcXwM sJowARcXwM) {
        int length = this.elements.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                o0OOO0o o0ooo0o = this.elements[length];
                C8255OooO0o0.OooOO0(o0ooo0o);
                o0ooo0o.Oooo0o0(this.values[length]);
                if (i2 >= 0) {
                    length = i2;
                } else {
                    return;
                }
            }
        }
    }
}
