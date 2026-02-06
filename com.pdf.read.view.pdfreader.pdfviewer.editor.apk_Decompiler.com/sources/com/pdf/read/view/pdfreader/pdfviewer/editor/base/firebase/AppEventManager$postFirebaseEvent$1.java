package com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase;

import android.os.Bundle;
import android.util.Log;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.AppEventManager$postFirebaseEvent$1", f = "AppEventManager.kt", l = {}, m = "invokeSuspend")
final class AppEventManager$postFirebaseEvent$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ String $eventName0;
    final /* synthetic */ Bundle $mBundle;
    int label;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppEventManager$postFirebaseEvent$1(String str, Bundle bundle, HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super AppEventManager$postFirebaseEvent$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$eventName0 = str;
        this.$mBundle = bundle;
        this.this$0 = hISPj7KHQ7;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new AppEventManager$postFirebaseEvent$1(this.$eventName0, this.$mBundle, this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            try {
                if (C3595DxDJysLV5r.OooOOO0(this.$eventName0)) {
                    if (this.$eventName0.length() > 40) {
                        str = C8337OooOOo0.o00oO0o(C8337OooOOo0.o00oO0o(OooOO0.o0000ooO(this.$eventName0).toString(), MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "_", false), ",", "_", false).substring(0, 40);
                        C8255OooO0o0.OooOO0o(str, "substring(...)");
                    } else {
                        str = C8337OooOOo0.o00oO0o(C8337OooOOo0.o00oO0o(OooOO0.o0000ooO(this.$eventName0).toString(), MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "_", false), ",", "_", false);
                    }
                    String o00oO0o = C8337OooOOo0.o00oO0o(C8337OooOOo0.o00oO0o(str, "'", "", false), "#", "", false);
                    this.this$0.DxDJysLV5r(false);
                    FirebaseAnalytics Wja3o2vx62 = this.this$0.firebaseAnalytics;
                    if (Wja3o2vx62 != null) {
                        Bundle bundle = this.$mBundle;
                        if (bundle == null) {
                            bundle = null;
                        }
                        if (bundle == null) {
                            bundle = new Bundle(0);
                        }
                        Wja3o2vx62.logEvent(o00oO0o, bundle);
                    }
                }
            } catch (Exception e) {
                Log.e("Events", "Exception => " + e.getMessage());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((AppEventManager$postFirebaseEvent$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
