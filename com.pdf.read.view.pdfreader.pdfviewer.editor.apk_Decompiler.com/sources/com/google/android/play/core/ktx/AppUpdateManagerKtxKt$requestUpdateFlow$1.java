package com.google.android.play.core.ktx;

import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0Ooo0O.C5345SJowARcXwM;
import oOOO0O0O.o0Ooo0O.C5346Wja3o2vx62;
import oOOO0O0O.o0Ooo0Oo.C5353HISPj7KHQ7;
import oOOO0O0O.o0Ooo0Oo.C5355Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.google.android.play.core.ktx.AppUpdateManagerKtxKt$requestUpdateFlow$1", f = "AppUpdateManagerKtx.kt", l = {90}, m = "invokeSuspend")
final class AppUpdateManagerKtxKt$requestUpdateFlow$1 extends SuspendLambda implements Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C5346Wja3o2vx62 $this_requestUpdateFlow;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppUpdateManagerKtxKt$requestUpdateFlow$1(C5346Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super AppUpdateManagerKtxKt$requestUpdateFlow$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_requestUpdateFlow = wja3o2vx62;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        AppUpdateManagerKtxKt$requestUpdateFlow$1 appUpdateManagerKtxKt$requestUpdateFlow$1 = new AppUpdateManagerKtxKt$requestUpdateFlow$1(this.$this_requestUpdateFlow, eyd3oxazgv);
        appUpdateManagerKtxKt$requestUpdateFlow$1.L$0 = obj;
        return appUpdateManagerKtxKt$requestUpdateFlow$1;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8524OooO0o0 oooO0o0 = (C8524OooO0o0) this.L$0;
            final C5355Wja3o2vx62 wja3o2vx62 = new C5355Wja3o2vx62(new C5353HISPj7KHQ7(oooO0o0, this.$this_requestUpdateFlow), new AppUpdateManagerKtxKt$requestUpdateFlow$1$globalUpdateListener$2(oooO0o0));
            ((C5345SJowARcXwM) this.$this_requestUpdateFlow).Wja3o2vx62().addOnSuccessListener(new R7N8DF4OVS((Object) oooO0o0, 12, (Object) this.$this_requestUpdateFlow, (Object) wja3o2vx62)).addOnFailureListener(new SJowARcXwM(oooO0o0, 23));
            final C5346Wja3o2vx62 wja3o2vx622 = this.$this_requestUpdateFlow;
            AnonymousClass3 r3 = new Function0<Unit>() {
                public final void invoke() {
                    ((C5345SJowARcXwM) wja3o2vx622).BsUTWEAMAI(wja3o2vx62);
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

    @Nullable
    public final Object invoke(@NotNull C8524OooO0o0 oooO0o0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((AppUpdateManagerKtxKt$requestUpdateFlow$1) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
