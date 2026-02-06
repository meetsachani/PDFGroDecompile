package androidx.window.embedding;

import android.app.Activity;
import java.util.List;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OoooO0O.C0758HISPj7KHQ7;
import oOOO0O0O.o000OooO.C1505Wja3o2vx62;
import oOOO0O0O.o00o0O0.C2778OooOOOo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.window.embedding.SplitController$splitInfoList$1", f = "SplitController.kt", l = {64}, m = "invokeSuspend")
final class SplitController$splitInfoList$1 extends SuspendLambda implements Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ C2778OooOOOo this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SplitController$splitInfoList$1(C2778OooOOOo oooOOOo, Activity activity, C9872eyd3OXAZgV<? super SplitController$splitInfoList$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$activity = activity;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(C8524OooO0o0 oooO0o0, List list) {
        ((C8529R7N8DF4OVS) oooO0o0).SJowARcXwM(list);
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        SplitController$splitInfoList$1 splitController$splitInfoList$1 = new SplitController$splitInfoList$1(this.this$0, this.$activity, eyd3oxazgv);
        splitController$splitInfoList$1.L$0 = obj;
        return splitController$splitInfoList$1;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8524OooO0o0 oooO0o0 = (C8524OooO0o0) this.L$0;
            cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(oooO0o0);
            ((DxDJysLV5r) this.this$0.getClass()).cWbN6pumKk(this.$activity, new C0758HISPj7KHQ7(2), cwbn6pumkk);
            AnonymousClass2 r3 = new Function0<Unit>(this.this$0, cwbn6pumkk) {
                final /* synthetic */ C1505Wja3o2vx62 $listener;
                final /* synthetic */ C2778OooOOOo this$0;

                {
                    this.$listener = r2;
                }

                public final void invoke() {
                    ((DxDJysLV5r) this.this$0.getClass()).OyIbF7L6XB(this.$listener);
                }
            };
            this.label = 1;
            if (kotlinx.coroutines.channels.Wja3o2vx62.eyd3OXAZgV(oooO0o0, r3, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8524OooO0o0 oooO0o0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SplitController$splitInfoList$1) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
