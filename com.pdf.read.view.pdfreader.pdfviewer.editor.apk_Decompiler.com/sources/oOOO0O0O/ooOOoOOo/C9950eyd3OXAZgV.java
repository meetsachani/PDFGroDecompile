package oOOO0O0O.ooOOOOoO;

import android.util.Log;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.vungle.ads.BaseAd;
import com.vungle.ads.VungleError;
import com.vungle.mediation.VungleInterstitialAdapter;
import oOOO0O0O.oO0OOOo0.C7822OooOOo0;
import oOOO0O0O.oO0OOOo0.OooO00o;

/* renamed from: oOOO0O0O.ooOOOOoO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C9950eyd3OXAZgV implements OooO00o, C7822OooOOo0 {
    public final /* synthetic */ VungleInterstitialAdapter o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C9950eyd3OXAZgV(VungleInterstitialAdapter vungleInterstitialAdapter, int i) {
        this.o0000OO0 = i;
        this.o0000OO = vungleInterstitialAdapter;
    }

    private final void DxDJysLV5r(BaseAd baseAd) {
    }

    private final void HISPj7KHQ7(BaseAd baseAd) {
    }

    private final void Wja3o2vx62(BaseAd baseAd) {
    }

    private final void eyd3OXAZgV(BaseAd baseAd) {
    }

    public final void onAdClicked(BaseAd baseAd) {
        switch (this.o0000OO0) {
            case 0:
                VungleInterstitialAdapter vungleInterstitialAdapter = this.o0000OO;
                if (vungleInterstitialAdapter.mediationBannerListener != null) {
                    vungleInterstitialAdapter.mediationBannerListener.onAdClicked(vungleInterstitialAdapter);
                    vungleInterstitialAdapter.mediationBannerListener.onAdOpened(vungleInterstitialAdapter);
                    return;
                }
                return;
            default:
                VungleInterstitialAdapter vungleInterstitialAdapter2 = this.o0000OO;
                if (vungleInterstitialAdapter2.mediationInterstitialListener != null) {
                    vungleInterstitialAdapter2.mediationInterstitialListener.onAdClicked(vungleInterstitialAdapter2);
                    return;
                }
                return;
        }
    }

    public final void onAdEnd(BaseAd baseAd) {
        switch (this.o0000OO0) {
            case 0:
                return;
            default:
                VungleInterstitialAdapter vungleInterstitialAdapter = this.o0000OO;
                if (vungleInterstitialAdapter.mediationInterstitialListener != null) {
                    vungleInterstitialAdapter.mediationInterstitialListener.onAdClosed(vungleInterstitialAdapter);
                    return;
                }
                return;
        }
    }

    public final void onAdFailedToLoad(BaseAd baseAd, VungleError vungleError) {
        switch (this.o0000OO0) {
            case 0:
                AdError adError = VungleMediationAdapter.getAdError(vungleError);
                Log.w(VungleMediationAdapter.TAG, adError.toString());
                VungleInterstitialAdapter vungleInterstitialAdapter = this.o0000OO;
                if (vungleInterstitialAdapter.mediationBannerListener != null) {
                    vungleInterstitialAdapter.mediationBannerListener.onAdFailedToLoad((MediationBannerAdapter) vungleInterstitialAdapter, adError);
                    return;
                }
                return;
            default:
                AdError adError2 = VungleMediationAdapter.getAdError(vungleError);
                Log.w(VungleMediationAdapter.TAG, adError2.toString());
                VungleInterstitialAdapter vungleInterstitialAdapter2 = this.o0000OO;
                if (vungleInterstitialAdapter2.mediationInterstitialListener != null) {
                    vungleInterstitialAdapter2.mediationInterstitialListener.onAdFailedToLoad((MediationInterstitialAdapter) vungleInterstitialAdapter2, adError2);
                    return;
                }
                return;
        }
    }

    public final void onAdFailedToPlay(BaseAd baseAd, VungleError vungleError) {
        switch (this.o0000OO0) {
            case 0:
                Log.w(VungleMediationAdapter.TAG, VungleMediationAdapter.getAdError(vungleError).toString());
                return;
            default:
                Log.w(VungleMediationAdapter.TAG, VungleMediationAdapter.getAdError(vungleError).toString());
                return;
        }
    }

    public final void onAdImpression(BaseAd baseAd) {
        int i = this.o0000OO0;
    }

    public final void onAdLeftApplication(BaseAd baseAd) {
        switch (this.o0000OO0) {
            case 0:
                VungleInterstitialAdapter vungleInterstitialAdapter = this.o0000OO;
                if (vungleInterstitialAdapter.mediationBannerListener != null) {
                    vungleInterstitialAdapter.mediationBannerListener.onAdLeftApplication(vungleInterstitialAdapter);
                    return;
                }
                return;
            default:
                VungleInterstitialAdapter vungleInterstitialAdapter2 = this.o0000OO;
                if (vungleInterstitialAdapter2.mediationInterstitialListener != null) {
                    vungleInterstitialAdapter2.mediationInterstitialListener.onAdLeftApplication(vungleInterstitialAdapter2);
                    return;
                }
                return;
        }
    }

    public final void onAdLoaded(BaseAd baseAd) {
        switch (this.o0000OO0) {
            case 0:
                VungleInterstitialAdapter vungleInterstitialAdapter = this.o0000OO;
                if (vungleInterstitialAdapter.mediationBannerListener != null) {
                    vungleInterstitialAdapter.mediationBannerListener.onAdLoaded(vungleInterstitialAdapter);
                    return;
                }
                return;
            default:
                VungleInterstitialAdapter vungleInterstitialAdapter2 = this.o0000OO;
                if (vungleInterstitialAdapter2.mediationInterstitialListener != null) {
                    vungleInterstitialAdapter2.mediationInterstitialListener.onAdLoaded(vungleInterstitialAdapter2);
                    return;
                }
                return;
        }
    }

    public final void onAdStart(BaseAd baseAd) {
        switch (this.o0000OO0) {
            case 0:
                return;
            default:
                VungleInterstitialAdapter vungleInterstitialAdapter = this.o0000OO;
                if (vungleInterstitialAdapter.mediationInterstitialListener != null) {
                    vungleInterstitialAdapter.mediationInterstitialListener.onAdOpened(vungleInterstitialAdapter);
                    return;
                }
                return;
        }
    }
}
