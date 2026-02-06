package com.pdf.read.view.pdfreader.pdfviewer.editor.utils;

import android.app.Activity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.OperationTypes;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO000oOo.C7244OyIbF7L6XB;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.utils.Utils$getDocumentsFromDatabase$1", f = "Utils.kt", l = {}, m = "invokeSuspend")
final class Utils$getDocumentsFromDatabase$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ Function1<ArrayList<MasterDocsEntity>, Unit> $callback;
    final /* synthetic */ String $fileFormat;
    final /* synthetic */ OperationTypes $operationTypes;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Utils$getDocumentsFromDatabase$1(OperationTypes operationTypes, Activity activity, String str, Function1<? super ArrayList<MasterDocsEntity>, Unit> function1, C9872eyd3OXAZgV<? super Utils$getDocumentsFromDatabase$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$operationTypes = operationTypes;
        this.$activity = activity;
        this.$fileFormat = str;
        this.$callback = function1;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new Utils$getDocumentsFromDatabase$1(this.$operationTypes, this.$activity, this.$fileFormat, this.$callback, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        List<MasterDocsEntity> list;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            int i = C7244OyIbF7L6XB.HISPj7KHQ7[this.$operationTypes.ordinal()];
            if (i == 1) {
                list = C8255OooO0o0.OooOooo(this.$activity).getFavoritesDocuments(this.$fileFormat);
            } else if (i != 2) {
                list = C8255OooO0o0.OooOooo(this.$activity).getAllDocuments(this.$fileFormat, false);
                if (!(!list.isEmpty())) {
                    list = null;
                }
                if (list == null) {
                    list = C8255OooO0o0.OooOooo(this.$activity).getAllDocuments(this.$fileFormat, true);
                }
            } else {
                list = C8255OooO0o0.OooOooo(this.$activity).getRecentDocuments(this.$fileFormat);
            }
            this.$callback.invoke(new ArrayList(list));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((Utils$getDocumentsFromDatabase$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
