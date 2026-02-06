package oOOO0O0O.o0000OO;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.internal.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00oO0o.C3001OooO0OO;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000OO.OooO0oo  reason: case insensitive filesystem */
public final class C1177OooO0oo {
    private final C3036Oooo0oO active$delegate = BsUTWEAMAI.cWbN6pumKk(Boolean.TRUE, C3031Oooo00o.o0000Oo);
    private C3001OooO0OO composition = null;
    private Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> content;
    private boolean forceRecompose;
    private Object slotId;

    public C1177OooO0oo(Object obj, HISPj7KHQ7 hISPj7KHQ7) {
        this.slotId = obj;
        this.content = hISPj7KHQ7;
    }

    public final Object BsUTWEAMAI() {
        return this.slotId;
    }

    public final boolean DxDJysLV5r() {
        return this.forceRecompose;
    }

    public final boolean HISPj7KHQ7() {
        return ((Boolean) this.active$delegate.getValue()).booleanValue();
    }

    public final void OooO00o(Object obj) {
        this.slotId = obj;
    }

    public final void OyIbF7L6XB(boolean z) {
        this.forceRecompose = z;
    }

    public final void R7N8DF4OVS(boolean z) {
        this.active$delegate.setValue(Boolean.valueOf(z));
    }

    public final void SJowARcXwM(Function2 function2) {
        C8255OooO0o0.OooOOO0(function2, "<set-?>");
        this.content = function2;
    }

    public final C3001OooO0OO Wja3o2vx62() {
        return this.composition;
    }

    public final void cWbN6pumKk(C3001OooO0OO oooO0OO) {
        this.composition = oooO0OO;
    }

    public final Function2 eyd3OXAZgV() {
        return this.content;
    }
}
