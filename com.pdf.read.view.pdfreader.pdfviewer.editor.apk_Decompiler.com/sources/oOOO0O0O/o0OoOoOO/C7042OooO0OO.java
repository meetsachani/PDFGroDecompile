package oOOO0O0O.o0oooOoO;

import android.app.Activity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoo.C6412SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.OooO0OO  reason: case insensitive filesystem */
public final class C7042OooO0OO implements C6412SJowARcXwM {
    public final /* synthetic */ Activity o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ Function2 o0000OOo;
    public final /* synthetic */ ChooseFileActivity o0000Oo;
    public final /* synthetic */ MasterDocsEntity o0000Oo0;

    public /* synthetic */ C7042OooO0OO(Activity activity, String str, Function2 function2, MasterDocsEntity masterDocsEntity, ChooseFileActivity chooseFileActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = activity;
        this.o0000OOO = str;
        this.o0000OOo = function2;
        this.o0000Oo0 = masterDocsEntity;
        this.o0000Oo = chooseFileActivity;
    }

    public final void OyIbF7L6XB(String str) {
        ChooseFileActivity chooseFileActivity = this.o0000Oo;
        MasterDocsEntity masterDocsEntity = this.o0000Oo0;
        Function2 function2 = this.o0000OOo;
        String str2 = this.o0000OOO;
        Activity activity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = C6378HISPj7KHQ7.HISPj7KHQ7;
                if (C6378HISPj7KHQ7.OooOOo(activity, str2, str)) {
                    function2.invoke(masterDocsEntity, str);
                    return;
                } else {
                    C8255OooO0o0.OooooO0(chooseFileActivity, R.string.incorrect_password, 0);
                    return;
                }
            default:
                int i2 = C6378HISPj7KHQ7.HISPj7KHQ7;
                if (C6378HISPj7KHQ7.OooOOo(activity, str2, str)) {
                    function2.invoke(masterDocsEntity, str);
                    return;
                } else {
                    C8255OooO0o0.OooooO0(chooseFileActivity, R.string.incorrect_password, 0);
                    return;
                }
        }
    }
}
