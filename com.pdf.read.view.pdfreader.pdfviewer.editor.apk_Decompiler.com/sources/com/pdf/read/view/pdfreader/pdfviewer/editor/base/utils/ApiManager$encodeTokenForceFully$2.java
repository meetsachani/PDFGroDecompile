package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils;

import android.content.Context;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.ApiManager$encodeTokenForceFully$2", f = "ApiManager.kt", l = {85}, m = "invokeSuspend")
final class ApiManager$encodeTokenForceFully$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function1<Result<String>, Unit> $callback;
    final /* synthetic */ Context $mContext;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ApiManager$encodeTokenForceFully$2(Context context, Function1<? super Result<String>, Unit> function1, C9872eyd3OXAZgV<? super ApiManager$encodeTokenForceFully$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$mContext = context;
        this.$callback = function1;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ApiManager$encodeTokenForceFully$2(this.$mContext, this.$callback, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            HISPj7KHQ7.isEncodeInProgress = false;
            C8253OooO0Oo.Oooo00O(this.$mContext, 0);
            Context context = this.$mContext;
            Function1<Result<String>, Unit> function1 = this.$callback;
            this.label = 1;
            Object OooO0Oo = HISPj7KHQ7.OooO0Oo(C8374OooOooO.Wja3o2vx62(), new ApiManager$encodeTokenIfRequire$2(context, function1, (C9872eyd3OXAZgV<? super ApiManager$encodeTokenIfRequire$2>) null), this);
            if (OooO0Oo != CoroutineSingletons.COROUTINE_SUSPENDED) {
                OooO0Oo = Unit.INSTANCE;
            }
            if (OooO0Oo == coroutineSingletons) {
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
        return ((ApiManager$encodeTokenForceFully$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
