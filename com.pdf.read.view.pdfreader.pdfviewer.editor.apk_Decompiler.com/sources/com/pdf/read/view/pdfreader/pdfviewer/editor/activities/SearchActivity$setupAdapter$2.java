package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SearchActivity$setupAdapter$2", f = "SearchActivity.kt", l = {}, m = "invokeSuspend")
final class SearchActivity$setupAdapter$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ ArrayList<MasterDocsEntity> $mDataList;
    int label;
    final /* synthetic */ SearchActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SearchActivity$setupAdapter$2(SearchActivity searchActivity, ArrayList<MasterDocsEntity> arrayList, C9872eyd3OXAZgV<? super SearchActivity$setupAdapter$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = searchActivity;
        this.$mDataList = arrayList;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new SearchActivity$setupAdapter$2(this.this$0, this.$mDataList, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            HISPj7KHQ7 OooOO0 = this.this$0.masterAdapter;
            if (OooOO0 != null) {
                OooOO0.OooOO0o((Function1) null, this.$mDataList);
            }
            RecyclerView recyclerView = this.this$0.OooOO0O().BsUTWEAMAI;
            C8255OooO0o0.OooOO0o(recyclerView, "recycler");
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(recyclerView);
            ProgressBar progressBar = this.this$0.OooOO0O().DxDJysLV5r;
            C8255OooO0o0.OooOO0o(progressBar, "progressBar");
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(progressBar);
            ConstraintLayout constraintLayout = this.this$0.OooOO0O().Wja3o2vx62.Wja3o2vx62;
            C8255OooO0o0.OooOO0o(constraintLayout, "layoutNoItems");
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(constraintLayout);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SearchActivity$setupAdapter$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
