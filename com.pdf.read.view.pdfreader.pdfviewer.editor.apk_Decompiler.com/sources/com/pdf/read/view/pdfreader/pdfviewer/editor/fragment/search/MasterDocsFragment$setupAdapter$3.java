package com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search;

import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment$setupAdapter$3", f = "MasterDocsFragment.kt", l = {}, m = "invokeSuspend")
final class MasterDocsFragment$setupAdapter$3 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ ArrayList<MasterDocsEntity> $mDataList;
    int label;
    final /* synthetic */ MasterDocsFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MasterDocsFragment$setupAdapter$3(MasterDocsFragment masterDocsFragment, ArrayList<MasterDocsEntity> arrayList, C9872eyd3OXAZgV<? super MasterDocsFragment$setupAdapter$3> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = masterDocsFragment;
        this.$mDataList = arrayList;
    }

    /* access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(MasterDocsFragment masterDocsFragment, boolean z) {
        if (!z) {
            masterDocsFragment.OooOO0o();
        }
        return Unit.INSTANCE;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new MasterDocsFragment$setupAdapter$3(this.this$0, this.$mDataList, eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0067, code lost:
        if (r0 != null) goto L_0x006c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r4.label
            if (r0 != 0) goto L_0x00a3
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment r5 = r4.this$0
            com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 r5 = r5.masterAdapter
            if (r5 == 0) goto L_0x001d
            java.util.ArrayList<com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity> r0 = r4.$mDataList
            com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment r1 = r4.this$0
            com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.Wja3o2vx62 r2 = new com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.Wja3o2vx62
            r2.<init>(r1)
            r5.OooOO0o(r2, r0)
        L_0x001d:
            com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment r5 = r4.this$0
            oOOO0O0O.oO000Ooo.OooOOOo r5 = r5.binding
            if (r5 == 0) goto L_0x006f
            android.widget.TextView r5 = r5.cWbN6pumKk
            if (r5 == 0) goto L_0x006f
            com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment r0 = r4.this$0
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 == 0) goto L_0x006a
            java.util.ArrayList<com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity> r1 = r4.$mDataList
            r2 = 2131951649(0x7f130021, float:1.9539718E38)
            if (r1 == 0) goto L_0x005d
            boolean r3 = r1.isEmpty()
            r3 = r3 ^ 1
            if (r3 == 0) goto L_0x005d
            int r1 = r1.size()
            java.lang.String r0 = r0.getString(r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r1 = " "
            r2.append(r1)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            goto L_0x0067
        L_0x005d:
            java.lang.String r0 = r0.getString(r2)
            java.lang.String r1 = "0 "
            java.lang.String r0 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0o(r1, r0)
        L_0x0067:
            if (r0 == 0) goto L_0x006a
            goto L_0x006c
        L_0x006a:
            java.lang.String r0 = ""
        L_0x006c:
            r5.setText(r0)
        L_0x006f:
            com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment r5 = r4.this$0
            oOOO0O0O.oO000Ooo.OooOOOo r5 = r5.binding
            if (r5 == 0) goto L_0x007e
            androidx.recyclerview.widget.RecyclerView r5 = r5.BsUTWEAMAI
            if (r5 == 0) goto L_0x007e
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r5)
        L_0x007e:
            com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment r5 = r4.this$0
            oOOO0O0O.oO000Ooo.OooOOOo r5 = r5.binding
            if (r5 == 0) goto L_0x008d
            android.widget.ProgressBar r5 = r5.DxDJysLV5r
            if (r5 == 0) goto L_0x008d
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(r5)
        L_0x008d:
            com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment r5 = r4.this$0
            oOOO0O0O.oO000Ooo.OooOOOo r5 = r5.binding
            if (r5 == 0) goto L_0x00a0
            oOOO0O0O.oO000Ooo.OooOo0O r5 = r5.Wja3o2vx62
            if (r5 == 0) goto L_0x00a0
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.Wja3o2vx62
            if (r5 == 0) goto L_0x00a0
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(r5)
        L_0x00a0:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L_0x00a3:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment$setupAdapter$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((MasterDocsFragment$setupAdapter$3) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
