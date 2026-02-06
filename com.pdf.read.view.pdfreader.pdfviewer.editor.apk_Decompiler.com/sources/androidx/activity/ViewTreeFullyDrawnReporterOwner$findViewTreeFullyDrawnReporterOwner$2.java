package androidx.activity;

import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooo000.C0592OooOOOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ViewTreeFullyDrawnReporterOwner$findViewTreeFullyDrawnReporterOwner$2 extends Lambda implements Function1<View, C0592OooOOOo> {
    public static final ViewTreeFullyDrawnReporterOwner$findViewTreeFullyDrawnReporterOwner$2 INSTANCE = new ViewTreeFullyDrawnReporterOwner$findViewTreeFullyDrawnReporterOwner$2();

    public ViewTreeFullyDrawnReporterOwner$findViewTreeFullyDrawnReporterOwner$2() {
        super(1);
    }

    public final C0592OooOOOo invoke(View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        Object tag = view.getTag(R.id.report_drawn);
        if (tag instanceof C0592OooOOOo) {
            return (C0592OooOOOo) tag;
        }
        return null;
    }
}
