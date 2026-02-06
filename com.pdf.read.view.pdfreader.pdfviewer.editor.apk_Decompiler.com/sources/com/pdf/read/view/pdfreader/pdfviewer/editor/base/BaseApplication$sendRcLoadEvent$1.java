package com.pdf.read.view.pdfreader.pdfviewer.editor.base;

import android.os.Bundle;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication$sendRcLoadEvent$1", f = "BaseApplication.kt", l = {}, m = "invokeSuspend")
public final class BaseApplication$sendRcLoadEvent$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;
    final /* synthetic */ BaseApplication this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BaseApplication$sendRcLoadEvent$1(BaseApplication baseApplication, C9872eyd3OXAZgV<? super BaseApplication$sendRcLoadEvent$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = baseApplication;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new BaseApplication$sendRcLoadEvent$1(this.this$0, eyd3oxazgv);
    }

    /* JADX WARNING: type inference failed for: r3v8, types: [oOOO0O0O.oO00000.Wja3o2vx62, java.lang.Object] */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            if (oOOO0O0O.oO00000.Wja3o2vx62.instance == null) {
                oOOO0O0O.oO00000.Wja3o2vx62.instance = new Object();
            }
            oOOO0O0O.oO00000.Wja3o2vx62 HISPj7KHQ7 = oOOO0O0O.oO00000.Wja3o2vx62.instance;
            C8255OooO0o0.OooOO0(HISPj7KHQ7);
            int OooO00o = HISPj7KHQ7.OooO00o();
            if (OooO00o == -1) {
                BaseApplication.isRcEventSent = true;
            } else if (OooO00o == 1) {
                BaseApplication.isRcEventSent = true;
                HISPj7KHQ7.OooO0o((Bundle) null, this.this$0.getResources().getString(R.string.event_key_rc_not_loaded_) + "i_" + HISPj7KHQ7.OyIbF7L6XB(this.this$0));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((BaseApplication$sendRcLoadEvent$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
