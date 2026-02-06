package androidx.window.area;

import android.app.Activity;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00o00oo.C2769Wja3o2vx62;
import oOOO0O0O.o00o00oo.C2770eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.window.area.WindowAreaControllerImpl$presentContentOnWindowArea$2", f = "WindowAreaControllerImpl.kt", l = {252}, m = "invokeSuspend")
final class WindowAreaControllerImpl$presentContentOnWindowArea$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ Executor $executor;
    final /* synthetic */ C2770eyd3OXAZgV $windowAreaPresentationSessionCallback;
    int label;
    final /* synthetic */ C2769Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WindowAreaControllerImpl$presentContentOnWindowArea$2(C2769Wja3o2vx62 wja3o2vx62, Activity activity, Executor executor, C2770eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV<? super WindowAreaControllerImpl$presentContentOnWindowArea$2> eyd3oxazgv2) {
        super(2, eyd3oxazgv2);
        this.$activity = activity;
        this.$executor = executor;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new WindowAreaControllerImpl$presentContentOnWindowArea$2((C2769Wja3o2vx62) null, this.$activity, this.$executor, (C2770eyd3OXAZgV) null, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            throw null;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            Wja3o2vx62.Wja3o2vx62(obj);
            int i2 = C2769Wja3o2vx62.HISPj7KHQ7;
            throw null;
        }
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((WindowAreaControllerImpl$presentContentOnWindowArea$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
