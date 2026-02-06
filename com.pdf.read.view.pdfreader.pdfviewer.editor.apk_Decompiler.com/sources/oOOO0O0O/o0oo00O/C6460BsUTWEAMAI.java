package oOOO0O0O.o0oo00o;

import android.view.View;
import com.grow.pdfpro.ui.activities.PdfViewActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.dialogs.ViewMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oo00o.BsUTWEAMAI  reason: case insensitive filesystem */
public final /* synthetic */ class C6460BsUTWEAMAI implements Function1 {
    public final /* synthetic */ PdfViewActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6460BsUTWEAMAI(PdfViewActivity pdfViewActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = pdfViewActivity;
    }

    public final Object invoke(Object obj) {
        PdfViewActivity pdfViewActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                return PdfViewActivity.OooO0o(pdfViewActivity, (ViewMode) obj);
            default:
                int i = PdfViewActivity.o0000OO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                pdfViewActivity.OooOOoo();
                return Unit.INSTANCE;
        }
    }
}
