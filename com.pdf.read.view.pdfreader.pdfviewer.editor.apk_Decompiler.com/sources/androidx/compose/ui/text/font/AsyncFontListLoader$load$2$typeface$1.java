package androidx.compose.ui.text.font;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000oOo.C1360SJowARcXwM;
import oOOO0O0O.o0000oOo.C1363eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.ui.text.font.AsyncFontListLoader$load$2$typeface$1", f = "FontListFontFamilyTypefaceAdapter.kt", l = {273}, m = "invokeSuspend")
final class AsyncFontListLoader$load$2$typeface$1 extends SuspendLambda implements Function1<C9872eyd3OXAZgV<? super Object>, Object> {
    final /* synthetic */ C1360SJowARcXwM $font;
    int label;
    final /* synthetic */ C1363eyd3OXAZgV this$0;

    public AsyncFontListLoader$load$2$typeface$1(C1363eyd3OXAZgV eyd3oxazgv, C1360SJowARcXwM sJowARcXwM, C9872eyd3OXAZgV<? super AsyncFontListLoader$load$2$typeface$1> eyd3oxazgv2) {
        super(1, eyd3oxazgv2);
    }

    public final C9872eyd3OXAZgV<Unit> create(C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new AsyncFontListLoader$load$2$typeface$1(this.this$0, (C1360SJowARcXwM) null, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C1363eyd3OXAZgV eyd3oxazgv = this.this$0;
            this.label = 1;
            obj = eyd3oxazgv.eyd3OXAZgV(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(C9872eyd3OXAZgV<Object> eyd3oxazgv) {
        return ((AsyncFontListLoader$load$2$typeface$1) create(eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
