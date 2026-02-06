package androidx.window.area;

import androidx.window.extensions.area.ExtensionWindowAreaStatus;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00o00oo.C2769Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.window.area.WindowAreaControllerImpl$windowAreaInfos$1", f = "WindowAreaControllerImpl.kt", l = {94}, m = "invokeSuspend")
final class WindowAreaControllerImpl$windowAreaInfos$1 extends SuspendLambda implements Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ C2769Wja3o2vx62 this$0;

    public WindowAreaControllerImpl$windowAreaInfos$1(C2769Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super WindowAreaControllerImpl$windowAreaInfos$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
    }

    private static final void invokeSuspend$lambda$0(C2769Wja3o2vx62 wja3o2vx62, C8524OooO0o0 oooO0o0, Integer num) {
        C8255OooO0o0.OooOO0o(num, "status");
        int i = C2769Wja3o2vx62.HISPj7KHQ7;
        throw null;
    }

    private static final void invokeSuspend$lambda$1(C2769Wja3o2vx62 wja3o2vx62, C8524OooO0o0 oooO0o0, ExtensionWindowAreaStatus extensionWindowAreaStatus) {
        C8255OooO0o0.OooOO0o(extensionWindowAreaStatus, "extensionWindowAreaStatus");
        int i = C2769Wja3o2vx62.HISPj7KHQ7;
        throw null;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        WindowAreaControllerImpl$windowAreaInfos$1 windowAreaControllerImpl$windowAreaInfos$1 = new WindowAreaControllerImpl$windowAreaInfos$1((C2769Wja3o2vx62) null, eyd3oxazgv);
        windowAreaControllerImpl$windowAreaInfos$1.L$0 = obj;
        return windowAreaControllerImpl$windowAreaInfos$1;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8524OooO0o0 oooO0o0 = (C8524OooO0o0) this.L$0;
            C2769Wja3o2vx62.HISPj7KHQ7();
            throw null;
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(C8524OooO0o0 oooO0o0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((WindowAreaControllerImpl$windowAreaInfos$1) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
