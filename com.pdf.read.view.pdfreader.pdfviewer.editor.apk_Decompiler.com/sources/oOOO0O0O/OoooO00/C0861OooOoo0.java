package oOOO0O0O.Ooooo00;

import com.ironsource.a4;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo00.OooOoo0  reason: case insensitive filesystem */
public final class C0861OooOoo0 implements o00000O {
    private final Oooo000 animation;
    public final /* synthetic */ C0860OooOoo o0000OO0;
    private Function1<Object, Object> targetValueByState;
    private Function1<? super C0862OooOooO, ? extends C0844OooOO0O> transitionSpec;

    public C0861OooOoo0(C0860OooOoo oooOoo, Oooo000 oooo000, Function1 function1, Function1 function12) {
        C8255OooO0o0.OooOOO0(function1, "transitionSpec");
        this.o0000OO0 = oooOoo;
        this.animation = oooo000;
        this.transitionSpec = function1;
        this.targetValueByState = function12;
    }

    public final void BsUTWEAMAI(Function1 function1) {
        this.targetValueByState = function1;
    }

    public final Function1 DxDJysLV5r() {
        return this.transitionSpec;
    }

    public final void R7N8DF4OVS(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "<set-?>");
        this.transitionSpec = function1;
    }

    public final Oooo000 Wja3o2vx62() {
        return this.animation;
    }

    public final void cWbN6pumKk(C0862OooOooO oooOooO) {
        C8255OooO0o0.OooOOO0(oooOooO, a4.i);
        Object invoke = this.targetValueByState.invoke(oooOooO.HISPj7KHQ7());
        if (this.o0000OO0.HISPj7KHQ7.OooO0o0()) {
            this.animation.OyIbF7L6XB(this.targetValueByState.invoke(oooOooO.Wja3o2vx62()), invoke, (C0844OooOO0O) this.transitionSpec.invoke(oooOooO));
            return;
        }
        this.animation.OooO00o(invoke, (C0844OooOO0O) this.transitionSpec.invoke(oooOooO));
    }

    public final Function1 eyd3OXAZgV() {
        return this.targetValueByState;
    }

    public final Object getValue() {
        cWbN6pumKk(this.o0000OO0.HISPj7KHQ7.OooO0O0());
        return this.animation.getValue();
    }
}
