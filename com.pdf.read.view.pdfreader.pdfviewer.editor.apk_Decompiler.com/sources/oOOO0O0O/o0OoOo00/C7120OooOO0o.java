package oOOO0O0O.o0oooo00;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.C0372OooOO0o;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import kotlin.Pair;
import oOOO0O0O.o00O0O.Wja3o2vx62;
import oOOO0O0O.oO000Ooo.C7223OooOOoo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oooo00.OooOO0o  reason: case insensitive filesystem */
public final class C7120OooOO0o extends C0372OooOO0o {
    public final /* synthetic */ HISPj7KHQ7 Wja3o2vx62;
    @NotNull
    private final C7223OooOOoo mBinding;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7120OooOO0o(HISPj7KHQ7 hISPj7KHQ7, C7223OooOOoo oooOOoo) {
        super(oooOOoo.HISPj7KHQ7());
        this.Wja3o2vx62 = hISPj7KHQ7;
        this.mBinding = oooOOoo;
    }

    public final void HISPj7KHQ7(MasterDocsEntity.AdContent adContent) {
        C7223OooOOoo oooOOoo = this.mBinding;
        boolean isAdGotFailed = adContent.isAdGotFailed();
        HISPj7KHQ7 hISPj7KHQ7 = this.Wja3o2vx62;
        if (!isAdGotFailed) {
            Activity cWbN6pumKk = hISPj7KHQ7.mActivity;
            AdDataModel adsData = adContent.getAdsData();
            ViewGroup Wja3o2vx622 = AdsLocalExtKt.Wja3o2vx62(hISPj7KHQ7.mActivity, "small_native", EventKeys.homeList, 4);
            FrameLayout frameLayout = oooOOoo.HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(frameLayout, "adFrameContainer");
            C7119OooOO0O oooOO0O = new C7119OooOO0O(oooOOoo, 0);
            C8255OooO0o0.OooOOO0(cWbN6pumKk, "activity");
            AdModuleController.showNativeAdInList$default(AdModuleController.Companion.with(), cWbN6pumKk, adsData, true, PreferenceHolder.INSTANCE.isSubscribed(cWbN6pumKk), false, true, frameLayout, Wja3o2vx622, (Pair) null, new Wja3o2vx62(oooOO0O, 4), 16, (Object) null);
        } else if (!adContent.isBannerAdGotFailed()) {
            Activity cWbN6pumKk2 = hISPj7KHQ7.mActivity;
            AdDataModel adsData2 = adContent.getAdsData();
            FrameLayout frameLayout2 = oooOOoo.HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(frameLayout2, "adFrameContainer");
            C7119OooOO0O oooOO0O2 = new C7119OooOO0O(oooOOoo, 1);
            C8255OooO0o0.OooOOO0(cWbN6pumKk2, "activity");
            AdModuleController.showInlineBannerAdsInList$default(AdModuleController.Companion.with(), cWbN6pumKk2, adsData2, true, PreferenceHolder.INSTANCE.isSubscribed(cWbN6pumKk2), frameLayout2, (String) null, true, 50, new Wja3o2vx62(oooOO0O2, 3), 32, (Object) null);
        } else {
            FrameLayout frameLayout3 = oooOOoo.HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(frameLayout3, "adFrameContainer");
            frameLayout3.setVisibility(8);
        }
    }
}
