package androidx.compose.ui.text.font;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0000oOo.C1360SJowARcXwM;
import oOOO0O0O.o0000oOo.C1363eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.ui.text.font.AsyncFontListLoader$loadWithTimeoutOrNull$2", f = "FontListFontFamilyTypefaceAdapter.kt", l = {305}, m = "invokeSuspend")
final class AsyncFontListLoader$loadWithTimeoutOrNull$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Object>, Object> {
    final /* synthetic */ C1360SJowARcXwM $this_loadWithTimeoutOrNull;
    int label;
    final /* synthetic */ C1363eyd3OXAZgV this$0;

    public AsyncFontListLoader$loadWithTimeoutOrNull$2(C1363eyd3OXAZgV eyd3oxazgv, C1360SJowARcXwM sJowARcXwM, C9872eyd3OXAZgV<? super AsyncFontListLoader$loadWithTimeoutOrNull$2> eyd3oxazgv2) {
        super(2, eyd3oxazgv2);
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new AsyncFontListLoader$loadWithTimeoutOrNull$2(this.this$0, (C1360SJowARcXwM) null, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Object obj2 = null;
            this.this$0.getClass();
            this.label = 1;
            obj2.getClass();
            throw new IllegalArgumentException("Unknown font type: null");
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<Object> eyd3oxazgv) {
        return ((AsyncFontListLoader$loadWithTimeoutOrNull$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
