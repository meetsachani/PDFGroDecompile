package oOOO0O0O.Ooooo00;

import androidx.compose.runtime.BsUTWEAMAI;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;

/* renamed from: oOOO0O0O.Ooooo00.OooOo0  reason: case insensitive filesystem */
public final class C0853OooOo0 {
    private final C3036Oooo0oO currentState$delegate;
    private final C3036Oooo0oO isRunning$delegate;
    private final C3036Oooo0oO targetState$delegate;

    public C0853OooOo0(Object obj) {
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this.currentState$delegate = BsUTWEAMAI.cWbN6pumKk(obj, oooo00o);
        this.targetState$delegate = BsUTWEAMAI.cWbN6pumKk(obj, oooo00o);
        this.isRunning$delegate = BsUTWEAMAI.cWbN6pumKk(Boolean.FALSE, oooo00o);
    }

    public final void BsUTWEAMAI(Boolean bool) {
        this.targetState$delegate.setValue(bool);
    }

    public final void DxDJysLV5r(boolean z) {
        this.isRunning$delegate.setValue(Boolean.valueOf(z));
    }

    public final Object HISPj7KHQ7() {
        return this.currentState$delegate.getValue();
    }

    public final Object Wja3o2vx62() {
        return this.targetState$delegate.getValue();
    }

    public final void eyd3OXAZgV(Object obj) {
        this.currentState$delegate.setValue(obj);
    }
}
