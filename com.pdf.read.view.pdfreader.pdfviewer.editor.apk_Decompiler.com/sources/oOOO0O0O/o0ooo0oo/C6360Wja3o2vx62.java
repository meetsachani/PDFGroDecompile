package oOOO0O0O.o0oOo0Oo;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.C0372OooOO0o;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.FeedbackCategoryData;
import oOOO0O0O.o0oOo0O.C6346R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oOo0Oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6360Wja3o2vx62 extends C0372OooOO0o {
    public final /* synthetic */ C6362eyd3OXAZgV Wja3o2vx62;
    @NotNull
    private final C6346R7N8DF4OVS binding;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6360Wja3o2vx62(C6362eyd3OXAZgV eyd3oxazgv, C6346R7N8DF4OVS r7n8df4ovs) {
        super(r7n8df4ovs.HISPj7KHQ7());
        this.Wja3o2vx62 = eyd3oxazgv;
        this.binding = r7n8df4ovs;
    }

    public final void HISPj7KHQ7(int i, FeedbackCategoryData feedbackCategoryData) {
        this.binding.Wja3o2vx62.setText(feedbackCategoryData.getName());
        C6362eyd3OXAZgV eyd3oxazgv = this.Wja3o2vx62;
        if (eyd3oxazgv.Wja3o2vx62() == i) {
            this.binding.HISPj7KHQ7.setImageResource(R.drawable.lib_feedback_ic_theme_select);
        } else {
            this.binding.HISPj7KHQ7.setImageResource(R.drawable.lib_feedback_ic_theme_unselect);
        }
        ConstraintLayout HISPj7KHQ7 = this.binding.HISPj7KHQ7();
        C8255OooO0o0.OooOO0o(HISPj7KHQ7, "getRoot(...)");
        HISPj7KHQ7.eyd3OXAZgV(HISPj7KHQ7, new C6358HISPj7KHQ7(eyd3oxazgv, i, 0));
    }
}
