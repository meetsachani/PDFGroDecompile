package oOOO0O0O.o0oo00o;

import com.grow.pdfpro.ui.activities.PdfViewActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import java.io.File;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.oO000O0O.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OyIbF7L6XB implements cWbN6pumKk {
    public final /* synthetic */ File o0000OO;
    public final /* synthetic */ PdfViewActivity o0000OO0;

    public OyIbF7L6XB(PdfViewActivity pdfViewActivity, File file) {
        this.o0000OO0 = pdfViewActivity;
        this.o0000OO = file;
    }

    public final void HISPj7KHQ7() {
        AdsControlModel.Control.EditPdf editPdfScreen;
        PdfViewActivity pdfViewActivity = this.o0000OO0;
        String string = pdfViewActivity.getResources().getString(R.string.screen_pdf_view);
        C8255OooO0o0.OooOO0o(string, "getString(...)");
        AdsControlModel.Control control = eyd3OXAZgV.HISPj7KHQ7().getControl();
        boolean z = false;
        if (!(control == null || (editPdfScreen = control.getEditPdfScreen()) == null || !editPdfScreen.getRewardEnabled())) {
            z = true;
        }
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOo00(pdfViewActivity, string, new C2516DxDJysLV5r(18, pdfViewActivity, this.o0000OO), z);
    }
}
