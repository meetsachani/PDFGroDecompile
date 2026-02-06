package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;
import oOOO0O0O.OooooO0.C0908OooO;
import oOOO0O0O.OooooO0.C0911OooO0OO;
import oOOO0O0O.OooooO0.C0919OooOO0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2", f = "Scrollable.kt", l = {412}, m = "invokeSuspend")
final class ScrollingLogic$doFlingAnimation$2 extends SuspendLambda implements Function2<C0908OooO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ long $available;
    final /* synthetic */ Ref$LongRef $result;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ C0292OooO0Oo this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ScrollingLogic$doFlingAnimation$2(C0292OooO0Oo oooO0Oo, Ref$LongRef ref$LongRef, long j, C9872eyd3OXAZgV<? super ScrollingLogic$doFlingAnimation$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = oooO0Oo;
        this.$result = ref$LongRef;
        this.$available = j;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ScrollingLogic$doFlingAnimation$2 scrollingLogic$doFlingAnimation$2 = new ScrollingLogic$doFlingAnimation$2(this.this$0, this.$result, this.$available, eyd3oxazgv);
        scrollingLogic$doFlingAnimation$2.L$0 = obj;
        return scrollingLogic$doFlingAnimation$2;
    }

    public final Object invokeSuspend(Object obj) {
        C0292OooO0Oo oooO0Oo;
        C0292OooO0Oo oooO0Oo2;
        Ref$LongRef ref$LongRef;
        long j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            ScrollingLogic$doFlingAnimation$2$outerScopeScroll$1 scrollingLogic$doFlingAnimation$2$outerScopeScroll$1 = new ScrollingLogic$doFlingAnimation$2$outerScopeScroll$1(this.this$0, (C0908OooO) this.L$0);
            oooO0Oo2 = this.this$0;
            C0919OooOO0o oooOO0o = new C0919OooOO0o(oooO0Oo2, scrollingLogic$doFlingAnimation$2$outerScopeScroll$1);
            Ref$LongRef ref$LongRef2 = this.$result;
            long j2 = this.$available;
            C0911OooO0OO eyd3OXAZgV = oooO0Oo2.eyd3OXAZgV();
            long j3 = ref$LongRef2.element;
            float cWbN6pumKk = oooO0Oo2.cWbN6pumKk(oooO0Oo2.OooO00o(j2));
            this.L$0 = oooO0Oo2;
            this.L$1 = oooO0Oo2;
            this.L$2 = ref$LongRef2;
            this.J$0 = j3;
            this.label = 1;
            obj = ((eyd3OXAZgV) eyd3OXAZgV).HISPj7KHQ7(oooOO0o, cWbN6pumKk, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            ref$LongRef = ref$LongRef2;
            oooO0Oo = oooO0Oo2;
            j = j3;
        } else if (i == 1) {
            j = this.J$0;
            ref$LongRef = (Ref$LongRef) this.L$2;
            oooO0Oo2 = (C0292OooO0Oo) this.L$1;
            oooO0Oo = (C0292OooO0Oo) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ref$LongRef.element = oooO0Oo2.OooO0o0(j, oooO0Oo.cWbN6pumKk(((Number) obj).floatValue()));
        return Unit.INSTANCE;
    }

    public final Object invoke(C0908OooO oooO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ScrollingLogic$doFlingAnimation$2) create(oooO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
