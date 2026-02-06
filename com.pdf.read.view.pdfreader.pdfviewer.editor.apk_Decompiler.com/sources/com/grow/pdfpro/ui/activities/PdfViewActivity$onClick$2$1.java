package com.grow.pdfpro.ui.activities;

import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.daos.DocumentsDao;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.grow.pdfpro.ui.activities.PdfViewActivity$onClick$2$1", f = "PdfViewActivity.kt", l = {}, m = "invokeSuspend")
public final class PdfViewActivity$onClick$2$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;
    final /* synthetic */ PdfViewActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PdfViewActivity$onClick$2$1(PdfViewActivity pdfViewActivity, C9872eyd3OXAZgV<? super PdfViewActivity$onClick$2$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = pdfViewActivity;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new PdfViewActivity$onClick$2$1(this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            DocumentsDao OooOooo = C8255OooO0o0.OooOooo(this.this$0);
            PdfViewActivity pdfViewActivity = this.this$0;
            int i = PdfViewActivity.o0000OO;
            OooOooo.updateLastModified(new Long(pdfViewActivity.OooOoO0()), System.currentTimeMillis());
            C8255OooO0o0.OooOooo(this.this$0).updateHighLight(this.this$0.OooOoO0(), true);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((PdfViewActivity$onClick$2$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
