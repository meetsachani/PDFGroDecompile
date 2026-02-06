package com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search;

import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.oO000Ooo.C7220OooOOOo;
import oOOO0O0O.oO000oO0.BsUTWEAMAI;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment$setupAdapter$4", f = "MasterDocsFragment.kt", l = {}, m = "invokeSuspend")
final class MasterDocsFragment$setupAdapter$4 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;
    final /* synthetic */ MasterDocsFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MasterDocsFragment$setupAdapter$4(MasterDocsFragment masterDocsFragment, C9872eyd3OXAZgV<? super MasterDocsFragment$setupAdapter$4> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = masterDocsFragment;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new MasterDocsFragment$setupAdapter$4(this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        TextView textView;
        TextView textView2;
        ProgressBar progressBar;
        RecyclerView recyclerView;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7220OooOOOo OooO00o = this.this$0.binding;
            if (!(OooO00o == null || (recyclerView = OooO00o.BsUTWEAMAI) == null)) {
                HISPj7KHQ7.HISPj7KHQ7(recyclerView);
            }
            C7220OooOOOo OooO00o2 = this.this$0.binding;
            if (!(OooO00o2 == null || (progressBar = OooO00o2.DxDJysLV5r) == null)) {
                HISPj7KHQ7.HISPj7KHQ7(progressBar);
            }
            C7220OooOOOo OooO00o3 = this.this$0.binding;
            if (!(OooO00o3 == null || (textView2 = OooO00o3.cWbN6pumKk) == null)) {
                textView2.setText("");
            }
            C7220OooOOOo OooO00o4 = this.this$0.binding;
            if (!(OooO00o4 == null || (textView = OooO00o4.cWbN6pumKk) == null)) {
                FragmentActivity activity = this.this$0.getActivity();
                textView.setText(activity != null ? C0810OooO0o.OooO0o("0 ", activity.getString(R.string.Document)) : null);
            }
            int i = BsUTWEAMAI.HISPj7KHQ7[C6378HISPj7KHQ7.Wja3o2vx62().ordinal()];
            if (i == 1) {
                MasterDocsFragment.OooO0Oo(this.this$0, 2);
            } else if (i != 2) {
                MasterDocsFragment.OooO0Oo(this.this$0, 0);
            } else {
                MasterDocsFragment.OooO0Oo(this.this$0, 1);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((MasterDocsFragment$setupAdapter$4) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
