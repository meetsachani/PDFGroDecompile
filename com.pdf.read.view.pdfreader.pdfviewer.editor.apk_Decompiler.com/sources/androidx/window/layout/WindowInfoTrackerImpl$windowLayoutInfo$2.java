package androidx.window.layout;

import android.app.Activity;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00o0O0O.C2797DxDJysLV5r;
import oOOO0O0O.o00o0O0O.C2800eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$2", f = "WindowInfoTrackerImpl.kt", l = {63}, m = "invokeSuspend")
final class WindowInfoTrackerImpl$windowLayoutInfo$2 extends SuspendLambda implements Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ C2800eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WindowInfoTrackerImpl$windowLayoutInfo$2(C2800eyd3OXAZgV eyd3oxazgv, Activity activity, C9872eyd3OXAZgV<? super WindowInfoTrackerImpl$windowLayoutInfo$2> eyd3oxazgv2) {
        super(2, eyd3oxazgv2);
        this.$activity = activity;
    }

    private static final void invokeSuspend$lambda$0(C8524OooO0o0 oooO0o0, C2797DxDJysLV5r dxDJysLV5r) {
        ((C8529R7N8DF4OVS) oooO0o0).SJowARcXwM(dxDJysLV5r);
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        WindowInfoTrackerImpl$windowLayoutInfo$2 windowInfoTrackerImpl$windowLayoutInfo$2 = new WindowInfoTrackerImpl$windowLayoutInfo$2((C2800eyd3OXAZgV) null, this.$activity, eyd3oxazgv);
        windowInfoTrackerImpl$windowLayoutInfo$2.L$0 = obj;
        return windowInfoTrackerImpl$windowLayoutInfo$2;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8524OooO0o0 oooO0o0 = (C8524OooO0o0) this.L$0;
            throw null;
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(C8524OooO0o0 oooO0o0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((WindowInfoTrackerImpl$windowLayoutInfo$2) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
