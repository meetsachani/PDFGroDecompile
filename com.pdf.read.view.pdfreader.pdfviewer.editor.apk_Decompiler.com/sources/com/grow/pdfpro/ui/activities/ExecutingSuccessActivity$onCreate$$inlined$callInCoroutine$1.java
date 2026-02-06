package com.grow.pdfpro.ui.activities;

import android.content.Intent;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.daos.DocumentsDao;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.o00O0O;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.grow.pdfpro.ui.activities.ExecutingSuccessActivity$onCreate$$inlined$callInCoroutine$1", f = "ExecutingSuccessActivity.kt", l = {25}, m = "invokeSuspend")
public final class ExecutingSuccessActivity$onCreate$$inlined$callInCoroutine$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;
    final /* synthetic */ ExecutingSuccessActivity this$0;

    @C8241eyd3OXAZgV(c = "com.grow.pdfpro.ui.activities.ExecutingSuccessActivity$onCreate$$inlined$callInCoroutine$1$1", f = "ExecutingSuccessActivity.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.grow.pdfpro.ui.activities.ExecutingSuccessActivity$onCreate$$inlined$callInCoroutine$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(documentById, eyd3oxazgv, executingSuccessActivity2);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                executingSuccessActivity2.OooOOOO((MasterDocsEntity) documentById);
                ExecutingSuccessActivity.OooOO0O(executingSuccessActivity2);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExecutingSuccessActivity$onCreate$$inlined$callInCoroutine$1(C9872eyd3OXAZgV eyd3oxazgv, ExecutingSuccessActivity executingSuccessActivity, ExecutingSuccessActivity executingSuccessActivity2) {
        super(2, eyd3oxazgv);
        this.this$0 = executingSuccessActivity;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ExecutingSuccessActivity executingSuccessActivity = this.this$0;
        return new ExecutingSuccessActivity$onCreate$$inlined$callInCoroutine$1(eyd3oxazgv, executingSuccessActivity, executingSuccessActivity);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            DocumentsDao OooOooo = C8255OooO0o0.OooOooo(this.this$0);
            ExecutingSuccessActivity executingSuccessActivity = this.this$0;
            int i2 = ExecutingSuccessActivity.o0000OOO;
            Intent intent = executingSuccessActivity.getIntent();
            long j = -1;
            if (intent != null) {
                j = intent.getLongExtra("DOCUMENT_ID", -1);
            }
            final MasterDocsEntity documentById = OooOooo.getDocumentById(j);
            int i3 = C8374OooOooO.HISPj7KHQ7;
            o00O0O o00o0o = C8562OooO0oo.HISPj7KHQ7;
            final ExecutingSuccessActivity executingSuccessActivity2 = this.this$0;
            AnonymousClass1 r3 = new AnonymousClass1((C9872eyd3OXAZgV) null);
            this.label = 1;
            if (HISPj7KHQ7.OooO0Oo(o00o0o, r3, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ExecutingSuccessActivity$onCreate$$inlined$callInCoroutine$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
