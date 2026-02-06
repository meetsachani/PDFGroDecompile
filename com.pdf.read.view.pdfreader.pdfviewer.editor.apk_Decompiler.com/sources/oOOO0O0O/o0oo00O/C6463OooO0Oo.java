package oOOO0O0O.o0oo00o;

import com.artifex.mupdfdemo.MuPDFReaderView;
import com.grow.pdfpro.ui.activities.PdfViewActivity;
import oOOO0O0O.o0oOoo.C6409HISPj7KHQ7;
import oOOO0O0O.oO000O0O.C7204OooOOOo;
import oOOO0O0O.oO000O0O.OooO0o;

/* renamed from: oOOO0O0O.o0oo00o.OooO0Oo  reason: case insensitive filesystem */
public final class C6463OooO0Oo implements SJowARcXwM, C7204OooOOOo, C6409HISPj7KHQ7, OooO0o {
    public final /* synthetic */ PdfViewActivity o0000OO0;

    public /* synthetic */ C6463OooO0Oo(PdfViewActivity pdfViewActivity) {
        this.o0000OO0 = pdfViewActivity;
    }

    public void HISPj7KHQ7(int i) {
        MuPDFReaderView OooOoO = this.o0000OO0.OooOoO();
        if (OooOoO != null) {
            OooOoO.setDisplayedViewIndex(i);
        }
    }

    public void onContinueEditing() {
    }

    public void onDiscard() {
        PdfViewActivity pdfViewActivity = this.o0000OO0;
        C6461DxDJysLV5r dxDJysLV5r = new C6461DxDJysLV5r(pdfViewActivity, 2);
        int i = PdfViewActivity.o0000OO;
        pdfViewActivity.OoooO0(dxDJysLV5r);
    }

    public void onSave() {
        PdfViewActivity pdfViewActivity = this.o0000OO0;
        C6461DxDJysLV5r dxDJysLV5r = new C6461DxDJysLV5r(pdfViewActivity, 3);
        int i = PdfViewActivity.o0000OO;
        pdfViewActivity.OoooO0(dxDJysLV5r);
    }
}
