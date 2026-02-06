package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.Wja3o2vx62;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.Ooooooo.C1062DxDJysLV5r;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.o0000o0O.OooOOO0;
import oOOO0O0O.o0000oo0.C1377OooO0oO;
import oOOO0O0O.o00O0O.C2062OooO0o0;
import oOOO0O0O.o00O0O.OooO;
import oOOO0O0O.o00O0O.OooO0O0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1$1", f = "CoreTextField.kt", l = {298}, m = "invokeSuspend")
public final class CoreTextFieldKt$CoreTextField$focusModifier$1$1$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C1062DxDJysLV5r $bringIntoViewRequester;
    final /* synthetic */ OooO $layoutResult;
    final /* synthetic */ C1377OooO0oO $offsetMapping;
    final /* synthetic */ OooO0o $state;
    final /* synthetic */ Wja3o2vx62 $value;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$CoreTextField$focusModifier$1$1$1(C1062DxDJysLV5r dxDJysLV5r, Wja3o2vx62 wja3o2vx62, OooO0o oooO0o, OooO oooO, C1377OooO0oO oooO0oO, C9872eyd3OXAZgV<? super CoreTextFieldKt$CoreTextField$focusModifier$1$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$bringIntoViewRequester = dxDJysLV5r;
        this.$value = wja3o2vx62;
        this.$state = oooO0o;
        this.$layoutResult = oooO;
        this.$offsetMapping = oooO0oO;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1(this.$bringIntoViewRequester, this.$value, this.$state, this.$layoutResult, this.$offsetMapping, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            C1062DxDJysLV5r dxDJysLV5r = this.$bringIntoViewRequester;
            Wja3o2vx62 wja3o2vx62 = this.$value;
            OooO0O0 OooO0oo = this.$state.OooO0oo();
            OooOO0O cWbN6pumKk = this.$layoutResult.cWbN6pumKk();
            C1377OooO0oO oooO0oO = this.$offsetMapping;
            this.label = 1;
            int DxDJysLV5r = OooOOO0.DxDJysLV5r(wja3o2vx62.BsUTWEAMAI());
            ((C1303OooOO0o) oooO0oO).getClass();
            Object HISPj7KHQ7 = ((androidx.compose.foundation.relocation.Wja3o2vx62) dxDJysLV5r).HISPj7KHQ7(DxDJysLV5r < cWbN6pumKk.OyIbF7L6XB().OooO00o().length() ? cWbN6pumKk.eyd3OXAZgV(DxDJysLV5r) : DxDJysLV5r != 0 ? cWbN6pumKk.eyd3OXAZgV(DxDJysLV5r - 1) : new DxDJysLV5r(0.0f, 0.0f, 1.0f, (float) ((int) (C2062OooO0o0.HISPj7KHQ7(OooO0oo.SJowARcXwM(), OooO0oo.HISPj7KHQ7(), OooO0oo.Wja3o2vx62(), C2062OooO0o0.EmptyTextReplacement, 1) & 4294967295L))), this);
            if (HISPj7KHQ7 != coroutineSingletons) {
                HISPj7KHQ7 = Unit.INSTANCE;
            }
            if (HISPj7KHQ7 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((CoreTextFieldKt$CoreTextField$focusModifier$1$1$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
