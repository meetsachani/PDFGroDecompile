package oOOO0O0O.o0o0O;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.ads.BannerAdListener;
import com.grow.common.utilities.ads.NativeAdListener;
import com.grow.common.utilities.ads.model.AdDataModel;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* renamed from: oOOO0O0O.o0o0O.OooO0O0  reason: case insensitive filesystem */
public final /* synthetic */ class C6208OooO0O0 implements Function0 {
    public final /* synthetic */ FrameLayout o0000OO;
    public final /* synthetic */ int o0000OO0 = 0;
    public final /* synthetic */ boolean o0000OOO;
    public final /* synthetic */ boolean o0000OOo;
    public final /* synthetic */ Object o0000Oo;
    public final /* synthetic */ Context o0000Oo0;
    public final /* synthetic */ Object o0000OoO;
    public final /* synthetic */ Serializable o0000o0;
    public final /* synthetic */ Object o0000o0O;

    public /* synthetic */ C6208OooO0O0(Activity activity, AdDataModel adDataModel, boolean z, boolean z2, ViewGroup viewGroup, Pair pair, FrameLayout frameLayout, NativeAdListener nativeAdListener) {
        this.o0000Oo0 = activity;
        this.o0000Oo = adDataModel;
        this.o0000OOO = z;
        this.o0000OOo = z2;
        this.o0000OoO = viewGroup;
        this.o0000o0 = pair;
        this.o0000OO = frameLayout;
        this.o0000o0O = nativeAdListener;
    }

    public final Object invoke() {
        switch (this.o0000OO0) {
            case 0:
                return AdModuleController.showNativeAdInList$lambda$2((Activity) this.o0000Oo0, (AdDataModel) this.o0000Oo, this.o0000OOO, this.o0000OOo, (ViewGroup) this.o0000OoO, (Pair) this.o0000o0, this.o0000OO, (NativeAdListener) this.o0000o0O);
            default:
                return AdModuleController.showBannerAdsWithoutCaching$lambda$21(this.o0000Oo0, (String) this.o0000Oo, (String) this.o0000OoO, (String) this.o0000o0, this.o0000OO, this.o0000OOO, this.o0000OOo, (BannerAdListener) this.o0000o0O);
        }
    }

    public /* synthetic */ C6208OooO0O0(Context context, String str, String str2, String str3, FrameLayout frameLayout, boolean z, boolean z2, BannerAdListener bannerAdListener) {
        this.o0000Oo0 = context;
        this.o0000Oo = str;
        this.o0000OoO = str2;
        this.o0000o0 = str3;
        this.o0000OO = frameLayout;
        this.o0000OOO = z;
        this.o0000OOo = z2;
        this.o0000o0O = bannerAdListener;
    }
}
