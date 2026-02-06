package oOOO0O0O.o00ooOO;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.a3;
import com.applovin.impl.adview.a;
import com.applovin.impl.c3;
import com.applovin.impl.d0;
import com.applovin.impl.f2;
import com.applovin.impl.g4;
import com.applovin.impl.h2;
import com.applovin.impl.l2;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.c;
import com.applovin.impl.mediation.h;
import com.applovin.impl.p0;
import com.applovin.impl.s3;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAd;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.t2;
import com.applovin.impl.t5;
import com.applovin.impl.t7;
import com.applovin.impl.v1;
import com.applovin.impl.y4;
import com.applovin.impl.y7;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinPostbackListener;
import java.lang.ref.WeakReference;

/* renamed from: oOOO0O0O.o00ooOO.SJowARcXwM  reason: case insensitive filesystem */
public final /* synthetic */ class C3406SJowARcXwM implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ C3406SJowARcXwM(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ((c3) this.o0000OO).a((Context) this.o0000OOO);
                return;
            case 1:
                ((d0) this.o0000OO).a((View) this.o0000OOO);
                return;
            case 2:
                ((g4) this.o0000OO).a((g4.b) this.o0000OOO);
                return;
            case 3:
                ((h2) this.o0000OO).a((AppLovinAd) this.o0000OOO);
                return;
            case 4:
                ((h2) this.o0000OO).a((b) this.o0000OOO);
                return;
            case 5:
                ((h2) this.o0000OO).a((Context) this.o0000OOO);
                return;
            case 6:
                l2.b((AppLovinPostbackListener) this.o0000OO, (String) this.o0000OOO);
                return;
            case 7:
                l2.a((AppLovinNativeAdLoadListener) this.o0000OO, (AppLovinError) this.o0000OOO);
                return;
            case 8:
                l2.b((AppLovinAdClickListener) this.o0000OO, (AppLovinAd) this.o0000OOO);
                return;
            case 9:
                l2.b((AppLovinAdVideoPlaybackListener) this.o0000OO, (AppLovinAd) this.o0000OOO);
                return;
            case 10:
                ((f2) ((AppLovinAdDisplayListener) this.o0000OO)).onAdDisplayFailed((String) this.o0000OOO);
                return;
            case 11:
                l2.a((AppLovinNativeAdEventListener) this.o0000OO, (AppLovinNativeAd) this.o0000OOO);
                return;
            case 12:
                ((p0) this.o0000OO).a((Activity) this.o0000OOO);
                return;
            case 13:
                ((s3) this.o0000OO).a((String) this.o0000OOO);
                return;
            case 14:
                ((s3) this.o0000OO).b((WebView) this.o0000OOO);
                return;
            case 15:
                ((t5) this.o0000OO).b((MaxError) (MaxErrorImpl) ((MaxError) this.o0000OOO));
                return;
            case 16:
                ((t7) this.o0000OO).a((WeakReference) this.o0000OOO);
                return;
            case 17:
                ((v1) this.o0000OO).h((String) this.o0000OOO);
                return;
            case 18:
                ((y4) this.o0000OO).a((a3) this.o0000OOO);
                return;
            case 19:
                ((y7) this.o0000OO).c((String) this.o0000OOO);
                return;
            case 20:
                ((y7) this.o0000OO).b((WebView) this.o0000OOO);
                return;
            case 21:
                ((AppLovinFullscreenActivity) this.o0000OO).a((Long) this.o0000OOO);
                return;
            case 22:
                ((AppLovinFullscreenActivity) this.o0000OO).a((h2) this.o0000OOO);
                return;
            case 23:
                ((a) this.o0000OO).b((MotionEvent) this.o0000OOO);
                return;
            case 24:
                ((a) this.o0000OO).b((WebView) this.o0000OOO);
                return;
            case 25:
                ((a) this.o0000OO).a((AppLovinAd) this.o0000OOO);
                return;
            case 26:
                ((MediationServiceImpl.b) this.o0000OO).a((MaxAd) this.o0000OOO);
                return;
            case 27:
                ((com.applovin.impl.mediation.b) this.o0000OO).c((t2) this.o0000OOO);
                return;
            case 28:
                ((c) this.o0000OO).a((t2) this.o0000OOO);
                return;
            default:
                ((h) this.o0000OO).a((Runnable) this.o0000OOO);
                return;
        }
    }
}
