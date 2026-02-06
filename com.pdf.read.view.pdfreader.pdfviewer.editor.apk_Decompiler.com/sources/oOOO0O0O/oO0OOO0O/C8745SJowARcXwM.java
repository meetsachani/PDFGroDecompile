package oOOO0O0O.oO0ooO0O;

import kotlin.Unit;
import oOOO0O0O.oO0oO0.OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0O.SJowARcXwM  reason: case insensitive filesystem */
public abstract class C8745SJowARcXwM {
    @NotNull
    private final OooO0o arrays = new OooO0o();
    private int charsTotal;

    public final void HISPj7KHQ7(char[] cArr) {
        C8255OooO0o0.OooOOO0(cArr, "array");
        synchronized (this) {
            try {
                if (this.charsTotal + cArr.length < C8744R7N8DF4OVS.MAX_CHARS_IN_POOL) {
                    this.charsTotal += cArr.length;
                    this.arrays.addLast(cArr);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final char[] Wja3o2vx62() {
        char[] cArr;
        synchronized (this) {
            OooO0o oooO0o = this.arrays;
            cArr = null;
            char[] cArr2 = (char[]) (oooO0o.isEmpty() ? null : oooO0o.removeLast());
            if (cArr2 != null) {
                this.charsTotal -= cArr2.length;
                cArr = cArr2;
            }
        }
        return cArr == null ? new char[128] : cArr;
    }
}
