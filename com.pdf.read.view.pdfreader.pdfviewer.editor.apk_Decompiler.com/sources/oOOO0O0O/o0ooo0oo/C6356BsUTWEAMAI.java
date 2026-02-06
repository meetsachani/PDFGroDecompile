package oOOO0O0O.o0oOo0Oo;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.grow.common.utilities.feedback.custom.CustomTextView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.FeedbackSubCategoryData;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0OOOo0o.C4056HISPj7KHQ7;
import oOOO0O0O.o0oOo0O.C6344DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oOo0Oo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C6356BsUTWEAMAI extends OooO0OO {
    @NotNull
    private final Activity activity;
    @NotNull
    private ArrayList<FeedbackSubCategoryData> feedbackCategories;
    @NotNull
    private final Function2<String, String, Unit> onClickTitle;

    public C6356BsUTWEAMAI(Activity activity2, ArrayList arrayList, C4056HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(activity2, "activity");
        this.activity = activity2;
        this.feedbackCategories = arrayList;
        this.onClickTitle = hISPj7KHQ7;
    }

    public final ArrayList HISPj7KHQ7() {
        return this.feedbackCategories;
    }

    public final Function2 Wja3o2vx62() {
        return this.onClickTitle;
    }

    public final int getItemCount() {
        return this.feedbackCategories.size();
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C6357DxDJysLV5r dxDJysLV5r = (C6357DxDJysLV5r) oooOO0o;
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "holder");
        FeedbackSubCategoryData feedbackSubCategoryData = this.feedbackCategories.get(i);
        C8255OooO0o0.OooOO0o(feedbackSubCategoryData, "get(...)");
        dxDJysLV5r.HISPj7KHQ7(i, feedbackSubCategoryData);
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_dialog_help, viewGroup, false);
        int i2 = R.id.helpText;
        CustomTextView customTextView = (CustomTextView) HISPj7KHQ7.OooOO0o(R.id.helpText, inflate);
        if (customTextView != null) {
            i2 = R.id.helpView;
            View OooOO0o = HISPj7KHQ7.OooOO0o(R.id.helpView, inflate);
            if (OooOO0o != null) {
                return new C6357DxDJysLV5r(this, new C6344DxDJysLV5r((ConstraintLayout) inflate, customTextView, OooOO0o));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i2)));
    }
}
