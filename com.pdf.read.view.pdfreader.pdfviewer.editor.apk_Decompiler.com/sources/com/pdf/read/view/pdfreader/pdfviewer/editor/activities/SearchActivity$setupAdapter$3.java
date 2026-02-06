package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import com.grow.commondata.utils.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SearchActivity$setupAdapter$3", f = "SearchActivity.kt", l = {}, m = "invokeSuspend")
final class SearchActivity$setupAdapter$3 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;
    final /* synthetic */ SearchActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SearchActivity$setupAdapter$3(SearchActivity searchActivity, C9872eyd3OXAZgV<? super SearchActivity$setupAdapter$3> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = searchActivity;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new SearchActivity$setupAdapter$3(this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            SearchActivity searchActivity = this.this$0;
            int i = SearchActivity.o0000OOO;
            RecyclerView recyclerView = searchActivity.OooOO0O().BsUTWEAMAI;
            C8255OooO0o0.OooOO0o(recyclerView, "recycler");
            HISPj7KHQ7.HISPj7KHQ7(recyclerView);
            ProgressBar progressBar = this.this$0.OooOO0O().DxDJysLV5r;
            C8255OooO0o0.OooOO0o(progressBar, "progressBar");
            HISPj7KHQ7.HISPj7KHQ7(progressBar);
            this.this$0.OooOO0o(true);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SearchActivity$setupAdapter$3) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
