package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o0oooo.C7085OooO0O0;
import oOOO0O0O.oO000.OyIbF7L6XB;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity$showRateUsDialog$1", f = "HomeActivity.kt", l = {287}, m = "invokeSuspend")
final class HomeActivity$showRateUsDialog$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;
    final /* synthetic */ HomeActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HomeActivity$showRateUsDialog$1(HomeActivity homeActivity, C9872eyd3OXAZgV<? super HomeActivity$showRateUsDialog$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = homeActivity;
    }

    /* access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0() {
        return Unit.INSTANCE;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new HomeActivity$showRateUsDialog$1(this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            this.label = 1;
            if (HISPj7KHQ7.DxDJysLV5r(1000, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        HomeActivity homeActivity = this.this$0;
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(5);
        DxDJysLV5r OooOo00 = homeActivity.rateUsLauncher;
        if (eyd3OXAZgV.BsUTWEAMAI().OooOO0(Integer.valueOf((int) PreferenceHolder.INSTANCE.getSessionCount(homeActivity))) && !homeActivity.isFinishing() && !homeActivity.isDestroyed()) {
            int i2 = OyIbF7L6XB.o0000OO0;
            String packageName = homeActivity.getPackageName();
            C8255OooO0o0.OooOO0o(packageName, "getPackageName(...)");
            OyIbF7L6XB oyIbF7L6XB = new OyIbF7L6XB(homeActivity, packageName, new C7085OooO0O0(hISPj7KHQ7, 11), new C7085OooO0O0(hISPj7KHQ7, 12), OooOo00);
            if (!oyIbF7L6XB.isShowing() && !homeActivity.isFinishing()) {
                oyIbF7L6XB.show();
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((HomeActivity$showRateUsDialog$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
