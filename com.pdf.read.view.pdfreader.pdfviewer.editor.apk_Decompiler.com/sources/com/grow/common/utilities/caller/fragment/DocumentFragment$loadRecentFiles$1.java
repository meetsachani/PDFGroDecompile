package com.grow.common.utilities.caller.fragment;

import androidx.fragment.app.FragmentActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0o0OoO.C6306DxDJysLV5r;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.grow.common.utilities.caller.fragment.DocumentFragment$loadRecentFiles$1", f = "DocumentFragment.kt", l = {}, m = "invokeSuspend")
final class DocumentFragment$loadRecentFiles$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DocumentFragment$loadRecentFiles$1(Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super DocumentFragment$loadRecentFiles$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = wja3o2vx62;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(Wja3o2vx62 wja3o2vx62) {
        C6306DxDJysLV5r eyd3OXAZgV = wja3o2vx62.documentAdapter;
        if (eyd3OXAZgV != null) {
            eyd3OXAZgV.notifyDataSetChanged();
        }
        wja3o2vx62.R7N8DF4OVS();
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new DocumentFragment$loadRecentFiles$1(this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            FragmentActivity requireActivity = this.this$0.requireActivity();
            C8255OooO0o0.OooOO0o(requireActivity, "requireActivity(...)");
            List<MasterDocsEntity> recentDocuments = C8255OooO0o0.OooOooo(requireActivity).getRecentDocuments((String) null);
            this.this$0.documentList.clear();
            this.this$0.documentList.addAll(recentDocuments);
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                activity.runOnUiThread(new HISPj7KHQ7(this.this$0));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((DocumentFragment$loadRecentFiles$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
