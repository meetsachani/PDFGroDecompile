package oOOO0O0O.oO000oO0;

import androidx.activity.result.ActivityResult;
import androidx.fragment.app.FragmentActivity;
import com.itextpdf.text.xml.xmp.PdfSchema;
import com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment;
import oOOO0O0O.Oooo0.HISPj7KHQ7;
import oOOO0O0O.o0o0OOOO.C6290eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

public final /* synthetic */ class Wja3o2vx62 implements HISPj7KHQ7 {
    public final /* synthetic */ MasterDocsFragment o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ Wja3o2vx62(MasterDocsFragment masterDocsFragment, int i) {
        this.o0000OO0 = i;
        this.o0000OO = masterDocsFragment;
    }

    public void HISPj7KHQ7(Object obj) {
        FragmentActivity activity;
        switch (this.o0000OO0) {
            case 0:
                MasterDocsFragment.cWbN6pumKk(this.o0000OO, (ActivityResult) obj);
                return;
            default:
                C8255OooO0o0.OooOOO0((ActivityResult) obj, "activityResult");
                MasterDocsFragment masterDocsFragment = this.o0000OO;
                FragmentActivity activity2 = masterDocsFragment.getActivity();
                if ((activity2 != null ? C8259OooOO0O.OooOo00(activity2, "application/pdf") : null) == null && (activity = masterDocsFragment.getActivity()) != null) {
                    C8259OooOO0O.OooooO0(activity, PdfSchema.DEFAULT_XPATH_ID, new C6290eyd3OXAZgV(11));
                    return;
                }
                return;
        }
    }
}
