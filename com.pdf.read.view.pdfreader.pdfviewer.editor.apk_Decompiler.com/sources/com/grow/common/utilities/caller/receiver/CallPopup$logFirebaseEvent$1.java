package com.grow.common.utilities.caller.receiver;

import android.os.Bundle;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.grow.common.utilities.caller.receiver.CallPopup$logFirebaseEvent$1", f = "CallPopup.kt", l = {}, m = "invokeSuspend")
final class CallPopup$logFirebaseEvent$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ String $eventName;
    final /* synthetic */ String $paramValue;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CallPopup$logFirebaseEvent$1(String str, String str2, C9872eyd3OXAZgV<? super CallPopup$logFirebaseEvent$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$eventName = str;
        this.$paramValue = str2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new CallPopup$logFirebaseEvent$1(this.$eventName, this.$paramValue, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            String str = this.$eventName;
            Bundle bundle = new Bundle();
            bundle.putString("callerMain", this.$paramValue);
            HISPj7KHQ7.OooO0o(bundle, str);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((CallPopup$logFirebaseEvent$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
