package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.util.Log;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.RcAppUpdateModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.inappupdate.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.inappupdate.InAppUpdateConstants;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.o00O0O;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity$checkForApplicationUpdate$1", f = "HomeActivity.kt", l = {823}, m = "invokeSuspend")
final class HomeActivity$checkForApplicationUpdate$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;
    final /* synthetic */ HomeActivity this$0;

    @C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity$checkForApplicationUpdate$1$1", f = "HomeActivity.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity$checkForApplicationUpdate$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(homeActivity, updateMode, eyd3oxazgv);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                try {
                    HomeActivity homeActivity = homeActivity;
                    HISPj7KHQ7 BsUTWEAMAI = HISPj7KHQ7.BsUTWEAMAI(homeActivity, homeActivity.REQ_CODE_VERSION_UPDATE);
                    BsUTWEAMAI.OooO0O0();
                    BsUTWEAMAI.OyIbF7L6XB(updateMode);
                    BsUTWEAMAI.OooO0o0(C3607eyd3OXAZgV.OooOo0o(R.string.UPDATE_DOWNLOADED, homeActivity));
                    BsUTWEAMAI.OooO0Oo(C3607eyd3OXAZgV.OooOo0o(R.string.RESTART, homeActivity));
                    BsUTWEAMAI.OooO0oO();
                    BsUTWEAMAI.SJowARcXwM(homeActivity);
                    homeActivity.inAppUpdateManager = BsUTWEAMAI;
                    HISPj7KHQ7 OooOOo = homeActivity.inAppUpdateManager;
                    if (OooOOo != null) {
                        OooOOo.R7N8DF4OVS(true);
                    }
                } catch (Exception e) {
                    String message = e.getMessage();
                    Log.e("InAppUpdate", "exception: => " + message);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HomeActivity$checkForApplicationUpdate$1(HomeActivity homeActivity, C9872eyd3OXAZgV<? super HomeActivity$checkForApplicationUpdate$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = homeActivity;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new HomeActivity$checkForApplicationUpdate$1(this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            RcAppUpdateModel OooOo0 = this.this$0.rcInAppUpdate;
            if (OooOo0 != null && OooOo0.getUpdateEnable()) {
                RcAppUpdateModel OooOo02 = this.this$0.rcInAppUpdate;
                final InAppUpdateConstants.UpdateMode updateMode = (OooOo02 == null || !OooOo02.getEnableImmediateUpdateForcefully()) ? InAppUpdateConstants.UpdateMode.FLEXIBLE : InAppUpdateConstants.UpdateMode.IMMEDIATE;
                int i2 = C8374OooOooO.HISPj7KHQ7;
                o00O0O o00o0o = C8562OooO0oo.HISPj7KHQ7;
                final HomeActivity homeActivity = this.this$0;
                AnonymousClass1 r3 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
                this.label = 1;
                if (kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(o00o0o, r3, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((HomeActivity$checkForApplicationUpdate$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
