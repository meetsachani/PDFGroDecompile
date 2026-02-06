package oOOO0O0O.o0o0O;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import com.grow.common.utilities.ads.AdLoadListener;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.ads.BannerAdListener;
import com.grow.common.utilities.ads.FullScreenLoadListener;
import com.grow.common.utilities.ads.model.AdDataModel;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: oOOO0O0O.o0o0O.DxDJysLV5r  reason: case insensitive filesystem */
public final /* synthetic */ class C6205DxDJysLV5r implements Function0 {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ int o0000OO0 = 0;
    public final /* synthetic */ int o0000OOO;
    public final /* synthetic */ boolean o0000OOo;
    public final /* synthetic */ Object o0000Oo;
    public final /* synthetic */ Object o0000Oo0;
    public final /* synthetic */ Object o0000OoO;
    public final /* synthetic */ AdLoadListener o0000o0;

    public /* synthetic */ C6205DxDJysLV5r(Context context, AdDataModel adDataModel, boolean z, String str, FrameLayout frameLayout, int i, BannerAdListener bannerAdListener) {
        this.o0000Oo0 = context;
        this.o0000Oo = adDataModel;
        this.o0000OOo = z;
        this.o0000OO = str;
        this.o0000OoO = frameLayout;
        this.o0000OOO = i;
        this.o0000o0 = bannerAdListener;
    }

    public final Object invoke() {
        switch (this.o0000OO0) {
            case 0:
                return AdModuleController.showInlineBannerAdsInList$lambda$4((Context) this.o0000Oo0, (AdDataModel) this.o0000Oo, this.o0000OOo, this.o0000OO, (FrameLayout) this.o0000OoO, this.o0000OOO, (BannerAdListener) this.o0000o0);
            default:
                return AdModuleController.loadAppOpenInOnPause$lambda$12((List) this.o0000Oo0, (Activity) this.o0000Oo, this.o0000OO, (String) this.o0000OoO, this.o0000OOO, this.o0000OOo, (FullScreenLoadListener) this.o0000o0);
        }
    }

    public /* synthetic */ C6205DxDJysLV5r(List list, Activity activity, String str, String str2, int i, boolean z, FullScreenLoadListener fullScreenLoadListener) {
        this.o0000Oo0 = list;
        this.o0000Oo = activity;
        this.o0000OO = str;
        this.o0000OoO = str2;
        this.o0000OOO = i;
        this.o0000OOo = z;
        this.o0000o0 = fullScreenLoadListener;
    }
}
