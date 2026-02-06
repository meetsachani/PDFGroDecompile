package androidx.compose.ui.viewinterop;

import androidx.compose.ui.input.nestedscroll.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000Ooo.C1487OooO0Oo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedFling$1", f = "AndroidViewHolder.android.kt", l = {470, 475}, m = "invokeSuspend")
final class AndroidViewHolder$onNestedFling$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ boolean $consumed;
    final /* synthetic */ long $viewVelocity;
    int label;
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidViewHolder$onNestedFling$1(boolean z, eyd3OXAZgV eyd3oxazgv, long j, C9872eyd3OXAZgV<? super AndroidViewHolder$onNestedFling$1> eyd3oxazgv2) {
        super(2, eyd3oxazgv2);
        this.$consumed = z;
        this.this$0 = eyd3oxazgv;
        this.$viewVelocity = j;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new AndroidViewHolder$onNestedFling$1(this.$consumed, this.this$0, this.$viewVelocity, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            if (!this.$consumed) {
                HISPj7KHQ7 cWbN6pumKk = this.this$0.dispatcher;
                int i2 = C1487OooO0Oo.HISPj7KHQ7;
                long HISPj7KHQ7 = C1487OooO0Oo.Zero;
                long j = this.$viewVelocity;
                this.label = 1;
                if (cWbN6pumKk.HISPj7KHQ7(HISPj7KHQ7, j, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                HISPj7KHQ7 cWbN6pumKk2 = this.this$0.dispatcher;
                long j2 = this.$viewVelocity;
                int i3 = C1487OooO0Oo.HISPj7KHQ7;
                long HISPj7KHQ72 = C1487OooO0Oo.Zero;
                this.label = 2;
                if (cWbN6pumKk2.HISPj7KHQ7(j2, HISPj7KHQ72, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else if (i == 1 || i == 2) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((AndroidViewHolder$onNestedFling$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
