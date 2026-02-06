package oOOO0O0O.o0oo00o;

import com.artifex.mupdfdemo.MuPDFCore;
import com.artifex.mupdfdemo.MuPDFReaderView;
import com.artifex.mupdfdemo.SearchTask;
import com.artifex.mupdfdemo.SearchTaskResult;
import com.grow.pdfpro.ui.activities.PdfViewActivity;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0O0 extends SearchTask {
    public final /* synthetic */ PdfViewActivity HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO0O0(PdfViewActivity pdfViewActivity, MuPDFCore muPDFCore) {
        super(pdfViewActivity, muPDFCore);
        this.HISPj7KHQ7 = pdfViewActivity;
    }

    public final void onTextFound(SearchTaskResult searchTaskResult) {
        C8255OooO0o0.OooOOO0(searchTaskResult, "result");
        SearchTaskResult.set(searchTaskResult);
        PdfViewActivity pdfViewActivity = this.HISPj7KHQ7;
        MuPDFReaderView OooOoO = pdfViewActivity.OooOoO();
        if (OooOoO != null) {
            OooOoO.setDisplayedViewIndex(searchTaskResult.pageNumber);
        }
        MuPDFReaderView OooOoO2 = pdfViewActivity.OooOoO();
        if (OooOoO2 != null) {
            OooOoO2.resetupChildren();
        }
    }
}
