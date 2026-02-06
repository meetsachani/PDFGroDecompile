package oOOO0O0O.ooOOOOoO;

import android.content.Context;
import android.util.Log;
import android.widget.RelativeLayout;
import com.google.ads.mediation.vungle.VungleInitializer;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.vungle.ads.VungleBannerView;
import com.vungle.mediation.VungleInterstitialAdapter;
import oOOO0O0O.oO0OOOo0.C7848OoooOOO;

/* renamed from: oOOO0O0O.ooOOOOoO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C9949Wja3o2vx62 implements VungleInitializer.VungleInitializationListener {
    public final /* synthetic */ VungleInterstitialAdapter BsUTWEAMAI;
    public final /* synthetic */ String DxDJysLV5r;
    public final /* synthetic */ Context HISPj7KHQ7;
    public final /* synthetic */ AdSize Wja3o2vx62;
    public final /* synthetic */ C7848OoooOOO eyd3OXAZgV;

    public C9949Wja3o2vx62(VungleInterstitialAdapter vungleInterstitialAdapter, Context context, AdSize adSize, C7848OoooOOO ooooOOO, String str) {
        this.BsUTWEAMAI = vungleInterstitialAdapter;
        this.HISPj7KHQ7 = context;
        this.Wja3o2vx62 = adSize;
        this.eyd3OXAZgV = ooooOOO;
        this.DxDJysLV5r = str;
    }

    public final void onInitializeError(AdError adError) {
        Log.w(VungleMediationAdapter.TAG, adError.toString());
        VungleInterstitialAdapter vungleInterstitialAdapter = this.BsUTWEAMAI;
        if (vungleInterstitialAdapter.mediationBannerListener != null) {
            vungleInterstitialAdapter.mediationBannerListener.onAdFailedToLoad((MediationBannerAdapter) vungleInterstitialAdapter, adError);
        }
    }

    public final void onInitializeSuccess() {
        Context context = this.HISPj7KHQ7;
        RelativeLayout relativeLayout = new RelativeLayout(context);
        VungleInterstitialAdapter vungleInterstitialAdapter = this.BsUTWEAMAI;
        vungleInterstitialAdapter.bannerLayout = relativeLayout;
        AdSize adSize = this.Wja3o2vx62;
        int heightInPixels = adSize.getHeightInPixels(context);
        C7848OoooOOO ooooOOO = this.eyd3OXAZgV;
        if (heightInPixels <= 0) {
            heightInPixels = Math.round(((float) ooooOOO.getHeight()) * context.getResources().getDisplayMetrics().density);
        }
        vungleInterstitialAdapter.bannerLayout.setLayoutParams(new RelativeLayout.LayoutParams(adSize.getWidthInPixels(context), heightInPixels));
        vungleInterstitialAdapter.bannerAdView = new VungleBannerView(context, this.DxDJysLV5r, ooooOOO);
        vungleInterstitialAdapter.bannerAdView.setAdListener(new C9950eyd3OXAZgV(vungleInterstitialAdapter, 0));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14, -1);
        layoutParams.addRule(15, -1);
        vungleInterstitialAdapter.bannerLayout.addView(vungleInterstitialAdapter.bannerAdView, layoutParams);
        vungleInterstitialAdapter.bannerAdView.load((String) null);
    }
}
