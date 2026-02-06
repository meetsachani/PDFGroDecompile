package com.pdf.read.view.pdfreader.pdfviewer.editor.fragment;

import android.content.Intent;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.oO000o.C7231BsUTWEAMAI;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.ToolsFragment$startChooseFileActivity$1", f = "ToolsFragment.kt", l = {}, m = "invokeSuspend")
final class ToolsFragment$startChooseFileActivity$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ int $toolType;
    int label;
    final /* synthetic */ C7231BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ToolsFragment$startChooseFileActivity$1(C7231BsUTWEAMAI bsUTWEAMAI, int i, C9872eyd3OXAZgV<? super ToolsFragment$startChooseFileActivity$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = bsUTWEAMAI;
        this.$toolType = i;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ToolsFragment$startChooseFileActivity$1(this.this$0, this.$toolType, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Intent intent = new Intent(this.this$0.requireActivity(), ChooseFileActivity.class);
            intent.putExtra(C6378HISPj7KHQ7.OooOOO(), this.$toolType);
            this.this$0.startActivity(intent);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ToolsFragment$startChooseFileActivity$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
