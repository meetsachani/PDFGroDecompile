package com.applovin.impl.sdk;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import android.view.InputEvent;
import android.view.MotionEvent;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.a7;
import com.applovin.impl.e;
import com.applovin.impl.g2;
import com.applovin.impl.j;
import com.applovin.impl.l2;
import com.applovin.impl.l4;
import com.applovin.impl.m5;
import com.applovin.impl.n0;
import com.applovin.impl.n4;
import com.applovin.impl.o1;
import com.applovin.impl.o5;
import com.applovin.impl.r1;
import com.applovin.impl.r5;
import com.applovin.impl.r7;
import com.applovin.impl.s5;
import com.applovin.impl.sdk.a;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.t;
import com.applovin.impl.w4;
import com.applovin.impl.x6;
import com.applovin.impl.y1;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdService;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.login.cWbN6pumKk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000Oooo.C1573o0ooOoO;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONObject;

public class AppLovinAdServiceImpl implements AppLovinAdService, a.C0016a {
    /* access modifiers changed from: private */
    public final k a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final o f3472b;
    private final Map c;
    private final Object d = new Object();
    private final Map e = C0810OooO0o.OooOOO0();
    private final AtomicReference f = new AtomicReference();

    public class a implements ArrayService.DirectDownloadListener {
        final /* synthetic */ r1 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.applovin.impl.sdk.ad.b f3473b;
        final /* synthetic */ Uri c;
        final /* synthetic */ Context d;

        public a(r1 r1Var, com.applovin.impl.sdk.ad.b bVar, Uri uri, Context context) {
            this.a = r1Var;
            this.f3473b = bVar;
            this.c = uri;
            this.d = context;
        }

        public void onEvent(String str, Bundle bundle) {
            if (ArrayService.DIRECT_DOWNLOAD_EVENT_APP_DETAILS_SHOWN.equals(str)) {
                AppLovinAdServiceImpl.this.a.m0().pauseForClick();
            } else if (ArrayService.DIRECT_DOWNLOAD_EVENT_APP_DETAILS_DISMISSED.equals(str)) {
                AppLovinAdServiceImpl.this.a.m0().resumeForClick();
            }
            if (this.a != null) {
                this.a.e(AppLovinAdServiceImpl.this.a.p().getJavaScript(str, bundle));
            }
        }

        public void onFailure() {
            o unused = AppLovinAdServiceImpl.this.f3472b;
            if (o.a()) {
                AppLovinAdServiceImpl.this.f3472b.a("AppLovinAdService", "Could not execute Direct Install/Direct Download - falling back to normal click logic");
            }
            AppLovinAdServiceImpl.this.a(this.f3473b, this.c, this.d);
        }
    }

    public class b implements ArrayService.DirectDownloadListener {
        final /* synthetic */ com.applovin.impl.adview.a a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.applovin.impl.sdk.ad.b f3474b;
        final /* synthetic */ AppLovinAdView c;
        final /* synthetic */ Uri d;

        public b(com.applovin.impl.adview.a aVar, com.applovin.impl.sdk.ad.b bVar, AppLovinAdView appLovinAdView, Uri uri) {
            this.a = aVar;
            this.f3474b = bVar;
            this.c = appLovinAdView;
            this.d = uri;
        }

        public void onEvent(String str, Bundle bundle) {
            com.applovin.impl.adview.b f;
            if (ArrayService.DIRECT_DOWNLOAD_EVENT_APP_DETAILS_SHOWN.equals(str)) {
                AppLovinAdServiceImpl.this.a.m0().pauseForClick();
                com.applovin.impl.adview.a aVar = this.a;
                if (aVar != null) {
                    aVar.w();
                    l2.c(this.a.e(), (AppLovinAd) this.f3474b, this.c);
                }
            } else if (ArrayService.DIRECT_DOWNLOAD_EVENT_APP_DETAILS_DISMISSED.equals(str) && this.a != null) {
                AppLovinAdServiceImpl.this.a.m0().resumeForClick();
                l2.a(this.a.e(), (AppLovinAd) this.f3474b, this.c);
            }
            com.applovin.impl.adview.a aVar2 = this.a;
            if (aVar2 != null && (f = aVar2.f()) != null) {
                f.a(AppLovinAdServiceImpl.this.a.p().getJavaScript(str, bundle));
            }
        }

        public void onFailure() {
            o unused = AppLovinAdServiceImpl.this.f3472b;
            if (o.a()) {
                AppLovinAdServiceImpl.this.f3472b.a("AppLovinAdService", "Could not execute Direct Install/Direct Download - falling back to normal click logic");
            }
            AppLovinAdServiceImpl.this.a(this.f3474b, this.c, this.a, this.d);
        }
    }

