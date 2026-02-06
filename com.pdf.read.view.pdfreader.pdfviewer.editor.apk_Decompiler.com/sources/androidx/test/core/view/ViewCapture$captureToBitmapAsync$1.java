package androidx.test.core.view;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.test.core.view.ViewCapture$captureToBitmapAsync$1", f = "ViewCapture.kt", l = {110}, m = "invokeSuspend")
final class ViewCapture$captureToBitmapAsync$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Bitmap>, Object> {
    final /* synthetic */ Rect $rect;
    final /* synthetic */ View $this_captureToBitmapAsync;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ViewCapture$captureToBitmapAsync$1(View view, Rect rect, C9872eyd3OXAZgV<? super ViewCapture$captureToBitmapAsync$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_captureToBitmapAsync = view;
        this.$rect = rect;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ViewCapture$captureToBitmapAsync$1(this.$this_captureToBitmapAsync, this.$rect, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            View view = this.$this_captureToBitmapAsync;
            Rect rect = this.$rect;
            this.label = 1;
            obj = ViewCapture.HISPj7KHQ7(view, rect, this);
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

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Bitmap> eyd3oxazgv) {
        return ((ViewCapture$captureToBitmapAsync$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
