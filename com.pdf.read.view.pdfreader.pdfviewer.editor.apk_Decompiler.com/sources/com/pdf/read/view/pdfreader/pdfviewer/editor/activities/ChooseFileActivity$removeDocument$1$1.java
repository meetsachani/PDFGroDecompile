package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0oooo00.C7124OyIbF7L6XB;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity$removeDocument$1$1", f = "ChooseFileActivity.kt", l = {}, m = "invokeSuspend")
final class ChooseFileActivity$removeDocument$1$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ ArrayList<MasterDocsEntity> $it;
    int label;
    final /* synthetic */ ChooseFileActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChooseFileActivity$removeDocument$1$1(ChooseFileActivity chooseFileActivity, ArrayList<MasterDocsEntity> arrayList, C9872eyd3OXAZgV<? super ChooseFileActivity$removeDocument$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = chooseFileActivity;
        this.$it = arrayList;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ChooseFileActivity$removeDocument$1$1(this.this$0, this.$it, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7124OyIbF7L6XB OooOO0O = this.this$0.masterAdapter;
            if (OooOO0O != null) {
                OooOO0O.HISPj7KHQ7.BsUTWEAMAI(this.$it);
            }
            C7124OyIbF7L6XB OooOO0O2 = this.this$0.masterAdapter;
            if (OooOO0O2 != null) {
                OooOO0O2.notifyDataSetChanged();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ChooseFileActivity$removeDocument$1$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
