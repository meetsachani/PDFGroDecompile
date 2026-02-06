package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.ContentInViewModifier$onSizeChanged$1", f = "Scrollable.kt", l = {578}, m = "invokeSuspend")
final class ContentInViewModifier$onSizeChanged$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ DxDJysLV5r $adjustedBounds;
    final /* synthetic */ DxDJysLV5r $focusedBounds;
    int label;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ContentInViewModifier$onSizeChanged$1(HISPj7KHQ7 hISPj7KHQ7, DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2, C9872eyd3OXAZgV<? super ContentInViewModifier$onSizeChanged$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = hISPj7KHQ7;
        this.$focusedBounds = dxDJysLV5r;
        this.$adjustedBounds = dxDJysLV5r2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ContentInViewModifier$onSizeChanged$1(this.this$0, this.$focusedBounds, this.$adjustedBounds, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            HISPj7KHQ7 hISPj7KHQ7 = this.this$0;
            DxDJysLV5r dxDJysLV5r = this.$focusedBounds;
            DxDJysLV5r dxDJysLV5r2 = this.$adjustedBounds;
            this.label = 1;
            if (hISPj7KHQ7.OooO0o0(dxDJysLV5r, dxDJysLV5r2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ContentInViewModifier$onSizeChanged$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
