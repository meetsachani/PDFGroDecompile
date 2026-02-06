package oOOO0O0O.o0o0OO0O;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.google.android.gms.ads.AdView;
import com.grow.common.utilities.ads.BannerAdListener;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.grow.common.utilities.ads.shimmer.ShimmerFrameLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0o0OO0O.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C6274Wja3o2vx62 implements Function1 {
    public final /* synthetic */ FrameLayout o0000OO;
    public final /* synthetic */ String o0000OO0;
    public final /* synthetic */ boolean o0000OOO;
    public final /* synthetic */ Ref$ObjectRef o0000OOo;
    public final /* synthetic */ BannerAdListener o0000Oo;
    public final /* synthetic */ Ref$ObjectRef o0000Oo0;
    public final /* synthetic */ Function0 o0000OoO;
    public final /* synthetic */ String o0000o;
    public final /* synthetic */ Ref$ObjectRef o0000o0;
    public final /* synthetic */ Context o0000o0O;
    public final /* synthetic */ String o0000o0o;
    public final /* synthetic */ String o0000oO0;
    public final /* synthetic */ boolean o0000oOO;
    public final /* synthetic */ int o0000oOo;

    public /* synthetic */ C6274Wja3o2vx62(String str, FrameLayout frameLayout, boolean z, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, BannerAdListener bannerAdListener, C6269HISPj7KHQ7 hISPj7KHQ7, Ref$ObjectRef ref$ObjectRef3, Context context, String str2, String str3, String str4, boolean z2, int i) {
        this.o0000OO0 = str;
        this.o0000OO = frameLayout;
        this.o0000OOO = z;
        this.o0000OOo = ref$ObjectRef;
        this.o0000Oo0 = ref$ObjectRef2;
        this.o0000Oo = bannerAdListener;
        this.o0000OoO = hISPj7KHQ7;
        this.o0000o0 = ref$ObjectRef3;
        this.o0000o0O = context;
        this.o0000o0o = str2;
        this.o0000o = str3;
        this.o0000oO0 = str4;
        this.o0000oOO = z2;
        this.o0000oOo = i;
    }

    public final Object invoke(Object obj) {
        AdDataModel adDataModel = (AdDataModel) obj;
        if ((adDataModel != null ? adDataModel.getMBannerAdView() : null) == null || !Wja3o2vx62.Ooooo0o(adDataModel.getLoadedTime(), C6287DxDJysLV5r.Wja3o2vx62())) {
            this.o0000OoO.invoke();
            if (adDataModel == null) {
                return null;
            }
            adDataModel.setMBannerAdView((AdView) null);
            adDataModel.setOldActName((String) null);
            adDataModel.setLoadedTime(0);
            return adDataModel;
        }
        String str = this.o0000OO0;
        adDataModel.setCurrentActName(str);
        adDataModel.setCallback((Function0<Unit>) null);
        Ref$ObjectRef ref$ObjectRef = this.o0000o0;
        Context context = this.o0000o0O;
        String str2 = this.o0000o0o;
        String str3 = this.o0000o;
        String str4 = this.o0000oO0;
        FrameLayout frameLayout = this.o0000OO;
        boolean z = this.o0000OOO;
        boolean z2 = this.o0000oOO;
        int i = this.o0000oOo;
        BannerAdListener bannerAdListener = this.o0000Oo;
        boolean z3 = z;
        FrameLayout frameLayout2 = frameLayout;
        C6268DxDJysLV5r dxDJysLV5r = r1;
        C6268DxDJysLV5r dxDJysLV5r2 = new C6268DxDJysLV5r(adDataModel, ref$ObjectRef, context, str, str2, str3, str4, frameLayout, z, z2, i, bannerAdListener);
        adDataModel.setCallback(dxDJysLV5r);
        AdView mBannerAdView = adDataModel.getMBannerAdView();
        frameLayout2.setVisibility(0);
        if ((mBannerAdView != null ? mBannerAdView.getParent() : null) != null) {
            ViewParent parent = mBannerAdView.getParent();
            C8255OooO0o0.OooOO0O(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(mBannerAdView);
        }
        frameLayout2.addView(mBannerAdView);
        if (z3) {
            Ref$ObjectRef ref$ObjectRef2 = this.o0000OOo;
            ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) ref$ObjectRef2.element;
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.DxDJysLV5r();
            }
            ShimmerFrameLayout shimmerFrameLayout2 = (ShimmerFrameLayout) ref$ObjectRef2.element;
            if (shimmerFrameLayout2 != null) {
                shimmerFrameLayout2.setVisibility(8);
            }
        }
        ((AdDataModel) this.o0000Oo0.element).setBannerAndNativeInUse(true);
        if (bannerAdListener == null) {
            return null;
        }
        bannerAdListener.onAdLoad();
        return Unit.INSTANCE;
    }
}
