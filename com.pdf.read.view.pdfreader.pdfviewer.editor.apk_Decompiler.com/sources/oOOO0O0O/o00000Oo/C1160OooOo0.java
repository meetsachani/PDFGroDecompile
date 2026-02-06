package oOOO0O0O.o00000oo;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;

/* renamed from: oOOO0O0O.o00000oo.OooOo0  reason: case insensitive filesystem */
public abstract class C1160OooOo0 {
    private Function0<Unit> invalidateListener;

    public void DxDJysLV5r(Function0 function0) {
        this.invalidateListener = function0;
    }

    public abstract void HISPj7KHQ7(C1286SJowARcXwM sJowARcXwM);

    public Function0 Wja3o2vx62() {
        return this.invalidateListener;
    }

    public final void eyd3OXAZgV() {
        Function0 Wja3o2vx62 = Wja3o2vx62();
        if (Wja3o2vx62 != null) {
            Wja3o2vx62.invoke();
        }
    }
}
