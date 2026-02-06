package oOOO0O0O.o0oOo0Oo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.grow.common.utilities.feedback.custom.SquareCardLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0oOo0O.C6343BsUTWEAMAI;
import oOOO0O0O.o0oOo0OO.C6350DxDJysLV5r;
import oOOO0O0O.o0oOo0OO.C6353Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oOo0Oo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C6361cWbN6pumKk extends OooO0OO {
    @NotNull
    private Function0<Unit> onClickListener;
    @NotNull
    private Function1<? super Integer, Unit> onRemoveListener;
    @NotNull
    private ArrayList<String> paths;

    public C6361cWbN6pumKk(ArrayList arrayList, C6350DxDJysLV5r dxDJysLV5r, C6353Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(arrayList, "paths");
        this.paths = arrayList;
        this.onClickListener = dxDJysLV5r;
        this.onRemoveListener = wja3o2vx62;
    }

    public final Function0 HISPj7KHQ7() {
        return this.onClickListener;
    }

    public final Function1 Wja3o2vx62() {
        return this.onRemoveListener;
    }

    public final int getItemCount() {
        return this.paths.size();
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C6359R7N8DF4OVS r7n8df4ovs = (C6359R7N8DF4OVS) oooOO0o;
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "holder");
        String str = this.paths.get(i);
        C8255OooO0o0.OooOO0o(str, "get(...)");
        r7n8df4ovs.HISPj7KHQ7(i, str);
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_feedback_image_preview, viewGroup, false);
        int i2 = R.id.addFeedback;
        AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.addFeedback, inflate);
        if (appCompatImageView != null) {
            i2 = R.id.feedbackPreview;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.feedbackPreview, inflate);
            if (appCompatImageView2 != null) {
                i2 = R.id.imageCardContainer;
                if (((SquareCardLayout) HISPj7KHQ7.OooOO0o(R.id.imageCardContainer, inflate)) != null) {
                    i2 = R.id.previewContainer;
                    if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.previewContainer, inflate)) != null) {
                        i2 = R.id.previewRemove;
                        AppCompatImageView appCompatImageView3 = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.previewRemove, inflate);
                        if (appCompatImageView3 != null) {
                            return new C6359R7N8DF4OVS(this, new C6343BsUTWEAMAI((ConstraintLayout) inflate, appCompatImageView, appCompatImageView2, appCompatImageView3));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i2)));
    }
}
