package com.pdf.read.view.pdfreader.pdfviewer.editor.service;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.service.AppMonitorService$checkForNewFiles$2", f = "AppMonitorService.kt", l = {384}, m = "invokeSuspend")
final class AppMonitorService$checkForNewFiles$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Object>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AppMonitorService this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppMonitorService$checkForNewFiles$2(AppMonitorService appMonitorService, C9872eyd3OXAZgV<? super AppMonitorService$checkForNewFiles$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = appMonitorService;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new AppMonitorService$checkForNewFiles$2(this.this$0, eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00d8, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r7, r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00dc, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r12.label
            java.lang.String r2 = "date_added"
            java.lang.String r3 = "_data"
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L_0x0029
            if (r1 != r4) goto L_0x0021
            java.lang.Object r1 = r12.L$2
            android.database.Cursor r1 = (android.database.Cursor) r1
            java.lang.Object r6 = r12.L$1
            com.pdf.read.view.pdfreader.pdfviewer.editor.service.AppMonitorService r6 = (com.pdf.read.view.pdfreader.pdfviewer.editor.service.AppMonitorService) r6
            java.lang.Object r7 = r12.L$0
            java.io.Closeable r7 = (java.io.Closeable) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)     // Catch:{ all -> 0x001e }
            goto L_0x0067
        L_0x001e:
            r13 = move-exception
            goto L_0x00d7
        L_0x0021:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x0029:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            java.lang.String r13 = "_id"
            java.lang.String r1 = "mime_type"
            java.lang.String[] r8 = new java.lang.String[]{r13, r3, r2, r1}     // Catch:{ Exception -> 0x00d5 }
            java.lang.String r9 = "date_added > ?"
            long r6 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x00d5 }
            r13 = 1000(0x3e8, float:1.401E-42)
            long r10 = (long) r13     // Catch:{ Exception -> 0x00d5 }
            long r6 = r6 / r10
            r13 = 60
            long r10 = (long) r13     // Catch:{ Exception -> 0x00d5 }
            long r6 = r6 - r10
            java.lang.String r13 = java.lang.String.valueOf(r6)     // Catch:{ Exception -> 0x00d5 }
            java.lang.String[] r10 = new java.lang.String[]{r13}     // Catch:{ Exception -> 0x00d5 }
            com.pdf.read.view.pdfreader.pdfviewer.editor.service.AppMonitorService r13 = r12.this$0     // Catch:{ Exception -> 0x00d5 }
            android.content.ContentResolver r6 = r13.getContentResolver()     // Catch:{ Exception -> 0x00d5 }
            java.lang.String r13 = "external"
            android.net.Uri r7 = android.provider.MediaStore.Files.getContentUri(r13)     // Catch:{ Exception -> 0x00d5 }
            java.lang.String r11 = "date_added DESC"
            android.database.Cursor r13 = r6.query(r7, r8, r9, r10, r11)     // Catch:{ Exception -> 0x00d5 }
            if (r13 == 0) goto L_0x00ea
            r7 = r13
            java.io.Closeable r7 = (java.io.Closeable) r7     // Catch:{ Exception -> 0x00d5 }
            com.pdf.read.view.pdfreader.pdfviewer.editor.service.AppMonitorService r13 = r12.this$0     // Catch:{ Exception -> 0x00d5 }
            r1 = r7
            android.database.Cursor r1 = (android.database.Cursor) r1     // Catch:{ all -> 0x001e }
            r6 = r13
        L_0x0067:
            boolean r13 = r1.moveToNext()     // Catch:{ all -> 0x001e }
            if (r13 == 0) goto L_0x00cd
            int r13 = r1.getColumnIndexOrThrow(r3)     // Catch:{ all -> 0x001e }
            java.lang.String r13 = r1.getString(r13)     // Catch:{ all -> 0x001e }
            int r8 = r1.getColumnIndexOrThrow(r2)     // Catch:{ all -> 0x001e }
            long r8 = r1.getLong(r8)     // Catch:{ all -> 0x001e }
            if (r13 == 0) goto L_0x0067
            java.io.File r10 = new java.io.File     // Catch:{ all -> 0x001e }
            r10.<init>(r13)     // Catch:{ all -> 0x001e }
            boolean r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.service.AppMonitorService.BsUTWEAMAI(r6, r10)     // Catch:{ all -> 0x001e }
            if (r10 == 0) goto L_0x0067
            java.util.concurrent.ConcurrentHashMap r10 = r6.recentFiles     // Catch:{ all -> 0x001e }
            boolean r10 = r10.containsKey(r13)     // Catch:{ all -> 0x001e }
            if (r10 == 0) goto L_0x00a9
            java.util.concurrent.ConcurrentHashMap r10 = r6.recentFiles     // Catch:{ all -> 0x001e }
            java.lang.Object r10 = r10.get(r13)     // Catch:{ all -> 0x001e }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r10)     // Catch:{ all -> 0x001e }
            java.lang.Number r10 = (java.lang.Number) r10     // Catch:{ all -> 0x001e }
            long r10 = r10.longValue()     // Catch:{ all -> 0x001e }
            int r10 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r10 >= 0) goto L_0x0067
        L_0x00a9:
            java.lang.Long r10 = new java.lang.Long     // Catch:{ all -> 0x001e }
            r10.<init>(r8)     // Catch:{ all -> 0x001e }
            java.util.concurrent.ConcurrentHashMap r8 = r6.recentFiles     // Catch:{ all -> 0x001e }
            r8.put(r13, r10)     // Catch:{ all -> 0x001e }
            int r8 = oOOO0O0O.oO0oOoO0.C8374OooOooO.HISPj7KHQ7     // Catch:{ all -> 0x001e }
            oOOO0O0O.oO0oOoO0.o00O0O r8 = oOOO0O0O.oO0oo00O.C8562OooO0oo.HISPj7KHQ7     // Catch:{ all -> 0x001e }
            com.pdf.read.view.pdfreader.pdfviewer.editor.service.AppMonitorService$checkForNewFiles$2$1$1 r9 = new com.pdf.read.view.pdfreader.pdfviewer.editor.service.AppMonitorService$checkForNewFiles$2$1$1     // Catch:{ all -> 0x001e }
            r9.<init>(r6, r13, r5)     // Catch:{ all -> 0x001e }
            r12.L$0 = r7     // Catch:{ all -> 0x001e }
            r12.L$1 = r6     // Catch:{ all -> 0x001e }
            r12.L$2 = r1     // Catch:{ all -> 0x001e }
            r12.label = r4     // Catch:{ all -> 0x001e }
            java.lang.Object r13 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r8, r9, r12)     // Catch:{ all -> 0x001e }
            if (r13 != r0) goto L_0x0067
            return r0
        L_0x00cd:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x001e }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r7, r5)     // Catch:{ Exception -> 0x00d5 }
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch:{ Exception -> 0x00d5 }
            goto L_0x00ea
        L_0x00d5:
            r13 = move-exception
            goto L_0x00dd
        L_0x00d7:
            throw r13     // Catch:{ all -> 0x00d8 }
        L_0x00d8:
            r0 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r7, r13)     // Catch:{ Exception -> 0x00d5 }
            throw r0     // Catch:{ Exception -> 0x00d5 }
        L_0x00dd:
            java.lang.String r0 = "AppMonitorService_FileMonitor"
            java.lang.String r1 = "Error checking for new files"
            int r13 = android.util.Log.e(r0, r1, r13)
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r13)
        L_0x00ea:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.service.AppMonitorService$checkForNewFiles$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<Object> eyd3oxazgv) {
        return ((AppMonitorService$checkForNewFiles$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
