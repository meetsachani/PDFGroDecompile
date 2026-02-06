package com.pdf.read.view.pdfreader.pdfviewer.editor.di.vm;

import android.app.Activity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.OperationTypes;
import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.di.vm.MasterDataViewModel$getDocuments$2", f = "MasterDataViewModel.kt", l = {}, m = "invokeSuspend")
final class MasterDataViewModel$getDocuments$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ Function1<ArrayList<MasterDocsEntity>, Unit> $databaseCallback;
    final /* synthetic */ OperationTypes $operationTypes;
    int label;
    final /* synthetic */ MasterDataViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MasterDataViewModel$getDocuments$2(Activity activity, MasterDataViewModel masterDataViewModel, OperationTypes operationTypes, Function1<? super ArrayList<MasterDocsEntity>, Unit> function1, C9872eyd3OXAZgV<? super MasterDataViewModel$getDocuments$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$activity = activity;
        this.this$0 = masterDataViewModel;
        this.$operationTypes = operationTypes;
        this.$databaseCallback = function1;
    }

    /* access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(Function1 function1, ArrayList arrayList) {
        function1.invoke(arrayList);
        return Unit.INSTANCE;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new MasterDataViewModel$getDocuments$2(this.$activity, this.this$0, this.$operationTypes, this.$databaseCallback, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            eyd3OXAZgV.eyd3OXAZgV(this.$activity, this.this$0.fileformet, this.$operationTypes, new HISPj7KHQ7(this.$databaseCallback));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((MasterDataViewModel$getDocuments$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
