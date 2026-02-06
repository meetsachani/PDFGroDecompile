package oOOO0O0O.o0OO;

import android.app.Activity;
import android.widget.Toast;
import com.artifex.mupdfdemo.MuPDFCore;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.io.File;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0oOoo.C6412SJowARcXwM;

public final class BsUTWEAMAI implements C6412SJowARcXwM {
    public final Object o0000OO;
    public final long o0000OO0;
    public final Object o0000OOO;
    public final Object o0000OOo;

    public /* synthetic */ BsUTWEAMAI(Object obj, Object obj2, Object obj3, long j) {
        this.o0000OO = obj;
        this.o0000OOO = obj2;
        this.o0000OOo = obj3;
        this.o0000OO0 = j;
    }

    public void OyIbF7L6XB(String str) {
        boolean z;
        String str2 = (String) this.o0000OOO;
        Activity activity = (Activity) this.o0000OO;
        try {
            MuPDFCore muPDFCore = new MuPDFCore(activity, str2);
            z = muPDFCore.authenticatePassword(str);
            muPDFCore.stopAlerts();
            muPDFCore.onDestroy();
        } catch (Exception unused) {
            z = true;
        }
        if (z) {
            C5505OooOOO0.o00000O0((Activity) this.o0000OO, (File) this.o0000OOo, str, this.o0000OO0, (DxDJysLV5r) null);
            return;
        }
        Toast.makeText(activity, R.string.incorrect_password, 0).show();
    }
}
