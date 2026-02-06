package com.pdf.read.view.pdfreader.pdfviewer.editor.utils;

import android.app.Activity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.utils.Utils$getDocumentsFromDevices$1", f = "Utils.kt", l = {616}, m = "invokeSuspend")
final class Utils$getDocumentsFromDevices$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ Function1<ArrayList<MasterDocsEntity>, Unit> $callback;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Utils$getDocumentsFromDevices$1(Activity activity, Function1<? super ArrayList<MasterDocsEntity>, Unit> function1, C9872eyd3OXAZgV<? super Utils$getDocumentsFromDevices$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$activity = activity;
        this.$callback = function1;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new Utils$getDocumentsFromDevices$1(this.$activity, this.$callback, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:80:0x027e  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0291  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x02ba  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x02c7  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x02d1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r43) {
        /*
            r42 = this;
            r1 = r42
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r1.label
            r3 = 1
            if (r2 == 0) goto L_0x002b
            if (r2 != r3) goto L_0x0023
            java.lang.Object r2 = r1.L$3
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r4 = r1.L$2
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            java.lang.Object r5 = r1.L$1
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            java.lang.Object r6 = r1.L$0
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.daos.DocumentsDao r6 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.daos.DocumentsDao) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r43)
            r7 = r3
            r3 = r1
            r1 = r0
            goto L_0x02ad
        L_0x0023:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x002b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r43)
            android.app.Activity r2 = r1.$activity
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.daos.DocumentsDao r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOooo(r2)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            android.app.Activity r7 = r1.$activity
            java.util.ArrayList r7 = oOOO0O0O.oO000oOo.C7243HISPj7KHQ7.HISPj7KHQ7(r7)
            r6.addAll(r7)
            boolean r7 = r6.isEmpty()
            r7 = r7 ^ r3
            if (r7 == 0) goto L_0x0056
            r4.addAll(r6)
        L_0x0056:
            java.util.ArrayList r6 = new java.util.ArrayList
            java.util.List r7 = r2.getAllIds()
            java.util.Collection r7 = (java.util.Collection) r7
            r6.<init>(r7)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r6)
            java.util.ArrayList r8 = new java.util.ArrayList
            java.util.List r9 = r2.getLastModifiedItems()
            java.util.Collection r9 = (java.util.Collection) r9
            r8.<init>(r9)
            android.app.Activity r9 = r1.$activity
            java.lang.String r10 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r10)
            boolean r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt.BsUTWEAMAI()
            if (r10 == 0) goto L_0x0083
            boolean r9 = android.os.Environment.isExternalStorageManager()
            goto L_0x00a1
        L_0x0083:
            java.lang.String r10 = "android.permission.WRITE_EXTERNAL_STORAGE"
            int r10 = oOOO0O0O.o000OOo0.Wja3o2vx62.checkSelfPermission(r9, r10)
            r11 = 0
            if (r10 != 0) goto L_0x008e
            r10 = r3
            goto L_0x008f
        L_0x008e:
            r10 = r11
        L_0x008f:
            java.lang.String r12 = "android.permission.READ_EXTERNAL_STORAGE"
            int r9 = oOOO0O0O.o000OOo0.Wja3o2vx62.checkSelfPermission(r9, r12)
            if (r9 != 0) goto L_0x0099
            r9 = r3
            goto L_0x009a
        L_0x0099:
            r9 = r11
        L_0x009a:
            if (r10 == 0) goto L_0x00a0
            if (r9 == 0) goto L_0x00a0
            r9 = r3
            goto L_0x00a1
        L_0x00a0:
            r9 = r11
        L_0x00a1:
            if (r9 == 0) goto L_0x0271
            java.lang.String r12 = "date_added"
            java.lang.String r13 = "date_modified"
            java.lang.String r10 = "_id"
            java.lang.String r11 = "_display_name"
            java.lang.String r14 = "_data"
            java.lang.String r15 = "mime_type"
            java.lang.String[] r18 = new java.lang.String[]{r10, r11, r12, r13, r14, r15}
            int r9 = android.os.Build.VERSION.SDK_INT
            r10 = 29
            java.lang.String r11 = "external"
            if (r9 < r10) goto L_0x00c5
            android.net.Uri r9 = android.provider.MediaStore.Files.getContentUri(r11)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r9)
        L_0x00c2:
            r17 = r9
            goto L_0x00cd
        L_0x00c5:
            android.net.Uri r9 = android.provider.MediaStore.Files.getContentUri(r11)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r9)
            goto L_0x00c2
        L_0x00cd:
            android.app.Activity r9 = r1.$activity
            android.content.ContentResolver r16 = r9.getContentResolver()
            r20 = 0
            java.lang.String r21 = "date_added DESC"
            java.lang.String r19 = "mime_type LIKE 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' OR mime_type LIKE 'application/vnd.ms-excel' OR mime_type LIKE 'application/msword' OR mime_type LIKE 'application/vnd.openxmlformats-officedocument.presentationml.presentation' OR mime_type LIKE 'application/vnd.ms-powerpoint' OR mime_type LIKE 'text/plain' OR mime_type LIKE 'text/html' OR mime_type LIKE 'application/pdf'"
            android.database.Cursor r9 = r16.query(r17, r18, r19, r20, r21)
            if (r9 == 0) goto L_0x0271
            java.io.Closeable r9 = (java.io.Closeable) r9
            android.app.Activity r10 = r1.$activity
            r11 = r9
            android.database.Cursor r11 = (android.database.Cursor) r11     // Catch:{ all -> 0x0183 }
            boolean r12 = r11.moveToFirst()     // Catch:{ all -> 0x0183 }
            if (r12 == 0) goto L_0x025e
            java.lang.String r12 = "_id"
            int r12 = r11.getColumnIndex(r12)     // Catch:{ all -> 0x0183 }
            java.lang.String r14 = "_data"
            int r14 = r11.getColumnIndex(r14)     // Catch:{ all -> 0x0183 }
            r43 = r4
        L_0x00fa:
            long r3 = r11.getLong(r12)     // Catch:{ all -> 0x0183 }
            java.lang.String r15 = r11.getString(r14)     // Catch:{ all -> 0x0183 }
            java.io.File r13 = new java.io.File     // Catch:{ all -> 0x0183 }
            r13.<init>(r15)     // Catch:{ all -> 0x0183 }
            boolean r15 = r13.exists()     // Catch:{ all -> 0x0183 }
            if (r15 == 0) goto L_0x0239
            java.lang.Long r15 = new java.lang.Long     // Catch:{ all -> 0x0183 }
            r15.<init>(r3)     // Catch:{ all -> 0x0183 }
            r7.remove(r15)     // Catch:{ all -> 0x0183 }
            java.lang.Long r15 = new java.lang.Long     // Catch:{ all -> 0x0183 }
            r15.<init>(r3)     // Catch:{ all -> 0x0183 }
            boolean r15 = r6.contains(r15)     // Catch:{ all -> 0x0183 }
            r37 = r2
            java.lang.String r2 = "getName(...)"
            r38 = r6
            java.lang.String r6 = "getAbsolutePath(...)"
            if (r15 != 0) goto L_0x0187
            java.lang.String r15 = r13.getName()     // Catch:{ all -> 0x0183 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r15, r2)     // Catch:{ all -> 0x0183 }
            java.lang.String r2 = r13.getAbsolutePath()     // Catch:{ all -> 0x0183 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r6)     // Catch:{ all -> 0x0183 }
            boolean r20 = r13.isDirectory()     // Catch:{ all -> 0x0183 }
            long r21 = r13.lastModified()     // Catch:{ all -> 0x0183 }
            long r23 = r13.length()     // Catch:{ all -> 0x0183 }
            java.lang.String r25 = oOOO0O0O.oO0oO.OyIbF7L6XB.Oooo0(r13)     // Catch:{ all -> 0x0183 }
            java.lang.String r26 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOoo(r13)     // Catch:{ all -> 0x0183 }
            int r16 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.HISPj7KHQ7     // Catch:{ all -> 0x0183 }
            java.lang.String r13 = r13.getAbsolutePath()     // Catch:{ all -> 0x0183 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r13, r6)     // Catch:{ all -> 0x0183 }
            boolean r27 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.OooOOoo(r10, r13)     // Catch:{ all -> 0x0183 }
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r6 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity     // Catch:{ all -> 0x0183 }
            r33 = 0
            r34 = 0
            r35 = 28160(0x6e00, float:3.946E-41)
            r36 = 0
            r28 = 0
            r29 = 0
            r31 = 0
            r32 = 0
            r13 = r15
            r15 = r6
            r16 = r3
            r18 = r13
            r19 = r2
            r15.<init>(r16, r18, r19, r20, r21, r23, r25, r26, r27, r28, r29, r31, r32, r33, r34, r35, r36)     // Catch:{ all -> 0x0183 }
            r15 = r43
            r15.add(r6)     // Catch:{ all -> 0x0183 }
            r40 = r0
            r43 = r8
            r39 = r12
        L_0x017f:
            r12 = r14
            r1 = r15
            goto L_0x0246
        L_0x0183:
            r0 = move-exception
            r1 = r0
            goto L_0x026a
        L_0x0187:
            r15 = r43
            java.util.Iterator r16 = r8.iterator()     // Catch:{ all -> 0x0183 }
        L_0x018d:
            boolean r17 = r16.hasNext()     // Catch:{ all -> 0x0183 }
            if (r17 == 0) goto L_0x01cb
            java.lang.Object r17 = r16.next()     // Catch:{ all -> 0x0183 }
            r18 = r17
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.LastModifiedItemsData r18 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.LastModifiedItemsData) r18     // Catch:{ all -> 0x0183 }
            long r19 = r18.getId()     // Catch:{ all -> 0x0183 }
            int r19 = (r19 > r3 ? 1 : (r19 == r3 ? 0 : -1))
            if (r19 != 0) goto L_0x01c2
            r43 = r8
            java.lang.String r8 = r18.getName()     // Catch:{ all -> 0x0183 }
            r39 = r12
            java.lang.String r12 = r13.getName()     // Catch:{ all -> 0x0183 }
            boolean r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r12)     // Catch:{ all -> 0x0183 }
            if (r8 == 0) goto L_0x01d1
            long r18 = r18.getLastModified()     // Catch:{ all -> 0x0183 }
            long r20 = r13.lastModified()     // Catch:{ all -> 0x0183 }
            int r8 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r8 == 0) goto L_0x01c6
            goto L_0x01d1
        L_0x01c2:
            r43 = r8
            r39 = r12
        L_0x01c6:
            r8 = r43
            r12 = r39
            goto L_0x018d
        L_0x01cb:
            r43 = r8
            r39 = r12
            r17 = 0
        L_0x01d1:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.LastModifiedItemsData r17 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.LastModifiedItemsData) r17     // Catch:{ all -> 0x0183 }
            if (r17 == 0) goto L_0x0235
            java.lang.String r8 = r13.getName()     // Catch:{ all -> 0x0183 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r2)     // Catch:{ all -> 0x0183 }
            java.lang.String r2 = r13.getAbsolutePath()     // Catch:{ all -> 0x0183 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r6)     // Catch:{ all -> 0x0183 }
            boolean r20 = r13.isDirectory()     // Catch:{ all -> 0x0183 }
            r12 = r14
            r16 = r15
            long r14 = r13.lastModified()     // Catch:{ all -> 0x0183 }
            r40 = r0
            long r0 = r17.getLastModified()     // Catch:{ all -> 0x0183 }
            long r21 = java.lang.Math.max(r14, r0)     // Catch:{ all -> 0x0183 }
            long r23 = r13.length()     // Catch:{ all -> 0x0183 }
            java.lang.String r25 = oOOO0O0O.oO0oO.OyIbF7L6XB.Oooo0(r13)     // Catch:{ all -> 0x0183 }
            java.lang.String r26 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOoo(r13)     // Catch:{ all -> 0x0183 }
            boolean r28 = r17.isFavorite()     // Catch:{ all -> 0x0183 }
            int r0 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.HISPj7KHQ7     // Catch:{ all -> 0x0183 }
            java.lang.String r0 = r13.getAbsolutePath()     // Catch:{ all -> 0x0183 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r6)     // Catch:{ all -> 0x0183 }
            boolean r27 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.OooOOoo(r10, r0)     // Catch:{ all -> 0x0183 }
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r0 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity     // Catch:{ all -> 0x0183 }
            r33 = 0
            r34 = 0
            r35 = 27648(0x6c00, float:3.8743E-41)
            r36 = 0
            r29 = 0
            r31 = 0
            r32 = 0
            r1 = r16
            r15 = r0
            r16 = r3
            r18 = r8
            r19 = r2
            r15.<init>(r16, r18, r19, r20, r21, r23, r25, r26, r27, r28, r29, r31, r32, r33, r34, r35, r36)     // Catch:{ all -> 0x0183 }
            r5.add(r0)     // Catch:{ all -> 0x0183 }
            goto L_0x0246
        L_0x0235:
            r40 = r0
            goto L_0x017f
        L_0x0239:
            r1 = r43
            r40 = r0
            r37 = r2
            r38 = r6
            r43 = r8
            r39 = r12
            r12 = r14
        L_0x0246:
            boolean r0 = r11.moveToNext()     // Catch:{ all -> 0x0183 }
            if (r0 != 0) goto L_0x024d
            goto L_0x0263
        L_0x024d:
            r8 = r43
            r43 = r1
            r14 = r12
            r2 = r37
            r6 = r38
            r12 = r39
            r0 = r40
            r1 = r42
            goto L_0x00fa
        L_0x025e:
            r40 = r0
            r37 = r2
            r1 = r4
        L_0x0263:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0183 }
            r0 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r9, r0)
            goto L_0x0276
        L_0x026a:
            throw r1     // Catch:{ all -> 0x026b }
        L_0x026b:
            r0 = move-exception
            r2 = r0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r9, r1)
            throw r2
        L_0x0271:
            r40 = r0
            r37 = r2
            r1 = r4
        L_0x0276:
            boolean r0 = r7.isEmpty()
            r2 = 1
            r0 = r0 ^ r2
            if (r0 == 0) goto L_0x02ba
            java.util.ArrayList r0 = oOOO0O0O.oO0oO0.OooOO0.o000000o(r7)
            java.util.Iterator r0 = r0.iterator()
            r2 = r0
            r4 = r5
            r6 = r37
            r5 = r1
        L_0x028b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L_0x02b0
            java.lang.Object r0 = r2.next()
            java.util.List r0 = (java.util.List) r0
            r3 = r42
            r3.L$0 = r6
            r3.L$1 = r5
            r3.L$2 = r4
            r3.L$3 = r2
            r7 = 1
            r3.label = r7
            java.lang.Object r0 = r6.deleteIds(r0, r3)
            r1 = r40
            if (r0 != r1) goto L_0x02ad
            return r1
        L_0x02ad:
            r40 = r1
            goto L_0x028b
        L_0x02b0:
            r7 = 1
            r3 = r42
            r2 = r6
            r41 = r5
            r5 = r4
            r4 = r41
            goto L_0x02c0
        L_0x02ba:
            r7 = 1
            r3 = r42
            r4 = r1
            r2 = r37
        L_0x02c0:
            boolean r0 = r4.isEmpty()
            r0 = r0 ^ r7
            if (r0 == 0) goto L_0x02ca
            r2.insertAll(r4)
        L_0x02ca:
            boolean r0 = r5.isEmpty()
            r0 = r0 ^ r7
            if (r0 == 0) goto L_0x02d4
            r2.updateAll(r5)
        L_0x02d4:
            kotlin.jvm.functions.Function1<java.util.ArrayList<com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity>, kotlin.Unit> r0 = r3.$callback
            r0.invoke(r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.utils.Utils$getDocumentsFromDevices$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((Utils$getDocumentsFromDevices$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
