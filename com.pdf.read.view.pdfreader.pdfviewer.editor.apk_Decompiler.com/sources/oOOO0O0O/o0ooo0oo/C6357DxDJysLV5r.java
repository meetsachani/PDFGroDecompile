package oOOO0O0O.o0oOo0Oo;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.C0372OooOO0o;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.FeedbackSubCategoryData;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o0oOo0O.C6344DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oOo0Oo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C6357DxDJysLV5r extends C0372OooOO0o {
    public final /* synthetic */ C6356BsUTWEAMAI Wja3o2vx62;
    @NotNull
    private final C6344DxDJysLV5r binding;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6357DxDJysLV5r(C6356BsUTWEAMAI bsUTWEAMAI, C6344DxDJysLV5r dxDJysLV5r) {
        super(dxDJysLV5r.HISPj7KHQ7());
        this.Wja3o2vx62 = bsUTWEAMAI;
        this.binding = dxDJysLV5r;
    }

    public final void HISPj7KHQ7(int i, FeedbackSubCategoryData feedbackSubCategoryData) {
        this.binding.HISPj7KHQ7.setText(feedbackSubCategoryData.getName());
        C6356BsUTWEAMAI bsUTWEAMAI = this.Wja3o2vx62;
        if (i == bsUTWEAMAI.HISPj7KHQ7().size() - 1) {
            this.binding.Wja3o2vx62.setVisibility(8);
        } else {
            this.binding.Wja3o2vx62.setVisibility(0);
        }
        ConstraintLayout HISPj7KHQ7 = this.binding.HISPj7KHQ7();
        C8255OooO0o0.OooOO0o(HISPj7KHQ7, "getRoot(...)");
        HISPj7KHQ7.eyd3OXAZgV(HISPj7KHQ7, new C2516DxDJysLV5r(5, bsUTWEAMAI, feedbackSubCategoryData));
    }
}
