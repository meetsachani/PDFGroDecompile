package oOOO0O0O.oOo00oO0;

import oOOO0O0O.oO0OO0oO.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oOo00oO0.OooO00o  reason: case insensitive filesystem */
public abstract class C9893OooO00o implements OooO0O0 {
    public int compareTo(@NotNull Object obj) {
        C8255OooO0o0.OooOOO0(obj, "other");
        if (!(obj instanceof C9893OooO00o)) {
            return -1;
        }
        return C8255OooO0o0.OooOOo(((C9893OooO00o) obj).getPriority(), getPriority());
    }

    public abstract int getPriority();
}
