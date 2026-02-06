package oOOO0O0O.oO0000o0;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.model.PaywallFeatureModel;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0oooooo.C7178OooOoo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class Wja3o2vx62 extends OooO0OO {
    /* access modifiers changed from: private */
    @NotNull
    public final Activity mActivity;
    @NotNull
    private final List<PaywallFeatureModel> mFeatureList;

    public Wja3o2vx62(Activity activity, ArrayList arrayList) {
        C8255OooO0o0.OooOOO0(activity, "mActivity");
        this.mActivity = activity;
        this.mFeatureList = arrayList;
    }

    public final int getItemCount() {
        return this.mFeatureList.size();
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) oooOO0o;
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "holder");
        hISPj7KHQ7.HISPj7KHQ7(i, this.mFeatureList);
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_paywall_feature, viewGroup, false);
        int i2 = R.id.ivBasic;
        AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.ivBasic, inflate);
        if (appCompatImageView != null) {
            i2 = R.id.ivPremium;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.ivPremium, inflate);
            if (appCompatImageView2 != null) {
                i2 = R.id.ivTitleImage;
                AppCompatImageView appCompatImageView3 = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.ivTitleImage, inflate);
                if (appCompatImageView3 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                    i2 = R.id.tvTitle;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvTitle, inflate);
                    if (appCompatTextView != null) {
                        return new HISPj7KHQ7(this, new C7178OooOoo(constraintLayout, appCompatImageView, appCompatImageView2, appCompatImageView3, appCompatTextView));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i2)));
    }
}
