package oOOO0O0O.o0oo0OOO;

import android.content.Intent;
import com.grow.pdfpro.ui.activities.ExecutingSuccessActivity;
import com.inmobi.media.A6;
import com.inmobi.media.L6;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;

/* renamed from: oOOO0O0O.o0oo0OOO.OooO0O0  reason: case insensitive filesystem */
public final /* synthetic */ class C6521OooO0O0 implements Runnable {
    public final /* synthetic */ long o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ int o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    public /* synthetic */ C6521OooO0O0(Object obj, long j, int i, int i2) {
        this.o0000OO0 = i2;
        this.o0000OOo = obj;
        this.o0000OO = j;
        this.o0000OOO = i;
    }

    public final void run() {
        int i = this.o0000OOO;
        long j = this.o0000OO;
        Object obj = this.o0000OOo;
        switch (this.o0000OO0) {
            case 0:
                L6.b((A6) obj, j, i);
                return;
            default:
                int i2 = ChooseFileActivity.o0000OOO;
                ChooseFileActivity chooseFileActivity = (ChooseFileActivity) obj;
                if (chooseFileActivity != null) {
                    Intent intent = new Intent(chooseFileActivity, ExecutingSuccessActivity.class);
                    intent.putExtra("DOCUMENT_ID", j);
                    intent.putExtra("TOOL_TYPE", i);
                    chooseFileActivity.startActivity(intent);
                }
                chooseFileActivity.finish();
                return;
        }
    }
}
