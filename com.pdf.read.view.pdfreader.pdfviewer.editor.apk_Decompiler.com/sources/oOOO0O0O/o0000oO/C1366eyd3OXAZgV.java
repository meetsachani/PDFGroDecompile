package oOOO0O0O.o0000oo;

import androidx.compose.runtime.BsUTWEAMAI;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;

/* renamed from: oOOO0O0O.o0000oo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C1366eyd3OXAZgV implements C1365Wja3o2vx62 {
    private final C3036Oooo0oO inputMode$delegate;
    private final Function1<C1364HISPj7KHQ7, Boolean> onRequestInputModeChange;

    public C1366eyd3OXAZgV(Function1 function1, int i) {
        this.onRequestInputModeChange = function1;
        this.inputMode$delegate = BsUTWEAMAI.cWbN6pumKk(new C1364HISPj7KHQ7(i), C3031Oooo00o.o0000Oo);
    }

    public final int HISPj7KHQ7() {
        return ((C1364HISPj7KHQ7) this.inputMode$delegate.getValue()).eyd3OXAZgV();
    }

    public final void Wja3o2vx62(int i) {
        this.inputMode$delegate.setValue(new C1364HISPj7KHQ7(i));
    }
}
