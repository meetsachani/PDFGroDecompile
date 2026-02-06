package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.runtime.C0347OooO0o0;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1", f = "WindowRecomposer.android.kt", l = {233}, m = "invokeSuspend")
final class WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C0347OooO0o0 $newRecomposer;
    final /* synthetic */ View $rootView;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1(C0347OooO0o0 oooO0o0, View view, C9872eyd3OXAZgV<? super WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$newRecomposer = oooO0o0;
        this.$rootView = view;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1(this.$newRecomposer, this.$rootView, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C0347OooO0o0 oooO0o0 = this.$newRecomposer;
            this.label = 1;
            if (oooO0o0.o000oOoO(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Throwable th) {
                if (OooOO0O.Wja3o2vx62(this.$rootView) == this.$newRecomposer) {
                    View view = this.$rootView;
                    C8255OooO0o0.OooOOO0(view, "<this>");
                    view.setTag(R.id.androidx_compose_ui_view_composition_context, (Object) null);
                }
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (OooOO0O.Wja3o2vx62(this.$rootView) == this.$newRecomposer) {
            View view2 = this.$rootView;
            C8255OooO0o0.OooOOO0(view2, "<this>");
            view2.setTag(R.id.androidx_compose_ui_view_composition_context, (Object) null);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
