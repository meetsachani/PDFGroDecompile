package oOOO0O0O.o0oOoo0;

import android.app.Activity;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.daos.DocumentsDao;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoo.C6414cWbN6pumKk;
import oOOO0O0O.o0oo00oO.C6474R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oOoo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C6417DxDJysLV5r {
    @NotNull
    private final Activity activity;
    @NotNull
    private final C6414cWbN6pumKk callback;
    @Nullable
    private final MasterDocsEntity docsEntity;
    @NotNull
    private final ExecutorService executor;
    @NotNull
    private final String password;

    public C6417DxDJysLV5r(Activity activity2, MasterDocsEntity masterDocsEntity, String str, C6474R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(activity2, "activity");
        C8255OooO0o0.OooOOO0(str, "password");
        this.activity = activity2;
        this.docsEntity = masterDocsEntity;
        this.password = str;
        this.callback = r7n8df4ovs;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        C8255OooO0o0.OooOO0o(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.executor = newSingleThreadExecutor;
    }

    public static void HISPj7KHQ7(C6417DxDJysLV5r dxDJysLV5r) {
        try {
            dxDJysLV5r.getClass();
            dxDJysLV5r.callback.getClass();
            MasterDocsEntity masterDocsEntity = dxDJysLV5r.docsEntity;
            File OoooOOO = C6887OooO0oo.OoooOOO(masterDocsEntity != null ? masterDocsEntity.getFilePath() : null);
            if (OoooOOO == null || !C8259OooOO0O.OoooOO0(OoooOOO)) {
                dxDJysLV5r.callback.onFailure(new Exception("This is not PDF Document please pickup valid PDF Document"));
            } else {
                dxDJysLV5r.DxDJysLV5r();
            }
        } catch (Exception e) {
            e.getMessage();
            dxDJysLV5r.getClass();
            e.printStackTrace();
            dxDJysLV5r.callback.onFailure(e);
        }
    }

    public static Unit Wja3o2vx62(C6417DxDJysLV5r dxDJysLV5r, String str, File file, Long l) {
        MasterDocsEntity masterDocsEntity;
        C6417DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r;
        long id = dxDJysLV5r2.docsEntity.getId();
        if (l == null || !C3595DxDJysLV5r.OooOOO0(str)) {
            masterDocsEntity = MasterDocsEntity.copy$default(dxDJysLV5r2.docsEntity, 0, (String) null, (String) null, false, 0, 0, (String) null, (String) null, false, false, 0, false, false, false, (MasterDocsEntity.AdContent) null, 32767, (Object) null);
        } else {
            MasterDocsEntity masterDocsEntity2 = dxDJysLV5r2.docsEntity;
            int i = C6378HISPj7KHQ7.HISPj7KHQ7;
            boolean OooOOoo = C6378HISPj7KHQ7.OooOOoo(dxDJysLV5r2.activity, str == null ? "" : str);
            masterDocsEntity = MasterDocsEntity.copy$default(masterDocsEntity2, l.longValue(), (String) null, (String) null, false, System.currentTimeMillis(), file.length(), (String) null, (String) null, OooOOoo, false, System.currentTimeMillis(), false, false, false, (MasterDocsEntity.AdContent) null, 31438, (Object) null);
        }
        DocumentsDao OooOooo = C8255OooO0o0.OooOooo(dxDJysLV5r2.activity);
        if (masterDocsEntity.getId() != id) {
            OooOooo.deleteDocumentById(id);
            OooOooo.insert(masterDocsEntity);
        } else {
            OooOooo.update(masterDocsEntity);
        }
        masterDocsEntity.getFilePath();
        dxDJysLV5r2.callback.HISPj7KHQ7(new File(masterDocsEntity.getFilePath()), masterDocsEntity.getId());
        return Unit.INSTANCE;
    }

    public final void BsUTWEAMAI() {
        this.executor.shutdownNow();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00b2, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r6, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00b6, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void DxDJysLV5r() {
        /*
            r9 = this;
            oOOO0O0O.o0oOoo.cWbN6pumKk r0 = r9.callback
            r0.getClass()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r0 = r9.docsEntity
            r1 = 0
            if (r0 == 0) goto L_0x000f
            java.lang.String r0 = r0.getFilePath()
            goto L_0x0010
        L_0x000f:
            r0 = r1
        L_0x0010:
            java.lang.String r2 = r9.password
            java.lang.String r3 = "getBytes(...)"
            boolean r4 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOOO0(r0)
            if (r4 == 0) goto L_0x00ba
            boolean r4 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOOO0(r2)
            if (r4 != 0) goto L_0x0022
            goto L_0x00ba
        L_0x0022:
            java.nio.charset.Charset r4 = oOOO0O0O.oO0oOo00.eyd3OXAZgV.HISPj7KHQ7     // Catch:{ Exception -> 0x00af }
            byte[] r2 = r2.getBytes(r4)     // Catch:{ Exception -> 0x00af }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r3)     // Catch:{ Exception -> 0x00af }
            java.lang.String r5 = "Hi"
            byte[] r4 = r5.getBytes(r4)     // Catch:{ Exception -> 0x00af }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r3)     // Catch:{ Exception -> 0x00af }
            java.io.File r3 = new java.io.File     // Catch:{ Exception -> 0x00af }
            java.lang.String r5 = java.lang.String.valueOf(r0)     // Catch:{ Exception -> 0x00af }
            r3.<init>(r5)     // Catch:{ Exception -> 0x00af }
            java.lang.String r5 = ".encrypted_"
            java.lang.String r6 = ".pdf"
            java.io.File r7 = r3.getParentFile()     // Catch:{ Exception -> 0x00af }
            java.io.File r5 = java.io.File.createTempFile(r5, r6, r7)     // Catch:{ Exception -> 0x00af }
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x00af }
            r6.<init>(r5)     // Catch:{ Exception -> 0x00af }
            oOOO0O0O.o0ooO0OO.o000000O r7 = new oOOO0O0O.o0ooO0OO.o000000O     // Catch:{ all -> 0x006b }
            r7.<init>(r0, r1)     // Catch:{ all -> 0x006b }
            oOOO0O0O.o0ooO0OO.o00000O0 r8 = new oOOO0O0O.o0ooO0OO.o00000O0     // Catch:{ all -> 0x006b }
            r8.<init>(r7, r6)     // Catch:{ all -> 0x006b }
            r8.Wja3o2vx62(r2, r4)     // Catch:{ all -> 0x006b }
            r8.HISPj7KHQ7()     // Catch:{ all -> 0x006b }
            r7.R7N8DF4OVS()     // Catch:{ all -> 0x006b }
            boolean r2 = r3.delete()     // Catch:{ all -> 0x006b }
            if (r2 == 0) goto L_0x006d
            r5.renameTo(r3)     // Catch:{ all -> 0x006b }
            goto L_0x006d
        L_0x006b:
            r0 = move-exception
            goto L_0x00b1
        L_0x006d:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r6, r1)     // Catch:{ Exception -> 0x00af }
            oOOO0O0O.o0oOoo.cWbN6pumKk r1 = r9.callback
            r1.getClass()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r1 = r9.docsEntity
            if (r1 == 0) goto L_0x00a2
            java.io.File r1 = new java.io.File     // Catch:{ Exception -> 0x0098 }
            java.lang.String r2 = java.lang.String.valueOf(r0)     // Catch:{ Exception -> 0x0098 }
            r1.<init>(r2)     // Catch:{ Exception -> 0x0098 }
            android.app.Activity r2 = r9.activity     // Catch:{ Exception -> 0x0098 }
            java.util.List r3 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo0o0(r1)     // Catch:{ Exception -> 0x0098 }
            java.lang.String r4 = "application/pdf"
            java.util.List r4 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo0o0(r4)     // Catch:{ Exception -> 0x0098 }
            oOOO0O0O.o0o0OoO.Wja3o2vx62 r5 = new oOOO0O0O.o0o0OoO.Wja3o2vx62     // Catch:{ Exception -> 0x0098 }
            r6 = 3
            r5.<init>(r9, r6, r0, r1)     // Catch:{ Exception -> 0x0098 }
            oOOO0O0O.oO0oOO0O.C8259OooOO0O.o00Oo0(r2, r3, r4, r5)     // Catch:{ Exception -> 0x0098 }
            goto L_0x00ae
        L_0x0098:
            r0 = move-exception
            r0.getMessage()
            oOOO0O0O.o0oOoo.cWbN6pumKk r1 = r9.callback
            r1.onFailure(r0)
            goto L_0x00ae
        L_0x00a2:
            oOOO0O0O.o0oOoo.cWbN6pumKk r0 = r9.callback
            java.lang.Exception r1 = new java.lang.Exception
            java.lang.String r2 = "Data Entity can not be cloneable"
            r1.<init>(r2)
            r0.onFailure(r1)
        L_0x00ae:
            return
        L_0x00af:
            r0 = move-exception
            goto L_0x00b7
        L_0x00b1:
            throw r0     // Catch:{ all -> 0x00b2 }
        L_0x00b2:
            r1 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r6, r0)     // Catch:{ Exception -> 0x00af }
            throw r1     // Catch:{ Exception -> 0x00af }
        L_0x00b7:
            r0.printStackTrace()
        L_0x00ba:
            oOOO0O0O.o0oOoo.cWbN6pumKk r0 = r9.callback
            java.lang.Exception r1 = new java.lang.Exception
            java.lang.String r2 = "Failed to set password on PDF"
            r1.<init>(r2)
            r0.onFailure(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOoo0.C6417DxDJysLV5r.DxDJysLV5r():void");
    }

    public final void eyd3OXAZgV() {
        this.executor.execute(new C4299cWbN6pumKk(this, 20));
    }
}
