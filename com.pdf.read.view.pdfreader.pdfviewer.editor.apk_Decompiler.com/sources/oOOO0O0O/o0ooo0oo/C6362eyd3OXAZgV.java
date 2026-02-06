package oOOO0O0O.o0oOo0Oo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.FeedbackCategoryData;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0oOo0O.C6346R7N8DF4OVS;
import oOOO0O0O.o0oOo0OO.C6353Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oOo0Oo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C6362eyd3OXAZgV extends OooO0OO {
    @NotNull
    private ArrayList<FeedbackCategoryData> feedbackData;
    @NotNull
    private final Function1<Boolean, Unit> onSelectListener;
    private int selectFeedback;

    public C6362eyd3OXAZgV(ArrayList arrayList, C6353Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(arrayList, "feedbackData");
        this.feedbackData = arrayList;
        this.onSelectListener = wja3o2vx62;
    }

    public final void DxDJysLV5r(int i) {
        this.selectFeedback = i;
    }

    public final Function1 HISPj7KHQ7() {
        return this.onSelectListener;
    }

    public final int Wja3o2vx62() {
        return this.selectFeedback;
    }

    public final void eyd3OXAZgV(ArrayList arrayList) {
        C8255OooO0o0.OooOOO0(arrayList, "<set-?>");
        this.feedbackData = arrayList;
    }

    public final int getItemCount() {
        return this.feedbackData.size();
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C6360Wja3o2vx62 wja3o2vx62 = (C6360Wja3o2vx62) oooOO0o;
        C8255OooO0o0.OooOOO0(wja3o2vx62, "holder");
        FeedbackCategoryData feedbackCategoryData = this.feedbackData.get(i);
        C8255OooO0o0.OooOO0o(feedbackCategoryData, "get(...)");
        wja3o2vx62.HISPj7KHQ7(i, feedbackCategoryData);
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_feedback_type, viewGroup, false);
        int i2 = R.id.feedbackTypeSelect;
        AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.feedbackTypeSelect, inflate);
        if (appCompatImageView != null) {
            i2 = R.id.feedbackTypeTxt;
            AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.feedbackTypeTxt, inflate);
            if (appCompatTextView != null) {
                return new C6360Wja3o2vx62(this, new C6346R7N8DF4OVS((ConstraintLayout) inflate, appCompatImageView, appCompatTextView));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i2)));
    }
}
