package com.applovin.mediation.nativeAds.adPlacer;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.o2;
import com.applovin.impl.p2;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.u2;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.artifex.sonui.editor.R;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import oOOO0O0O.Oooo000.C0588OooO0o0;
import oOOO0O0O.o000OOoO.OooO0OO;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;

public class MaxAdPlacer implements p2.a {
    private AppLovinSdkUtils.Size a;

    /* renamed from: b  reason: collision with root package name */
    private MaxNativeAdViewBinder f3606b;
    private final o2 c;
    private final p2 d;
    private Listener e;
    protected final o logger;
    protected final k sdk;

    public interface Listener {
        void onAdClicked(MaxAd maxAd);

        void onAdLoaded(int i);

        void onAdRemoved(int i);

        void onAdRevenuePaid(MaxAd maxAd);
    }

    public MaxAdPlacer(MaxAdPlacerSettings maxAdPlacerSettings) {
        this(maxAdPlacerSettings, k.o());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(int i, Collection collection) {
        if (o.a()) {
            o oVar = this.logger;
            oVar.a("MaxAdPlacer", "Clearing trailing ads after position " + i);
        }
        this.c.a(collection);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b() {
        if (o.a()) {
            this.logger.a("MaxAdPlacer", "Clearing all cached ads");
        }
        this.c.a();
        this.d.a();
    }

    public void clearAds() {
        a(this.c.b(), (Runnable) new C3381OooO0Oo(this, 19));
    }

    public Collection<Integer> clearTrailingAds(int i) {
        Collection<Integer> e2 = this.c.e(i);
        if (!e2.isEmpty()) {
            a((Collection) e2, (Runnable) new C0588OooO0o0((Object) this, i, (Object) e2, 8));
        }
        return e2;
    }

    public void destroy() {
        if (o.a()) {
            this.logger.a("MaxAdPlacer", "Destroying ad placer");
        }
        clearAds();
        this.d.c();
    }

    public long getAdItemId(int i) {
        if (isFilledPosition(i)) {
            return (long) (-System.identityHashCode(this.c.a(i)));
        }
        return 0;
    }

    public AppLovinSdkUtils.Size getAdSize(int i, int i2) {
        if (isFilledPosition(i)) {
            AppLovinSdkUtils.Size size = this.a;
            boolean z = size != AppLovinSdkUtils.Size.ZERO;
            int min = Math.min(z ? size.getWidth() : 360, i2);
            u2 u2Var = (u2) this.c.a(i);
            if ("small_template_1".equalsIgnoreCase(u2Var.o0())) {
                return new AppLovinSdkUtils.Size(min, z ? this.a.getHeight() : R.styleable.AppCompatTheme_windowNoTitle);
            } else if (MaxNativeAdView.MEDIUM_TEMPLATE_1.equalsIgnoreCase(u2Var.o0())) {
                return new AppLovinSdkUtils.Size(min, (int) (((double) min) / (z ? ((double) this.a.getWidth()) / ((double) this.a.getHeight()) : 1.2d)));
            } else if (z) {
                return this.a;
            } else {
                if (u2Var.l0() != null) {
                    View mainView = u2Var.l0().getMainView();
                    return new AppLovinSdkUtils.Size(mainView.getMeasuredWidth(), mainView.getMeasuredHeight());
                }
            }
        }
        return AppLovinSdkUtils.Size.ZERO;
    }

    public int getAdjustedCount(int i) {
        return this.c.b(i);
    }

    public int getAdjustedPosition(int i) {
        return this.c.c(i);
    }

    public int getOriginalPosition(int i) {
        return this.c.d(i);
    }

    public void insertItem(int i) {
        if (o.a()) {
            o oVar = this.logger;
            oVar.a("MaxAdPlacer", "Inserting item at position: " + i);
        }
        this.c.f(i);
    }

    public boolean isAdPosition(int i) {
        return this.c.g(i);
    }

    public boolean isFilledPosition(int i) {
        return this.c.h(i);
    }

    public void loadAds() {
        if (o.a()) {
            this.logger.a("MaxAdPlacer", "Loading ads");
        }
        this.d.e();
    }

    public void moveItem(int i, int i2) {
        this.c.b(i, i2);
    }

    public void onAdRevenuePaid(MaxAd maxAd) {
        Listener listener = this.e;
        if (listener != null) {
            listener.onAdRevenuePaid(maxAd);
        }
    }

    public void onNativeAdClicked(MaxAd maxAd) {
        Listener listener = this.e;
        if (listener != null) {
            listener.onAdClicked(maxAd);
        }
    }

    public void onNativeAdLoadFailed(String str, MaxError maxError) {
        if (o.a()) {
            o oVar = this.logger;
            oVar.b("MaxAdPlacer", "Native ad failed to load: " + maxError);
        }
    }

    public void onNativeAdLoaded() {
        if (o.a()) {
            this.logger.a("MaxAdPlacer", "Native ad enqueued");
        }
        a();
    }

    public void removeItem(int i) {
        a((Collection) isFilledPosition(i) ? Collections.singletonList(Integer.valueOf(i)) : Collections.emptyList(), (Runnable) new OooO0OO(this, i, 5));
    }

    public void renderAd(int i, ViewGroup viewGroup) {
        MaxAd a2 = this.c.a(i);
        if (a2 != null) {
            MaxNativeAdView l0 = ((u2) a2).l0();
            if (l0 != null) {
                if (o.a()) {
                    this.logger.a("MaxAdPlacer", "Using pre-rendered ad at position: " + i);
                }
            } else if (this.f3606b != null) {
                l0 = new MaxNativeAdView(this.f3606b, viewGroup.getContext());
                if (this.d.a(l0, a2)) {
                    if (o.a()) {
                        this.logger.a("MaxAdPlacer", "Rendered ad at position: " + i);
                    }
                } else if (o.a()) {
                    this.logger.b("MaxAdPlacer", "Unable to render ad at position: " + i);
                }
            } else if (o.a()) {
                this.logger.b("MaxAdPlacer", "Unable to render ad at position: " + i + ". If you're using a custom ad template, check that nativeAdViewBinder is set.");
                return;
            } else {
                return;
            }
            for (int childCount = viewGroup.getChildCount(); childCount >= 0; childCount--) {
                if (viewGroup.getChildAt(childCount) instanceof MaxNativeAdView) {
                    viewGroup.removeViewAt(childCount);
                }
            }
            if (l0.getParent() != null) {
                ((ViewGroup) l0.getParent()).removeView(l0);
            }
            viewGroup.addView(l0, -1, -1);
        } else if (o.a()) {
            this.logger.a("MaxAdPlacer", "An ad is not available for position: " + i);
        }
    }

    public void setAdSize(int i, int i2) {
        this.a = new AppLovinSdkUtils.Size(i, i2);
    }

    public void setListener(Listener listener) {
        this.e = listener;
    }

    public void setNativeAdViewBinder(MaxNativeAdViewBinder maxNativeAdViewBinder) {
        this.f3606b = maxNativeAdViewBinder;
    }

    public void updateFillablePositions(int i, int i2) {
        this.c.c(i, i2);
        if (i != -1 && i2 != -1) {
            a();
        }
    }

    @Deprecated
    public MaxAdPlacer(MaxAdPlacerSettings maxAdPlacerSettings, Context context) {
        this(maxAdPlacerSettings, AppLovinSdk.getInstance(context), context);
    }

    @Deprecated
    public MaxAdPlacer(MaxAdPlacerSettings maxAdPlacerSettings, AppLovinSdk appLovinSdk, Context context) {
        this.a = AppLovinSdkUtils.Size.ZERO;
        k a2 = appLovinSdk.a();
        this.sdk = a2;
        o O = a2.O();
        this.logger = O;
        this.c = new o2(maxAdPlacerSettings);
        this.d = new p2(maxAdPlacerSettings, context, this);
        if (o.a()) {
            O.a("MaxAdPlacer", "Initializing ad placer with settings: " + maxAdPlacerSettings);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(int i) {
        if (o.a()) {
            o oVar = this.logger;
            oVar.a("MaxAdPlacer", "Removing item at position: " + i);
        }
        this.c.i(i);
    }

    private void a() {
        int c2;
        while (this.d.d() && (c2 = this.c.c()) != -1) {
            if (o.a()) {
                o oVar = this.logger;
                oVar.a("MaxAdPlacer", "Placing ad at position: " + c2);
            }
            this.c.a(this.d.b(), c2);
            Listener listener = this.e;
            if (listener != null) {
                listener.onAdLoaded(c2);
            }
        }
    }

    private void a(Collection collection, Runnable runnable) {
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            this.d.a(this.c.a(((Integer) it2.next()).intValue()));
        }
        runnable.run();
        if (!collection.isEmpty()) {
            if (o.a()) {
                o oVar = this.logger;
                oVar.a("MaxAdPlacer", "Removed " + collection.size() + " ads from stream: " + collection);
            }
            if (this.e != null) {
                Iterator it3 = collection.iterator();
                while (it3.hasNext()) {
                    this.e.onAdRemoved(((Integer) it3.next()).intValue());
                }
            }
        }
    }
}
