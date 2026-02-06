package oOOO0O0O.ooOOOOoO;

import android.content.Context;
import android.util.Log;
import com.google.ads.mediation.vungle.VungleInitializer;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.vungle.mediation.VungleInterstitialAdapter;
import oOOO0O0O.oO0OOOo0.C7820OooOOOo;
import oOOO0O0O.oO0OOOo0.eyd3OXAZgV;

/* renamed from: oOOO0O0O.ooOOOOoO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9948HISPj7KHQ7 implements VungleInitializer.VungleInitializationListener {
    public final /* synthetic */ VungleInterstitialAdapter BsUTWEAMAI;
    public final /* synthetic */ MediationInterstitialListener DxDJysLV5r;
    public final /* synthetic */ Context HISPj7KHQ7;
    public final /* synthetic */ String Wja3o2vx62;
    public final /* synthetic */ eyd3OXAZgV eyd3OXAZgV;

    public C9948HISPj7KHQ7(VungleInterstitialAdapter vungleInterstitialAdapter, Context context, String str, eyd3OXAZgV eyd3oxazgv, MediationInterstitialListener mediationInterstitialListener) {
        this.BsUTWEAMAI = vungleInterstitialAdapter;
        this.HISPj7KHQ7 = context;
        this.Wja3o2vx62 = str;
        this.eyd3OXAZgV = eyd3oxazgv;
        this.DxDJysLV5r = mediationInterstitialListener;
    }

    public final void onInitializeError(AdError adError) {
        this.DxDJysLV5r.onAdFailedToLoad((MediationInterstitialAdapter) this.BsUTWEAMAI, adError);
        Log.w(VungleMediationAdapter.TAG, adError.toString());
    }

    public final void onInitializeSuccess() {
        C7820OooOOOo oooOOOo = new C7820OooOOOo(this.HISPj7KHQ7, this.Wja3o2vx62, this.eyd3OXAZgV);
        VungleInterstitialAdapter vungleInterstitialAdapter = this.BsUTWEAMAI;
        vungleInterstitialAdapter.interstitialAd = oooOOOo;
        vungleInterstitialAdapter.interstitialAd.setAdListener(new C9950eyd3OXAZgV(vungleInterstitialAdapter, 1));
        vungleInterstitialAdapter.interstitialAd.load((String) null);
    }
}
