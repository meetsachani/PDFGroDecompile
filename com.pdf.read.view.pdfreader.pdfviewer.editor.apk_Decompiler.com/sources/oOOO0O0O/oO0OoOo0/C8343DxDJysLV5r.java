package oOOO0O0O.oO0oOoO0;

import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoO0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C8343DxDJysLV5r extends C8406OyIbF7L6XB {
    @NotNull
    private final C8411eyd3OXAZgV[] nodes;

    public C8343DxDJysLV5r(C8411eyd3OXAZgV[] eyd3oxazgvArr) {
        this.nodes = eyd3oxazgvArr;
    }

    public final void BsUTWEAMAI(Throwable th) {
        R7N8DF4OVS();
    }

    public final void R7N8DF4OVS() {
        C8411eyd3OXAZgV[] eyd3oxazgvArr = this.nodes;
        int length = eyd3oxazgvArr.length;
        int i = 0;
        while (i < length) {
            C8378Oooo000 oooo000 = eyd3oxazgvArr[i].o0000OO;
            if (oooo000 != null) {
                oooo000.dispose();
                i++;
            } else {
                C8255OooO0o0.Ooooo00("handle");
                throw null;
            }
        }
    }

    public final Object invoke(Object obj) {
        Throwable th = (Throwable) obj;
        R7N8DF4OVS();
        return Unit.INSTANCE;
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.nodes + ']';
    }
}
