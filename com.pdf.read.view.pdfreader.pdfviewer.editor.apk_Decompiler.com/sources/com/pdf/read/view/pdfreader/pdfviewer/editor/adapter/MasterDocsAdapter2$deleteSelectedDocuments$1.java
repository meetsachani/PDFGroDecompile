package com.pdf.read.view.pdfreader.pdfviewer.editor.adapter;

import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO000o0.eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.MasterDocsAdapter2$deleteSelectedDocuments$1", f = "MasterDocsAdapter2.kt", l = {360, 365}, m = "invokeSuspend")
final class MasterDocsAdapter2$deleteSelectedDocuments$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ eyd3OXAZgV $deleteDialog;
    final /* synthetic */ List<MasterDocsEntity> $selectedDocuments;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MasterDocsAdapter2$deleteSelectedDocuments$1(List<MasterDocsEntity> list, HISPj7KHQ7 hISPj7KHQ7, eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV<? super MasterDocsAdapter2$deleteSelectedDocuments$1> eyd3oxazgv2) {
        super(2, eyd3oxazgv2);
        this.$selectedDocuments = list;
        this.this$0 = hISPj7KHQ7;
        this.$deleteDialog = eyd3oxazgv;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new MasterDocsAdapter2$deleteSelectedDocuments$1(this.$selectedDocuments, this.this$0, this.$deleteDialog, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x007c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0025
            if (r1 == r3) goto L_0x0019
            if (r1 != r2) goto L_0x0011
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x00bc
        L_0x0011:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0019:
            java.lang.Object r1 = r7.L$1
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r4 = r7.L$0
            com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 r4 = (com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0076
        L_0x0025:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.List<com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity> r1 = r7.$selectedDocuments
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L_0x0035:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x0063
            java.lang.Object r4 = r1.next()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r4 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity) r4
            java.io.File r5 = new java.io.File
            java.lang.String r6 = r4.getFilePath()
            r5.<init>(r6)
            boolean r6 = r5.exists()
            if (r6 == 0) goto L_0x0035
            boolean r5 = r5.delete()
            if (r5 == 0) goto L_0x0035
            long r4 = r4.getId()
            java.lang.Long r6 = new java.lang.Long
            r6.<init>(r4)
            r8.add(r6)
            goto L_0x0035
        L_0x0063:
            boolean r1 = r8.isEmpty()
            r1 = r1 ^ r3
            if (r1 == 0) goto L_0x0097
            java.util.ArrayList r8 = oOOO0O0O.oO0oO0.OooOO0.o000000o(r8)
            com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 r1 = r7.this$0
            java.util.Iterator r8 = r8.iterator()
            r4 = r1
            r1 = r8
        L_0x0076:
            boolean r8 = r1.hasNext()
            if (r8 == 0) goto L_0x0097
            java.lang.Object r8 = r1.next()
            java.util.List r8 = (java.util.List) r8
            android.app.Activity r5 = r4.mActivity
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.daos.DocumentsDao r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOooo(r5)
            r7.L$0 = r4
            r7.L$1 = r1
            r7.label = r3
            java.lang.Object r8 = r5.deleteIds(r8, r7)
            if (r8 != r0) goto L_0x0076
            return r0
        L_0x0097:
            oOOO0O0O.oOOO0OO.BsUTWEAMAI r8 = oOOO0O0O.oOOO0OO.C9203BsUTWEAMAI.Wja3o2vx62()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.eventbus.ReloadDocumentEvent r1 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.eventbus.ReloadDocumentEvent
            r1.<init>()
            r8.R7N8DF4OVS(r1)
            int r8 = oOOO0O0O.oO0oOoO0.C8374OooOooO.HISPj7KHQ7
            oOOO0O0O.oO0oOoO0.o00O0O r8 = oOOO0O0O.oO0oo00O.C8562OooO0oo.HISPj7KHQ7
            com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.MasterDocsAdapter2$deleteSelectedDocuments$1$3 r1 = new com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.MasterDocsAdapter2$deleteSelectedDocuments$1$3
            oOOO0O0O.oO000o0.eyd3OXAZgV r3 = r7.$deleteDialog
            r4 = 0
            r1.<init>(r3, r4)
            r7.L$0 = r4
            r7.L$1 = r4
            r7.label = r2
            java.lang.Object r8 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r8, r1, r7)
            if (r8 != r0) goto L_0x00bc
            return r0
        L_0x00bc:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.MasterDocsAdapter2$deleteSelectedDocuments$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((MasterDocsAdapter2$deleteSelectedDocuments$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
