package oOOO0O0O.o000OO;

import androidx.compose.ui.input.pointer.Wja3o2vx62;
import kotlin.jvm.functions.Function1;

/* renamed from: oOOO0O0O.o000OO.OooOOOo  reason: case insensitive filesystem */
public final class C1418OooOOOo implements OooOOO {
    private boolean disallowIntercept;
    public Function1 o0000OO0;
    private final OooOOO0 pointerInputFilter = new Wja3o2vx62(this);
    private C1421OooOOoo requestDisallowInterceptTouchEvent;

    public final void OooO0O0(C1421OooOOoo oooOOoo) {
        C1421OooOOoo oooOOoo2 = this.requestDisallowInterceptTouchEvent;
        if (oooOOoo2 != null) {
            oooOOoo2.HISPj7KHQ7((C1418OooOOOo) null);
        }
        this.requestDisallowInterceptTouchEvent = oooOOoo;
        if (oooOOoo != null) {
            oooOOoo.HISPj7KHQ7(this);
        }
    }

    public final OooOOO0 Oooo0OO() {
        return this.pointerInputFilter;
    }

    public final boolean R7N8DF4OVS() {
        return this.disallowIntercept;
    }

    public final void SJowARcXwM(boolean z) {
        this.disallowIntercept = z;
    }
}
