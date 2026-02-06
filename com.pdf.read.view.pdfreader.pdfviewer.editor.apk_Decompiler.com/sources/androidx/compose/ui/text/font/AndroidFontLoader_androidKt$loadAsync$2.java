package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0000oOo.C1352OooOOOo;
import oOOO0O0O.o0000oOo.C1354OooOOo0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.ui.text.font.AndroidFontLoader_androidKt$loadAsync$2", f = "AndroidFontLoader.android.kt", l = {}, m = "invokeSuspend")
final class AndroidFontLoader_androidKt$loadAsync$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Typeface>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ C1352OooOOOo $this_loadAsync;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidFontLoader_androidKt$loadAsync$2(C1352OooOOOo oooOOOo, Context context, C9872eyd3OXAZgV<? super AndroidFontLoader_androidKt$loadAsync$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$context = context;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new AndroidFontLoader_androidKt$loadAsync$2((C1352OooOOOo) null, this.$context, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return C1354OooOOo0.HISPj7KHQ7.HISPj7KHQ7(this.$context, (C1352OooOOOo) null);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Typeface> eyd3oxazgv) {
        return ((AndroidFontLoader_androidKt$loadAsync$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
