package oOOO0O0O.o00oO0o;

import kotlin.jvm.functions.Function1;

/* renamed from: oOOO0O0O.o00oO0o.OoooOoO  reason: case insensitive filesystem */
public final class C3046OoooOoO {
    private boolean canOverride = true;
    private final C2998OooO compositionLocal;
    private final Function1<C3007OooOO0, Object> compute;
    private final boolean explicitNull;
    private final boolean isDynamic;
    private final oo0o0Oo mutationPolicy;
    private final Object providedValue;
    private final C3036Oooo0oO state;

    public C3046OoooOoO(C2998OooO oooO, Object obj, boolean z, oo0o0Oo oo0o0oo, C3036Oooo0oO oooo0oO, Function1 function1, boolean z2) {
        this.compositionLocal = oooO;
        this.explicitNull = z;
        this.mutationPolicy = oo0o0oo;
        this.state = oooo0oO;
        this.compute = function1;
        this.isDynamic = z2;
        this.providedValue = obj;
    }

    public final oo0o0Oo BsUTWEAMAI() {
        return this.mutationPolicy;
    }

    public final Object DxDJysLV5r() {
        if (this.explicitNull) {
            return null;
        }
        C3036Oooo0oO oooo0oO = this.state;
        if (oooo0oO != null) {
            return oooo0oO.getValue();
        }
        Object obj = this.providedValue;
        if (obj != null) {
            return obj;
        }
        C3000OooO0O0.BsUTWEAMAI("Unexpected form of a provided value");
        throw null;
    }

    public final boolean HISPj7KHQ7() {
        return this.canOverride;
    }

    public final boolean OooO00o() {
        return (this.explicitNull || this.providedValue != null) && !this.isDynamic;
    }

    public final boolean OyIbF7L6XB() {
        return this.isDynamic;
    }

    public final C3036Oooo0oO R7N8DF4OVS() {
        return this.state;
    }

    public final void SJowARcXwM() {
        this.canOverride = false;
    }

    public final C2998OooO Wja3o2vx62() {
        return this.compositionLocal;
    }

    public final Object cWbN6pumKk() {
        return this.providedValue;
    }

    public final Function1 eyd3OXAZgV() {
        return this.compute;
    }
}
