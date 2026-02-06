package oOOO0O0O.o0oooOoO;

import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoo.C6412SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.OooO0O0  reason: case insensitive filesystem */
public final class C7041OooO0O0 implements C6412SJowARcXwM {
    public final /* synthetic */ ChooseFileActivity o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ MasterDocsEntity o0000OOO;

    public /* synthetic */ C7041OooO0O0(ChooseFileActivity chooseFileActivity, MasterDocsEntity masterDocsEntity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = chooseFileActivity;
        this.o0000OOO = masterDocsEntity;
    }

    public final void OyIbF7L6XB(String str) {
        ChooseFileActivity chooseFileActivity = this.o0000OO;
        MasterDocsEntity masterDocsEntity = this.o0000OOO;
        switch (this.o0000OO0) {
            case 0:
                if (str.length() != 0) {
                    C7040OooO00o oooO00o = new C7040OooO00o(chooseFileActivity, masterDocsEntity, str, 0);
                    int i = ChooseFileActivity.o0000OOO;
                    chooseFileActivity.OooOOOo(false, oooO00o);
                    return;
                }
                return;
            default:
                int i2 = C6378HISPj7KHQ7.HISPj7KHQ7;
                if (C6378HISPj7KHQ7.OooOOo(chooseFileActivity, String.valueOf(masterDocsEntity != null ? masterDocsEntity.getFilePath() : null), str)) {
                    C7040OooO00o oooO00o2 = new C7040OooO00o(chooseFileActivity, masterDocsEntity, str, 1);
                    int i3 = ChooseFileActivity.o0000OOO;
                    chooseFileActivity.OooOOOo(false, oooO00o2);
                    return;
                }
                C8255OooO0o0.OooooO0(chooseFileActivity, R.string.incorrect_password, 0);
                return;
        }
    }
}
