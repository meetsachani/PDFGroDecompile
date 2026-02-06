package com.grow.pdfpro.ui.activities;

import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.io.File;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0oOoOoO.C6394HISPj7KHQ7;
import oOOO0O0O.oO0oO.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class HISPj7KHQ7 implements oOOO0O0O.oO000O0.HISPj7KHQ7 {
    public final /* synthetic */ C6394HISPj7KHQ7 o0000OO;
    public final /* synthetic */ ExecutingSuccessActivity o0000OO0;

    public HISPj7KHQ7(ExecutingSuccessActivity executingSuccessActivity, C6394HISPj7KHQ7 hISPj7KHQ7) {
        this.o0000OO0 = executingSuccessActivity;
        this.o0000OO = hISPj7KHQ7;
    }

    public final void HISPj7KHQ7(String str) {
        String filePath;
        MasterDocsEntity masterDocsEntity;
        ExecutingSuccessActivity executingSuccessActivity = this.o0000OO0;
        MasterDocsEntity OooOOO = executingSuccessActivity.OooOOO();
        if (OooOOO != null && (filePath = OooOOO.getFilePath()) != null) {
            File file = new File(filePath);
            if (!file.exists()) {
                C8255OooO0o0.OooooO0(executingSuccessActivity, R.string.file_not_found, 0);
                return;
            }
            File file2 = new File(file.getParent(), C0810OooO0o.OooO0oo(C5505OooOOO0.o0000(str), ".", OyIbF7L6XB.Oooo0(file)));
            if (file.renameTo(file2)) {
                MasterDocsEntity OooOOO2 = executingSuccessActivity.OooOOO();
                if (OooOOO2 != null) {
                    String name = file2.getName();
                    String str2 = name;
                    C8255OooO0o0.OooOO0o(name, "getName(...)");
                    String absolutePath = file2.getAbsolutePath();
                    C8255OooO0o0.OooOO0o(absolutePath, "getAbsolutePath(...)");
                    masterDocsEntity = MasterDocsEntity.copy$default(OooOOO2, 0, str2, absolutePath, false, System.currentTimeMillis(), file2.length(), (String) null, (String) null, false, false, 0, false, false, false, (MasterDocsEntity.AdContent) null, 32713, (Object) null);
                } else {
                    masterDocsEntity = null;
                }
                kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new ExecutingSuccessActivity$setupClickListeners$2$5$renameDialog$1$onRenameDialog$1$1(executingSuccessActivity, masterDocsEntity, this.o0000OO, (C9872eyd3OXAZgV<? super ExecutingSuccessActivity$setupClickListeners$2$5$renameDialog$1$onRenameDialog$1$1>) null), 3);
                return;
            }
            ParentBaseActivity context = executingSuccessActivity.getContext();
            if (context != null) {
                C8255OooO0o0.OooooOO(context, 0, "Failed to rename file");
            }
        }
    }
}
