package oOOO0O0O.oO0000o0;

import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.C0372OooOO0o;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.model.PaywallFeatureModel;
import java.util.List;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.o0oooooo.C7178OooOoo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 extends C0372OooOO0o {
    public final /* synthetic */ Wja3o2vx62 Wja3o2vx62;
    @NotNull
    private final C7178OooOoo binding;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, C7178OooOoo oooOoo) {
        super(oooOoo.HISPj7KHQ7());
        this.Wja3o2vx62 = wja3o2vx62;
        this.binding = oooOoo;
    }

    public final void HISPj7KHQ7(int i, List list) {
        C8255OooO0o0.OooOOO0(list, "mFeatureList");
        C7178OooOoo oooOoo = this.binding;
        oooOoo.DxDJysLV5r.setText(C3607eyd3OXAZgV.OooOo0o(((PaywallFeatureModel) list.get(i)).getFeatureName(), this.Wja3o2vx62.mActivity));
        AppCompatImageView appCompatImageView = oooOoo.eyd3OXAZgV;
        C8255OooO0o0.OooOO0o(appCompatImageView, "ivTitleImage");
        C6676OooO0o.o0000Ooo(appCompatImageView, ((PaywallFeatureModel) list.get(i)).getIcon());
        AppCompatImageView appCompatImageView2 = oooOoo.Wja3o2vx62;
        C8255OooO0o0.OooOO0o(appCompatImageView2, "ivPremium");
        boolean isPremiumAvailable = ((PaywallFeatureModel) list.get(i)).isPremiumAvailable();
        int i2 = R.drawable.paywall_ic_item_is_not_premium;
        C6676OooO0o.o0000Ooo(appCompatImageView2, isPremiumAvailable ? R.drawable.paywall_ic_item_is_premium : R.drawable.paywall_ic_item_is_not_premium);
        AppCompatImageView appCompatImageView3 = oooOoo.HISPj7KHQ7;
        C8255OooO0o0.OooOO0o(appCompatImageView3, "ivBasic");
        if (((PaywallFeatureModel) list.get(i)).isBasicAvailable()) {
            i2 = R.drawable.paywall_ic_item_is_premium;
        }
        C6676OooO0o.o0000Ooo(appCompatImageView3, i2);
    }
}