    public class c implements g2 {
        private final d a;

        public /* synthetic */ c(AppLovinAdServiceImpl appLovinAdServiceImpl, d dVar, a aVar) {
            this(dVar);
        }

        public void adReceived(AppLovinAd appLovinAd) {
            if (!(appLovinAd instanceof com.applovin.impl.sdk.ad.c)) {
                AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) appLovinAd;
                AppLovinAdServiceImpl.this.a.i().a(appLovinAdImpl);
                if (appLovinAdImpl.canExpire()) {
                    AppLovinAdServiceImpl.this.a.f().a(appLovinAdImpl, AppLovinAdServiceImpl.this);
                }
                appLovinAd = new com.applovin.impl.sdk.ad.c(appLovinAdImpl.getAdZone(), AppLovinAdServiceImpl.this.a);
            }
            Collection<AppLovinAdLoadListener> emptySet = Collections.emptySet();
            synchronized (this.a.a) {
                try {
                    if (!this.a.c) {
                        emptySet = new HashSet<>(this.a.d);
                        this.a.d.clear();
                    }
                    d dVar = this.a;
                    dVar.f3476b = false;
                    dVar.c = false;
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            for (AppLovinAdLoadListener a2 : emptySet) {
                AppLovinAdServiceImpl.this.a(appLovinAd, a2);
            }
        }

        public void failedToReceiveAd(int i) {
            failedToReceiveAdV2(new AppLovinError(i, ""));
        }

        public void failedToReceiveAdV2(AppLovinError appLovinError) {
            Collection<AppLovinAdLoadListener> emptySet = Collections.emptySet();
            synchronized (this.a.a) {
                try {
                    if (!this.a.c) {
                        emptySet = new HashSet<>(this.a.d);
                        this.a.d.clear();
                    }
                    d dVar = this.a;
                    dVar.f3476b = false;
                    dVar.c = false;
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            for (AppLovinAdLoadListener a2 : emptySet) {
                AppLovinAdServiceImpl.this.b(appLovinError, a2);
            }
        }

        private c(d dVar) {
            this.a = dVar;
        }
    }

    public AppLovinAdServiceImpl(k kVar) {
        this.a = kVar;
        this.f3472b = kVar.O();
        HashMap hashMap = new HashMap(6);
        this.c = hashMap;
        hashMap.put(t.c(), new d((a) null));
        hashMap.put(t.k(), new d((a) null));
        hashMap.put(t.j(), new d((a) null));
        hashMap.put(t.m(), new d((a) null));
        hashMap.put(t.b(), new d((a) null));
        hashMap.put(t.h(), new d((a) null));
    }

    private void c(AppLovinError appLovinError, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (appLovinAdLoadListener instanceof g2) {
            ((g2) appLovinAdLoadListener).failedToReceiveAdV2(appLovinError);
        } else {
            appLovinAdLoadListener.failedToReceiveAd(appLovinError.getCode());
        }
    }

    public void addCustomQueryParams(Map<String, String> map) {
        this.e.putAll(map);
    }

    public void collectBidToken(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener) {
        if (o.a()) {
            o oVar = this.f3472b;
            oVar.a("AppLovinAdService", "collectBidToken(listener=" + appLovinBidTokenCollectionListener + ")");
        }
        this.a.B().a(appLovinBidTokenCollectionListener);
    }

    public AppLovinAd dequeueAd(t tVar) {
        AppLovinAdImpl a2 = this.a.i().a(tVar);
        if (o.a()) {
            o oVar = this.f3472b;
            oVar.a("AppLovinAdService", "Dequeued ad: " + a2 + " for zone: " + tVar + "...");
        }
        return a2;
    }

    public JSONObject getAndResetCustomPostBody() {
        return (JSONObject) this.f.getAndSet((Object) null);
    }

    public Map<String, String> getAndResetCustomQueryParams() {
        Map<String, String> map;
        synchronized (this.e) {
            map = CollectionUtils.map(this.e);
            this.e.clear();
        }
        return map;
    }

    public String getBidToken() {
        if (o.a()) {
            this.f3472b.a("AppLovinAdService", "getBidToken()");
        }
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        String F = this.a.B().F();
        StrictMode.setThreadPolicy(allowThreadDiskReads);
        if (StringUtils.isValidString(F) && o.a()) {
            this.f3472b.a("AppLovinAdService", "Successfully retrieved bid token");
        }
        return F;
    }

    public void loadNextAd(AppLovinAdSize appLovinAdSize, AppLovinAdLoadListener appLovinAdLoadListener) {
        a(t.a(appLovinAdSize, AppLovinAdType.REGULAR), appLovinAdLoadListener);
    }

    public void loadNextAdForAdToken(String str, AppLovinAdLoadListener appLovinAdLoadListener) {
        String trim = str != null ? str.trim() : null;
        if (TextUtils.isEmpty(trim)) {
            o.h("AppLovinAdService", "Empty ad token");
            c(new AppLovinError(-8, "Empty ad token"), appLovinAdLoadListener);
            return;
        }
        j jVar = new j(trim, this.a);
        if (jVar.c() == j.a.REGULAR) {
            if (o.a()) {
                this.f3472b.a("AppLovinAdService", "Loading next ad for token: " + jVar);
            }
            a((w4) new o5(jVar, appLovinAdLoadListener, this.a));
        } else if (jVar.c() == j.a.AD_RESPONSE_JSON) {
            JSONObject a2 = jVar.a();
            if (a2 != null) {
                n0.c(a2, this.a);
                n0.b(a2, this.a);
                n0.a(a2, this.a);
                this.a.m().a();
                if (JsonUtils.getJSONArray(a2, com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS, new JSONArray()).length() > 0) {
                    if (o.a()) {
                        this.f3472b.a("AppLovinAdService", "Rendering ad for token: " + jVar);
                    }
                    t a3 = a7.a(a2, this.a);
                    MaxAdFormat d2 = a3.d();
                    if (!((Boolean) this.a.a(l4.T0)).booleanValue() || d2 == null || !d2.isFullscreenAd()) {
                        a((w4) new s5(a2, a3, appLovinAdLoadListener, this.a));
                    } else {
                        this.a.h().a(a3, new cWbN6pumKk((Object) this, (Object) appLovinAdLoadListener, (Object) a2, (Object) a3));
                    }
                } else {
                    if (o.a()) {
                        this.f3472b.b("AppLovinAdService", "No ad returned from the server for token: " + jVar);
                    }
                    c(AppLovinError.NO_FILL, appLovinAdLoadListener);
                }
            } else {
                String str2 = "Unable to retrieve ad response JSON from token: " + jVar.b();
                AppLovinError appLovinError = new AppLovinError(-8, str2);
                o.h("AppLovinAdService", str2);
                c(appLovinError, appLovinAdLoadListener);
            }
        } else {
            AppLovinError appLovinError2 = new AppLovinError(-8, "Invalid token type");
            o.h("AppLovinAdService", "Invalid token type");
            c(appLovinError2, appLovinAdLoadListener);
        }
    }

    public void loadNextAdForZoneId(String str, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (!TextUtils.isEmpty(str)) {
            if (o.a()) {
                o oVar = this.f3472b;
                oVar.a("AppLovinAdService", "Loading next ad of zone {" + str + "}");
            }
            a(t.a(str), appLovinAdLoadListener);
            return;
        }
        throw new IllegalArgumentException("No zone id specified");
    }

    public void loadNextIncentivizedAd(String str, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (o.a()) {
            o oVar = this.f3472b;
            oVar.a("AppLovinAdService", "Loading next incentivized ad of zone {" + str + "}");
        }
        a(t.b(str), appLovinAdLoadListener);
    }

    public void maybeFireAppKilledWhilePlayingAdPostback() {
        Long l;
        if (!((Boolean) this.a.a(l4.X1)).booleanValue() || (l = (Long) this.a.b(n4.J)) == null || System.currentTimeMillis() - l.longValue() > ((Long) this.a.a(l4.b2)).longValue()) {
            return;
        }
        if (((Boolean) this.a.a(l4.a2)).booleanValue() || b()) {
            a();
        }
    }

    public void maybeSubmitPersistentPostbacks(List<e> list) {
        if (list != null && !list.isEmpty()) {
            for (e a2 : list) {
                a(a2);
            }
        }
    }

    public void onAdExpired(o1 o1Var) {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) o1Var;
        t adZone = appLovinAdImpl.getAdZone();
        if (o.a()) {
            o oVar = this.f3472b;
            oVar.k("AppLovinAdService", "Ad expired for zone: " + adZone);
        }
        this.a.i().b(appLovinAdImpl);
        if (!this.a.G0() && ((Boolean) this.a.a(l4.Z0)).booleanValue()) {
            d a2 = a(adZone);
            synchronized (a2.a) {
                try {
                    if (!a2.f3476b) {
                        this.a.O();
                        if (o.a()) {
                            o O = this.a.O();
                            O.a("AppLovinAdService", "Reloading ad after expiration for zone {" + adZone + "}...");
                        }
                        a2.f3476b = true;
                        a2.c = true;
                        a(adZone, new c(this, a2, (a) null));
                    } else if (o.a()) {
                        this.f3472b.a("AppLovinAdService", "Cancelled expired ad reload. Already waiting on an ad load...");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void setCustomPostBody(JSONObject jSONObject) {
        this.f.set(jSONObject);
    }

    public String toString() {
        return C3038OoooO.OooO0oO(new StringBuilder("AppLovinAdService{adLoadStates="), this.c, '}');
    }

    public void trackAndLaunchClick(com.applovin.impl.sdk.ad.b bVar, AppLovinAdView appLovinAdView, com.applovin.impl.adview.a aVar, Uri uri, MotionEvent motionEvent, Bundle bundle) {
        if (bVar != null) {
            if (bundle == null || !Boolean.parseBoolean(bundle.getString("skip_click_tracking"))) {
                if (o.a()) {
                    this.f3472b.a("AppLovinAdService", "Tracking click on an ad...");
                }
                boolean z = bundle != null && Boolean.parseBoolean(bundle.getString("install_click"));
                maybeSubmitPersistentPostbacks(bVar.a(motionEvent, z));
                if (this.a.g0() != null) {
                    this.a.g0().b(bVar.d(motionEvent, false, z), (InputEvent) motionEvent);
                }
            } else if (o.a()) {
                this.f3472b.a("AppLovinAdService", "Skipping tracking for click on an ad...");
            }
            if (appLovinAdView == null || uri == null) {
                if (o.a()) {
                    this.f3472b.b("AppLovinAdService", "Unable to launch click - adView has been prematurely destroyed");
                }
            } else if (bVar.isDirectDownloadEnabled()) {
                this.a.p().startDirectInstallOrDownloadProcess(bVar, bundle, new b(aVar, bVar, appLovinAdView, uri));
            } else {
                a(bVar, appLovinAdView, aVar, uri);
            }
        } else if (o.a()) {
            this.f3472b.b("AppLovinAdService", "Unable to track ad view click. No ad specified");
        }
    }

    public void trackAndLaunchVideoClick(com.applovin.impl.sdk.ad.b bVar, Uri uri, MotionEvent motionEvent, Bundle bundle, r1 r1Var, Context context) {
        if (bVar != null) {
            if (bundle == null || !Boolean.parseBoolean(bundle.getString("skip_click_tracking"))) {
                if (o.a()) {
                    this.f3472b.a("AppLovinAdService", "Tracking VIDEO click on an ad...");
                }
                boolean z = bundle != null && Boolean.parseBoolean(bundle.getString("install_click"));
                maybeSubmitPersistentPostbacks(bVar.b(motionEvent, z));
                if (this.a.g0() != null) {
                    this.a.g0().b(bVar.d(motionEvent, true, z), (InputEvent) motionEvent);
                }
            } else if (o.a()) {
                this.f3472b.a("AppLovinAdService", "Skipping tracking for VIDEO click on an ad...");
            }
            if (bVar.isDirectDownloadEnabled()) {
                this.a.p().startDirectInstallOrDownloadProcess(bVar, bundle, new a(r1Var, bVar, uri, context));
            } else {
                a(bVar, uri, context);
            }
        } else if (o.a()) {
            this.f3472b.b("AppLovinAdService", "Unable to track video click. No ad specified");
        }
    }

    public void trackCustomTabsNavigationAborted(com.applovin.impl.sdk.ad.b bVar) {
        if (o.a()) {
            this.f3472b.a("AppLovinAdService", "Tracking Custom Tabs navigation aborted on ad...");
        }
        maybeSubmitPersistentPostbacks(bVar.w());
    }

    public void trackCustomTabsNavigationFailed(com.applovin.impl.sdk.ad.b bVar) {
        if (o.a()) {
            this.f3472b.a("AppLovinAdService", "Tracking Custom Tabs navigation failed on ad...");
        }
        maybeSubmitPersistentPostbacks(bVar.x());
    }

    public void trackCustomTabsNavigationFinished(com.applovin.impl.sdk.ad.b bVar) {
        if (o.a()) {
            this.f3472b.a("AppLovinAdService", "Tracking Custom Tabs navigation finished on ad...");
        }
        maybeSubmitPersistentPostbacks(bVar.y());
    }

    public void trackCustomTabsNavigationStarted(com.applovin.impl.sdk.ad.b bVar) {
        if (o.a()) {
            this.f3472b.a("AppLovinAdService", "Tracking Custom Tabs navigation started on ad...");
        }
        maybeSubmitPersistentPostbacks(bVar.z());
    }

    public void trackCustomTabsTabHidden(com.applovin.impl.sdk.ad.b bVar) {
        if (o.a()) {
            this.f3472b.a("AppLovinAdService", "Tracking Custom Tabs tab hidden on ad...");
        }
        maybeSubmitPersistentPostbacks(bVar.B());
    }

    public void trackCustomTabsTabShown(com.applovin.impl.sdk.ad.b bVar) {
        if (o.a()) {
            this.f3472b.a("AppLovinAdService", "Tracking Custom Tabs tab shown on ad...");
        }
        maybeSubmitPersistentPostbacks(bVar.C());
    }

    public void trackFullScreenAdClosed(com.applovin.impl.sdk.ad.b bVar, long j, List<Long> list, long j2, boolean z, int i) {
        if (bVar != null) {
            if (o.a()) {
                this.f3472b.a("AppLovinAdService", "Tracking ad closed...");
            }
            List<e> e2 = bVar.e();
            if (e2 != null && !e2.isEmpty()) {
                for (e eVar : e2) {
                    long j3 = j;
                    long j4 = j2;
                    List<Long> list2 = list;
                    boolean z2 = z;
                    int i2 = i;
                    String a2 = a(eVar.c(), j3, j4, list2, bVar.F(), z2, i2);
                    String a3 = a(eVar.a(), j3, j4, list2, bVar.F(), z2, i2);
                    if (StringUtils.isValidString(a2)) {
                        a(new e(a2, a3));
                    } else if (o.a()) {
                        o oVar = this.f3472b;
                        oVar.b("AppLovinAdService", "Failed to parse url: " + eVar.c());
                    }
                }
            } else if (o.a()) {
                o oVar2 = this.f3472b;
                oVar2.k("AppLovinAdService", "Unable to track ad closed for AD #" + bVar.getAdIdNumber() + ". Missing ad close tracking URL." + bVar.getAdIdNumber());
            }
        } else if (o.a()) {
            this.f3472b.b("AppLovinAdService", "Unable to track ad closed. No ad specified.");
        }
    }

    public void trackImpression(com.applovin.impl.sdk.ad.b bVar) {
        if (bVar != null) {
            if (o.a()) {
                this.f3472b.a("AppLovinAdService", "Tracking impression on ad...");
            }
            maybeSubmitPersistentPostbacks(bVar.J());
            if (this.a.g0() != null) {
                this.a.g0().b(bVar.getPrivacySandboxImpressionAttributionUrls());
            }
        } else if (o.a()) {
            this.f3472b.b("AppLovinAdService", "Unable to track impression click. No ad specified");
        }
    }

    public void trackVideoEnd(com.applovin.impl.sdk.ad.b bVar, long j, int i, boolean z) {
        if (bVar != null) {
            if (o.a()) {
                this.f3472b.a("AppLovinAdService", "Tracking video end on ad...");
            }
            List<e> r0 = bVar.r0();
            if (r0 != null && !r0.isEmpty()) {
                String l = Long.toString(System.currentTimeMillis());
                for (e eVar : r0) {
                    if (StringUtils.isValidString(eVar.c())) {
                        long j2 = j;
                        int i2 = i;
                        String str = l;
                        boolean z2 = z;
                        String a2 = a(eVar.c(), j2, i2, str, z2);
                        String a3 = a(eVar.a(), j2, i2, str, z2);
                        if (a2 != null) {
                            a(new e(a2, a3));
                        } else if (o.a()) {
                            o oVar = this.f3472b;
                            oVar.b("AppLovinAdService", "Failed to parse url: " + eVar.c());
                        }
                    } else if (o.a()) {
                        this.f3472b.k("AppLovinAdService", "Requested a postback dispatch for an empty video end URL; nothing to do...");
                    }
                }
            } else if (o.a()) {
                o oVar2 = this.f3472b;
                oVar2.k("AppLovinAdService", "Unable to submit persistent postback for AD #" + bVar.getAdIdNumber() + ". Missing video end tracking URL.");
            }
        } else if (o.a()) {
            this.f3472b.b("AppLovinAdService", "Unable to track video end. No ad specified");
        }
    }

    /* access modifiers changed from: private */
    public void b(AppLovinError appLovinError, AppLovinAdLoadListener appLovinAdLoadListener) {
        AppLovinSdkUtils.runOnUiThread(true, new C3429HISPj7KHQ7(this, appLovinError, appLovinAdLoadListener));
    }

    public void loadNextAd(String str, AppLovinAdSize appLovinAdSize, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (o.a()) {
            o oVar = this.f3472b;
            oVar.a("AppLovinAdService", "Loading next ad of zone {" + str + "} with size " + appLovinAdSize);
        }
        a(t.a(appLovinAdSize, AppLovinAdType.REGULAR, str), appLovinAdLoadListener);
    }

    public static class d {
        final Object a;

        /* renamed from: b  reason: collision with root package name */
        boolean f3476b;
        boolean c;
        final Collection d;

        private d() {
            this.a = new Object();
            this.d = new HashSet();
        }

        public String toString() {
            return "AdLoadState{, isWaitingForAd=" + this.f3476b + ", isReloadingExpiredAd=" + this.c + ", pendingAdListeners=" + this.d + '}';
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    private Uri b(Uri uri, String str) {
        try {
            return Uri.parse(uri.getQueryParameter(str));
        } catch (Throwable th) {
            this.a.O();
            if (o.a()) {
                o O = this.a.O();
                O.k("AppLovinAdService", "Unable to parse query parameter into Uri: " + str);
            }
            this.a.E().a("AppLovinAdService", "buildDeepLinkPlusUrl", th);
            return null;
        }
    }

    private boolean b() {
        if (Build.VERSION.SDK_INT < 30) {
            return true;
        }
        Context o = k.o();
        ApplicationExitInfo BsUTWEAMAI = C1573o0ooOoO.BsUTWEAMAI(((ActivityManager) o.getSystemService("activity")).getHistoricalProcessExitReasons(o.getPackageName(), 0, 1).get(0));
        if (BsUTWEAMAI.getReason() == 10 || BsUTWEAMAI.getReason() == 11) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(AppLovinAdLoadListener appLovinAdLoadListener, JSONObject jSONObject, t tVar, com.applovin.impl.sdk.ad.b bVar) {
        if (bVar != null) {
            AppLovinSdkUtils.runOnUiThread(new C3419BsUTWEAMAI(1, appLovinAdLoadListener, bVar));
        } else {
            a((w4) new s5(jSONObject, tVar, appLovinAdLoadListener, this.a));
        }
    }

    private void a(t tVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (tVar == null) {
            throw new IllegalArgumentException("No zone specified");
        } else if (appLovinAdLoadListener != null) {
            this.a.O();
            if (o.a()) {
                o O = this.a.O();
                O.a("AppLovinAdService", "Loading next ad of zone {" + tVar + "}...");
            }
            d a2 = a(tVar);
            synchronized (a2.a) {
                try {
                    a2.d.add(appLovinAdLoadListener);
                    if (!a2.f3476b) {
                        a2.f3476b = true;
                        a(tVar, new c(this, a2, (a) null));
                    } else if (o.a()) {
                        this.f3472b.a("AppLovinAdService", "Already waiting on an ad load...");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            throw new IllegalArgumentException("No callback specified");
        }
    }

    private void a(w4 w4Var) {
        if (!this.a.B0()) {
            o.j("AppLovinSdk", "Attempted to load ad before SDK initialization. Please wait until after the SDK has initialized, e.g. AppLovinSdk.initializeSdk(Context, SdkInitializationListener).");
        }
        this.a.c();
        this.a.q0().a(w4Var, r5.b.CORE);
    }

    /* access modifiers changed from: private */
    public void a(AppLovinAd appLovinAd, AppLovinAdLoadListener appLovinAdLoadListener) {
        AppLovinSdkUtils.runOnUiThread(true, new C3429HISPj7KHQ7(this, 0, appLovinAdLoadListener, appLovinAd));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(AppLovinAdLoadListener appLovinAdLoadListener, AppLovinAd appLovinAd) {
        try {
            appLovinAdLoadListener.adReceived(appLovinAd);
        } catch (Throwable th) {
            o.c("AppLovinAdService", "Unable to notify listener about a newly loaded ad", th);
            this.a.E().a("AppLovinAdService", "notifyAdLoadedCallback", th);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(AppLovinError appLovinError, AppLovinAdLoadListener appLovinAdLoadListener) {
        try {
            c(appLovinError, appLovinAdLoadListener);
        } catch (Throwable th) {
            o.c("AppLovinAdService", "Unable to notify listener about ad load failure", th);
            this.a.E().a("AppLovinAdService", "notifyAdLoadFailedCallback".concat(appLovinAdLoadListener instanceof g2 ? "V2" : ""), th);
        }
    }

    /* access modifiers changed from: private */
    public void a(com.applovin.impl.sdk.ad.b bVar, Uri uri, Context context) {
        if (x6.b(uri)) {
            a(uri, bVar, (AppLovinAdView) null, (com.applovin.impl.adview.a) null, context, this.a);
            return;
        }
        x6.b(uri, bVar, context, this.a);
    }

    /* access modifiers changed from: private */
    public void a(com.applovin.impl.sdk.ad.b bVar, AppLovinAdView appLovinAdView, com.applovin.impl.adview.a aVar, Uri uri) {
        Context context;
        if (((Boolean) this.a.a(l4.x)).booleanValue()) {
            context = r7.b(appLovinAdView, this.a);
            if (context == null) {
                context = appLovinAdView.getContext();
            }
        } else {
            context = appLovinAdView.getContext();
        }
        Context context2 = context;
        if (x6.b(uri)) {
            a(uri, bVar, appLovinAdView, aVar, context2, this.a);
            return;
        }
        a(uri, bVar, appLovinAdView, aVar, context2);
    }

    private String a(String str, long j, int i, String str2, boolean z) {
        try {
            if (!StringUtils.isValidString(str)) {
                return null;
            }
            if (i < 0 || i > 100) {
                i = 0;
            }
            return Uri.parse(str).buildUpon().appendQueryParameter("et_s", Long.toString(j)).appendQueryParameter("pv", Integer.toString(i)).appendQueryParameter("vid_ts", str2).appendQueryParameter("uvs", Boolean.toString(z)).build().toString();
        } catch (Throwable th) {
            if (o.a()) {
                o oVar = this.f3472b;
                oVar.a("AppLovinAdService", "Unknown error parsing the video end url: " + str, th);
            }
            this.a.E().a("AppLovinAdService", "buildVideoEndUrl", th);
            return null;
        }
    }

    private void a(Uri uri, com.applovin.impl.sdk.ad.b bVar, AppLovinAdView appLovinAdView, com.applovin.impl.adview.a aVar, Context context) {
        if (x6.b(uri, bVar, context, this.a)) {
            l2.b(aVar.e(), (AppLovinAd) bVar, appLovinAdView);
        }
        aVar.w();
    }

    private void a(Uri uri, com.applovin.impl.sdk.ad.b bVar, AppLovinAdView appLovinAdView, com.applovin.impl.adview.a aVar, Context context, k kVar) {
        if (uri == null || !StringUtils.isValidString(uri.getQuery())) {
            kVar.O();
            if (o.a()) {
                kVar.O().b("AppLovinAdService", "Failed to execute Deep Link+ command - no query parameters found");
                return;
            }
            return;
        }
        Uri b2 = b(uri, "primaryUrl");
        List a2 = a(uri, "primaryTrackingUrl");
        Uri b3 = b(uri, "fallbackUrl");
        List a3 = a(uri, "fallbackTrackingUrl");
        if (b2 == null && b3 == null) {
            kVar.O();
            if (o.a()) {
                kVar.O().b("AppLovinAdService", "Failed to parse both primary and backup URLs for Deep Link+ command");
                return;
            }
            return;
        }
        if (!a(b2, "primary", a2, bVar, appLovinAdView, aVar, context, kVar)) {
            a(b3, "backup", a3, bVar, appLovinAdView, aVar, context, kVar);
        }
        if (aVar != null) {
            aVar.w();
        }
    }

    private boolean a(Uri uri, String str, List list, com.applovin.impl.sdk.ad.b bVar, AppLovinAdView appLovinAdView, com.applovin.impl.adview.a aVar, Context context, k kVar) {
        kVar.O();
        if (o.a()) {
            o O = kVar.O();
            O.a("AppLovinAdService", "Opening " + str + " URL: " + uri);
        }
        boolean b2 = x6.b(uri, bVar, context, kVar);
        if (b2) {
            kVar.O();
            if (o.a()) {
                o O2 = kVar.O();
                O2.a("AppLovinAdService", "URL opened successfully, dispatching tracking URLs: " + list);
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                kVar.f0().dispatchPostbackAsync(((Uri) it2.next()).toString(), (AppLovinPostbackListener) null);
            }
            if (aVar != null) {
                l2.b(aVar.e(), (AppLovinAd) bVar, appLovinAdView);
            }
        } else {
            kVar.O();
            if (o.a()) {
                kVar.O().b("AppLovinAdService", "URL failed to open");
            }
        }
        return b2;
    }

    private List a(Uri uri, String str) {
        List<String> queryParameters = uri.getQueryParameters(str);
        ArrayList arrayList = new ArrayList(queryParameters.size());
        for (String parse : queryParameters) {
            try {
                arrayList.add(Uri.parse(parse));
            } catch (Throwable th) {
                this.a.O();
                if (o.a()) {
                    o O = this.a.O();
                    O.k("AppLovinAdService", "Unable to parse query parameter into Uri: " + str);
                }
                this.a.E().a("AppLovinAdService", "buildDeepLinkPlusUrlList", th);
            }
        }
        return arrayList;
    }

    private String a(String str, long j, long j2, List list, String str2, boolean z, int i) {
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        Uri.Builder appendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("et_ms", Long.toString(j)).appendQueryParameter("vs_ms", Long.toString(j2));
        if (list != null && list.size() > 0) {
            appendQueryParameter.appendQueryParameter("ec_ms", list.toString());
        }
        if (StringUtils.isValidString(str2)) {
            appendQueryParameter.appendQueryParameter("ds", str2);
        }
        if (i != i.h) {
            appendQueryParameter.appendQueryParameter("musw_ch", Boolean.toString(z));
            appendQueryParameter.appendQueryParameter("musw_st", Boolean.toString(i.a(i)));
        }
        return appendQueryParameter.build().toString();
    }

    private void a() {
        Map<String, String> map;
        if (o.a()) {
            this.f3472b.a("AppLovinAdService", "Tracking app killed during ad from previous run.");
        }
        String str = (String) this.a.b(n4.M);
        if (TextUtils.isEmpty(str)) {
            if (o.a()) {
                this.f3472b.a("AppLovinAdService", "Couldn't get last ad data. Tracking event with empty data.");
            }
            map = null;
        } else {
            map = JsonUtils.tryToStringMap(JsonUtils.jsonObjectFromJsonString(str, new JSONObject()));
        }
        this.a.E().d(y1.o0, (Map) map);
        String str2 = (String) this.a.b(n4.L);
        if (str2 != null) {
            JSONObject jsonObjectFromJsonString = JsonUtils.jsonObjectFromJsonString(str2, (JSONObject) null);
            String string = JsonUtils.getString(jsonObjectFromJsonString, "app_killed_postback_url", (String) null);
            String string2 = JsonUtils.getString(jsonObjectFromJsonString, "app_killed_postback_backup_url", (String) null);
            Long l = (Long) this.a.b(n4.K);
            if (l != null) {
                string = StringUtils.appendQueryParameter(string, "imp_duration_ms", String.valueOf(l));
                string2 = StringUtils.appendQueryParameter(string2, "imp_duration_ms", String.valueOf(l));
            }
            a(new e(string, string2));
        } else if (o.a()) {
            this.f3472b.k("AppLovinAdService", "Unable to track app killed during ad from previous run. Missing app killed tracking URLs.");
        }
    }

    private void a(e eVar) {
        if (StringUtils.isValidString(eVar.c())) {
            this.a.e0().e(com.applovin.impl.sdk.network.d.b().d(eVar.c()).a(StringUtils.isValidString(eVar.a()) ? eVar.a() : null).a(eVar.b()).a(false).b(eVar.d()).a());
        } else if (o.a()) {
            this.f3472b.k("AppLovinAdService", "Requested a postback dispatch for a null URL; nothing to do...");
        }
    }

    private void a(t tVar, c cVar) {
        AppLovinAdImpl e2 = this.a.i().e(tVar);
        if (e2 == null || e2.isExpired()) {
            MaxAdFormat d2 = tVar.d();
            if (!((Boolean) this.a.a(l4.T0)).booleanValue() || d2 == null || !d2.isFullscreenAd()) {
                a((w4) new m5(tVar, cVar, this.a));
            } else {
                this.a.h().a(tVar, new HISPj7KHQ7(this, cVar, tVar));
            }
        } else {
            if (o.a()) {
                o oVar = this.f3472b;
                oVar.a("AppLovinAdService", "Using pre-loaded ad: " + e2 + " for " + tVar);
            }
            cVar.adReceived(e2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(c cVar, t tVar, com.applovin.impl.sdk.ad.b bVar) {
        if (bVar != null) {
            AppLovinSdkUtils.runOnUiThread(new Wja3o2vx62(cVar, bVar));
        } else {
            a((w4) new m5(tVar, cVar, this.a));
        }
    }

    private d a(t tVar) {
        d dVar;
        synchronized (this.d) {
            try {
                dVar = (d) this.c.get(tVar);
                if (dVar == null) {
                    dVar = new d((a) null);
                    this.c.put(tVar, dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }
}
