package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import com.grow.commondata.utils.HISPj7KHQ7;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0oooo00.C7124OyIbF7L6XB;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity$setupAdapter$2", f = "ChooseFileActivity.kt", l = {}, m = "invokeSuspend")
final class ChooseFileActivity$setupAdapter$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;
    final /* synthetic */ ChooseFileActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChooseFileActivity$setupAdapter$2(ChooseFileActivity chooseFileActivity, C9872eyd3OXAZgV<? super ChooseFileActivity$setupAdapter$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = chooseFileActivity;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ChooseFileActivity$setupAdapter$2(this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7124OyIbF7L6XB OooOO0O = this.this$0.masterAdapter;
            if (OooOO0O != null) {
                OooOO0O.HISPj7KHQ7.BsUTWEAMAI(this.this$0.arrayList);
            }
            ChooseFileActivity chooseFileActivity = this.this$0;
            ArrayList OooO = chooseFileActivity.arrayList;
            boolean z = false;
            if ((OooO != null ? OooO.size() : 0) > 0) {
                z = true;
            }
            chooseFileActivity.OooOOo0(z);
            RecyclerView recyclerView = this.this$0.OooOOO0().BsUTWEAMAI;
            C8255OooO0o0.OooOO0o(recyclerView, "recycler");
            HISPj7KHQ7.DxDJysLV5r(recyclerView);
            ProgressBar progressBar = this.this$0.OooOOO0().DxDJysLV5r;
            C8255OooO0o0.OooOO0o(progressBar, "progressBar");
            HISPj7KHQ7.HISPj7KHQ7(progressBar);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ChooseFileActivity$setupAdapter$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
