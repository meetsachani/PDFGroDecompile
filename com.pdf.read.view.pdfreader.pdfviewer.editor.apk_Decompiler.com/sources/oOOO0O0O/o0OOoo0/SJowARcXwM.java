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

public final class SJowARcXwM {
    @NotNull
    private final Activity activity;
    @NotNull
    private final C6414cWbN6pumKk callback;
    @Nullable
    private final MasterDocsEntity docsEntity;
    @NotNull
    private final ExecutorService executor;
    @Nullable
    private final String password;

    public SJowARcXwM(Activity activity2, MasterDocsEntity masterDocsEntity, String str, C6474R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(activity2, "activity");
        this.activity = activity2;
        this.docsEntity = masterDocsEntity;
        this.password = str;
        this.callback = r7n8df4ovs;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        C8255OooO0o0.OooOO0o(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.executor = newSingleThreadExecutor;
    }

    public static void HISPj7KHQ7(SJowARcXwM sJowARcXwM) {
        try {
            sJowARcXwM.getClass();
            sJowARcXwM.callback.getClass();
            MasterDocsEntity masterDocsEntity = sJowARcXwM.docsEntity;
            File OoooOOO = C6887OooO0oo.OoooOOO(masterDocsEntity != null ? masterDocsEntity.getFilePath() : null);
            if (OoooOOO == null || !C8259OooOO0O.OoooOO0(OoooOOO)) {
                sJowARcXwM.callback.onFailure(new Exception("This is not PDF Document please pickup valid PDF Document"));
            } else {
                sJowARcXwM.BsUTWEAMAI();
            }
        } catch (Exception e) {
            e.getMessage();
            sJowARcXwM.getClass();
            e.printStackTrace();
            sJowARcXwM.callback.onFailure(e);
        }
    }

    public static Unit Wja3o2vx62(SJowARcXwM sJowARcXwM, String str, File file, Long l) {
        MasterDocsEntity masterDocsEntity;
        SJowARcXwM sJowARcXwM2 = sJowARcXwM;
        long id = sJowARcXwM2.docsEntity.getId();
        if (l == null || !C3595DxDJysLV5r.OooOOO0(str)) {
            masterDocsEntity = MasterDocsEntity.copy$default(sJowARcXwM2.docsEntity, 0, (String) null, (String) null, false, 0, 0, (String) null, (String) null, false, false, 0, false, false, false, (MasterDocsEntity.AdContent) null, 32767, (Object) null);
        } else {
            MasterDocsEntity masterDocsEntity2 = sJowARcXwM2.docsEntity;
            int i = C6378HISPj7KHQ7.HISPj7KHQ7;
            boolean OooOOoo = C6378HISPj7KHQ7.OooOOoo(sJowARcXwM2.activity, str == null ? "" : str);
            masterDocsEntity = MasterDocsEntity.copy$default(masterDocsEntity2, l.longValue(), (String) null, (String) null, false, System.currentTimeMillis(), file.length(), (String) null, (String) null, OooOOoo, false, System.currentTimeMillis(), false, false, false, (MasterDocsEntity.AdContent) null, 31438, (Object) null);
        }
        DocumentsDao OooOooo = C8255OooO0o0.OooOooo(sJowARcXwM2.activity);
        if (masterDocsEntity.getId() != id) {
            OooOooo.deleteDocumentById(id);
            OooOooo.insert(masterDocsEntity);
        } else {
            OooOooo.update(masterDocsEntity);
        }
        masterDocsEntity.getFilePath();
        sJowARcXwM2.callback.HISPj7KHQ7(new File(masterDocsEntity.getFilePath()), masterDocsEntity.getId());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0091, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0095, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void BsUTWEAMAI() {
        /*
            r7 = this;
            oOOO0O0O.o0oOoo.cWbN6pumKk r0 = r7.callback
            r0.getClass()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r0 = r7.docsEntity
            r1 = 0
            if (r0 == 0) goto L_0x000f
            java.lang.String r0 = r0.getFilePath()
            goto L_0x0010
        L_0x000f:
            r0 = r1
        L_0x0010:
            java.lang.String r2 = r7.password
            boolean r3 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOOO0(r0)
            if (r3 == 0) goto L_0x009c
            boolean r3 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOOO0(r2)
            if (r3 != 0) goto L_0x0020
            goto L_0x009c
        L_0x0020:
            java.io.File r3 = new java.io.File     // Catch:{ Exception -> 0x004e }
            java.lang.String r4 = java.lang.String.valueOf(r0)     // Catch:{ Exception -> 0x004e }
            r3.<init>(r4)     // Catch:{ Exception -> 0x004e }
            java.lang.String r4 = ".decrypted_"
            java.lang.String r5 = ".pdf"
            java.io.File r6 = r3.getParentFile()     // Catch:{ Exception -> 0x004e }
            java.io.File r4 = java.io.File.createTempFile(r4, r5, r6)     // Catch:{ Exception -> 0x004e }
            oOOO0O0O.oO00Ooo.Wja3o2vx62 r2 = oOOO0O0O.oO00Ooo.C7386Wja3o2vx62.OooOOO(r3, r2)     // Catch:{ Exception -> 0x004e }
            r2.OooOOoo()     // Catch:{ all -> 0x008f }
            r2.OooOOOo(r4)     // Catch:{ all -> 0x008f }
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x008f }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r1)     // Catch:{ Exception -> 0x004e }
            boolean r1 = r3.delete()     // Catch:{ Exception -> 0x004e }
            if (r1 == 0) goto L_0x0050
            r4.renameTo(r3)     // Catch:{ Exception -> 0x004e }
            goto L_0x0050
        L_0x004e:
            r0 = move-exception
            goto L_0x0096
        L_0x0050:
            oOOO0O0O.o0oOoo.cWbN6pumKk r1 = r7.callback
            r1.getClass()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r1 = r7.docsEntity
            if (r1 == 0) goto L_0x0082
            java.io.File r1 = new java.io.File     // Catch:{ Exception -> 0x0078 }
            java.lang.String r2 = java.lang.String.valueOf(r0)     // Catch:{ Exception -> 0x0078 }
            r1.<init>(r2)     // Catch:{ Exception -> 0x0078 }
            android.app.Activity r2 = r7.activity     // Catch:{ Exception -> 0x0078 }
            java.util.List r3 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo0o0(r1)     // Catch:{ Exception -> 0x0078 }
            java.lang.String r4 = "application/pdf"
            java.util.List r4 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo0o0(r4)     // Catch:{ Exception -> 0x0078 }
            oOOO0O0O.o0o0OoO.Wja3o2vx62 r5 = new oOOO0O0O.o0o0OoO.Wja3o2vx62     // Catch:{ Exception -> 0x0078 }
            r6 = 4
            r5.<init>(r7, r6, r0, r1)     // Catch:{ Exception -> 0x0078 }
            oOOO0O0O.oO0oOO0O.C8259OooOO0O.o00Oo0(r2, r3, r4, r5)     // Catch:{ Exception -> 0x0078 }
            goto L_0x008e
        L_0x0078:
            r0 = move-exception
            r0.getMessage()
            oOOO0O0O.o0oOoo.cWbN6pumKk r1 = r7.callback
            r1.onFailure(r0)
            goto L_0x008e
        L_0x0082:
            oOOO0O0O.o0oOoo.cWbN6pumKk r0 = r7.callback
            java.lang.Exception r1 = new java.lang.Exception
            java.lang.String r2 = "Data Entity can not be cloneable"
            r1.<init>(r2)
            r0.onFailure(r1)
        L_0x008e:
            return
        L_0x008f:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0091 }
        L_0x0091:
            r1 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r0)     // Catch:{ Exception -> 0x004e }
            throw r1     // Catch:{ Exception -> 0x004e }
        L_0x0096:
            r0.getMessage()
            r0.printStackTrace()
        L_0x009c:
            oOOO0O0O.o0oOoo.cWbN6pumKk r0 = r7.callback
            java.lang.Exception r1 = new java.lang.Exception
            java.lang.String r2 = "Failed to Removed password from PDF"
            r1.<init>(r2)
            r0.onFailure(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOoo0.SJowARcXwM.BsUTWEAMAI():void");
    }

    public final void DxDJysLV5r() {
        this.executor.shutdownNow();
    }

    public final void eyd3OXAZgV() {
        this.executor.execute(new C4299cWbN6pumKk(this, 24));
    }
}
