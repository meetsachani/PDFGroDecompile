package oOOO0O0O.o00oO0o;

import kotlin.jvm.functions.Function1;

/* renamed from: oOOO0O0O.o00oO0o.OooOOoo  reason: case insensitive filesystem */
public final class C3016OooOOoo implements C3055OoooooO {
    private final Function1<C3018OooOo0, C3019OooOo00> effect;
    private C3019OooOo00 onDispose;

    public C3016OooOOoo(Function1 function1) {
        this.effect = function1;
    }

    public final void DxDJysLV5r() {
        C3019OooOo00 oooOo00 = this.onDispose;
        if (oooOo00 != null) {
            oooOo00.dispose();
        }
        this.onDispose = null;
    }

    public final void HISPj7KHQ7() {
        this.onDispose = this.effect.invoke(C3017OooOo.InternalDisposableEffectScope);
    }

    public final void Wja3o2vx62() {
    }
}
