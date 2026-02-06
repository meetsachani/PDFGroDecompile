package oOOO0O0O.o0oo00o;

import android.content.Intent;
import android.net.Uri;
import com.artifex.mupdfdemo.MuPDFCore;
import com.grow.pdfpro.ui.activities.PdfViewActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o0oo00o.DxDJysLV5r  reason: case insensitive filesystem */
public final /* synthetic */ class C6461DxDJysLV5r implements Function0 {
    public final /* synthetic */ PdfViewActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6461DxDJysLV5r(PdfViewActivity pdfViewActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = pdfViewActivity;
    }

    public final Object invoke() {
        switch (this.o0000OO0) {
            case 0:
                return PdfViewActivity.OooO0oO(this.o0000OO);
            case 1:
                return PdfViewActivity.OooO0o0(this.o0000OO);
            case 2:
                this.o0000OO.finish();
                return Unit.INSTANCE;
            case 3:
                PdfViewActivity pdfViewActivity = this.o0000OO;
                MuPDFCore OooOo = pdfViewActivity.OooOo();
                if (OooOo != null) {
                    OooOo.save();
                }
                pdfViewActivity.finish();
                return Unit.INSTANCE;
            case 4:
                PdfViewActivity pdfViewActivity2 = this.o0000OO;
                Uri OooOoo = pdfViewActivity2.OooOoo();
                String str = null;
                String absolutePath = new File(Uri.decode(OooOoo != null ? OooOoo.getEncodedPath() : null)).getAbsolutePath();
                Intent intent = pdfViewActivity2.getIntent();
                if (intent != null) {
                    str = intent.getStringExtra("password");
                }
                if (str == null) {
                    str = "";
                }
                C5505OooOOO0.o00000Oo(pdfViewActivity2, absolutePath, str);
                return Unit.INSTANCE;
            default:
                Intent intent2 = new Intent();
                intent2.setAction("delete_document");
                intent2.putExtra("action", "delete_document");
                PdfViewActivity pdfViewActivity3 = this.o0000OO;
                if (HISPj7KHQ7.eyd3OXAZgV(pdfViewActivity3) && pdfViewActivity3 != null) {
                    pdfViewActivity3.setResult(-1, intent2);
                }
                pdfViewActivity3.finish();
                return Unit.INSTANCE;
        }
    }
}
