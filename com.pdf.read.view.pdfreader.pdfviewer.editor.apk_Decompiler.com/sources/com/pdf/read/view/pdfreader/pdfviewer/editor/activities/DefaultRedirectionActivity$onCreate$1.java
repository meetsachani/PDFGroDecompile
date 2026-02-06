package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.util.Log;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.activities.DefaultRedirectionActivity$onCreate$1", f = "DefaultRedirectionActivity.kt", l = {}, m = "invokeSuspend")
final class DefaultRedirectionActivity$onCreate$1 extends SuspendLambda implements Function3<Integer, Long, C9872eyd3OXAZgV<? super Unit>, Object> {
    /* synthetic */ int I$0;
    /* synthetic */ long J$0;
    int label;

    public DefaultRedirectionActivity$onCreate$1(C9872eyd3OXAZgV<? super DefaultRedirectionActivity$onCreate$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
    }

    public final Object invoke(int i, long j, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        DefaultRedirectionActivity$onCreate$1 defaultRedirectionActivity$onCreate$1 = new DefaultRedirectionActivity$onCreate$1(eyd3oxazgv);
        defaultRedirectionActivity$onCreate$1.I$0 = i;
        defaultRedirectionActivity$onCreate$1.J$0 = j;
        return defaultRedirectionActivity$onCreate$1.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            int i = this.I$0;
            long j = this.J$0;
            Log.w("Session", "Session Data => Day: " + i + " session: " + j);
            int i2 = HISPj7KHQ7.HISPj7KHQ7;
            HISPj7KHQ7.OooO0o(false);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke(((Number) obj).intValue(), ((Number) obj2).longValue(), (C9872eyd3OXAZgV<? super Unit>) (C9872eyd3OXAZgV) obj3);
    }
}
