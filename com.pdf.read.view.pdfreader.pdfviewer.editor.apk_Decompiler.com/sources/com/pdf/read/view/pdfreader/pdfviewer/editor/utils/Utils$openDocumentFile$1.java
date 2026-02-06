package com.pdf.read.view.pdfreader.pdfviewer.editor.utils;

import android.app.Activity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.utils.Utils$openDocumentFile$1", f = "Utils.kt", l = {}, m = "invokeSuspend")
final class Utils$openDocumentFile$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ MasterDocsEntity $documentEntity;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Utils$openDocumentFile$1(Activity activity, MasterDocsEntity masterDocsEntity, C9872eyd3OXAZgV<? super Utils$openDocumentFile$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$activity = activity;
        this.$documentEntity = masterDocsEntity;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new Utils$openDocumentFile$1(this.$activity, this.$documentEntity, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8255OooO0o0.OooOooo(this.$activity).updateLastOpenDocs(this.$documentEntity.getId(), System.currentTimeMillis());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((Utils$openDocumentFile$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
