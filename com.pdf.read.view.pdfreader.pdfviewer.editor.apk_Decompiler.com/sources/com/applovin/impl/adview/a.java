package com.applovin.impl.adview;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.a2;
import com.applovin.impl.a7;
import com.applovin.impl.adview.k;
import com.applovin.impl.b8;
import com.applovin.impl.f2;
import com.applovin.impl.f6;
import com.applovin.impl.g;
import com.applovin.impl.h4;
import com.applovin.impl.i1;
import com.applovin.impl.l2;
import com.applovin.impl.l4;
import com.applovin.impl.n2;
import com.applovin.impl.n4;
import com.applovin.impl.r;
import com.applovin.impl.r5;
import com.applovin.impl.r7;
import com.applovin.impl.s3;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.i;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.u3;
import com.applovin.impl.w4;
import com.applovin.impl.x1;
import com.applovin.impl.y1;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.bolts.SJowARcXwM;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000OOoO.OooO0OO;
import oOOO0O0O.o000oOoO.C1662OooOO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00ooOO.C3375BsUTWEAMAI;
import oOOO0O0O.o00ooOO.C3380OooO0OO;
import oOOO0O0O.o00ooOO.C3406SJowARcXwM;
import oOOO0O0O.o00ooOOo.C3410HISPj7KHQ7;
import org.json.JSONObject;

public class a implements AppLovinCommunicatorSubscriber, AppLovinBroadcastManager.Receiver {
    private volatile AppLovinAdLoadListener A;
    private volatile AppLovinAdDisplayListener B;
    /* access modifiers changed from: private */
    public volatile AppLovinAdViewEventListener C;
    private volatile AppLovinAdClickListener D;
    /* access modifiers changed from: private */
    public Context a;

    /* renamed from: b  reason: collision with root package name */
    private ViewGroup f3264b;
    /* access modifiers changed from: private */
    public k c;
    private AppLovinAdServiceImpl d;
    /* access modifiers changed from: private */
    public o e;
    private AppLovinCommunicator f;
    private b g;
    /* access modifiers changed from: private */
    public final Map h = C0810OooO0o.OooOOO0();
    private AppLovinAdSize i;
    private String j;
    private C1662OooOO0o k;
    private c l;
    private e m;
    /* access modifiers changed from: private */
    public b n;
    private WebView o;
    /* access modifiers changed from: private */
    public k p;
    private Runnable q;
    private Runnable r;
    /* access modifiers changed from: private */
    public volatile com.applovin.impl.sdk.ad.b s = null;
    private volatile AppLovinAd t = null;
    private f u = null;
    private f v = null;
    private final AtomicReference w = new AtomicReference();
    private final AtomicBoolean x = new AtomicBoolean();
    private volatile boolean y = false;
    /* access modifiers changed from: private */
    public volatile boolean z = false;

    /* renamed from: com.applovin.impl.adview.a$a  reason: collision with other inner class name */
    public class C0004a extends h4 {
        public C0004a() {
        }

        public Map a() {
            return CollectionUtils.hashMap("name", "AdViewController:GAWebView");
        }
    }

    public interface b {
        void a(a aVar);
    }

    public class c implements Runnable {
        private c() {
        }

        public void run() {
            if (a.this.n != null) {
                a.this.n.setVisibility(8);
            }
        }

        public /* synthetic */ c(a aVar, C0004a aVar2) {
            this();
        }
    }

    public class d implements Runnable {

        /* renamed from: com.applovin.impl.adview.a$d$a  reason: collision with other inner class name */
        public class C0005a implements k.a {
            public C0005a() {
            }

            public void a() {
                a.this.n.addView(a.this.p, new ViewGroup.LayoutParams(-1, -1));
            }

            public void onFailure() {
                o unused = a.this.e;
                if (o.a()) {
                    a.this.e.b("AppLovinAdView", "Watermark failed to render.");
                }
            }
        }

        private d() {
        }

        public void run() {
            if (a.this.s == null) {
                return;
            }
            if (a.this.n != null) {
                a.this.v();
                o unused = a.this.e;
                if (o.a()) {
                    o h = a.this.e;
                    h.a("AppLovinAdView", "Rendering advertisement ad for #" + a.this.s.getAdIdNumber() + "...");
                }
                a.b(a.this.n, a.this.s.getSize(), a.this.s.D0());
                if (a.this.p != null) {
                    r7.c(a.this.p);
                    k unused2 = a.this.p = null;
                }
                x1 x1Var = new x1(a.this.h, a.this.c);
                if (x1Var.c()) {
                    k unused3 = a.this.p = new k(x1Var, a.this.a);
                    a.this.p.a(new C0005a());
                }
                a.this.n.setAdHtmlLoaded(false);
                a.this.n.a(a.this.s);
                if (a.this.s.getSize() != AppLovinAdSize.INTERSTITIAL && !a.this.z) {
                    a.this.s.setHasShown(true);
                    return;
                }
                return;
            }
            o.h("AppLovinAdView", "Unable to render advertisement for ad #" + a.this.s.getAdIdNumber() + ". Please make sure you are not calling AppLovinAdView.destroy() prematurely.");
            l2.a(a.this.C, (AppLovinAd) a.this.s, (AppLovinAdView) null, AppLovinAdViewDisplayErrorCode.WEBVIEW_NOT_FOUND);
            HashMap<String, String> hashMap = CollectionUtils.hashMap("source", "renderTask");
            CollectionUtils.putStringIfValid("error_message", "Ad view failed to render due to null adView", hashMap);
            a.this.c.g().a(y1.s, a.this.s, (Map) hashMap);
        }

        public /* synthetic */ d(a aVar, C0004a aVar2) {
            this();
        }
    }

    public static class e implements AppLovinAdLoadListener {
        private final a a;

        public e(a aVar, com.applovin.impl.sdk.k kVar) {
            if (aVar == null) {
                throw new IllegalArgumentException("No view specified");
            } else if (kVar != null) {
                this.a = aVar;
            } else {
                throw new IllegalArgumentException("No sdk specified");
            }
        }

        private a a() {
            return this.a;
        }

        public void adReceived(AppLovinAd appLovinAd) {
            a a2 = a();
            if (a2 != null) {
                a2.b(appLovinAd);
            } else {
                o.h("AppLovinAdView", "Ad view has been garbage collected by the time an ad was received");
            }
        }

        public void failedToReceiveAd(int i) {
            a a2 = a();
            if (a2 != null) {
                a2.b(i);
            }
        }
    }

    private void E() {
        if (this.e != null && o.a() && o.a()) {
            this.e.a("AppLovinAdView", "Destroying...");
        }
        b8.b(this.n);
        this.n = null;
        b8.b(this.o);
        this.o = null;
        this.k = null;
        this.A = null;
        this.B = null;
        this.D = null;
        this.C = null;
        AppLovinBroadcastManager.unregisterReceiver(this);
        this.z = true;
    }

    private void m() {
        if (o.a()) {
            this.e.a("AppLovinAdView", "handleApplicationPaused()");
        }
        b("javascript:al_onAppPaused();");
    }

    private void n() {
        if (o.a()) {
            this.e.a("AppLovinAdView", "handleApplicationResumed()");
        }
        b("javascript:al_onAppResumed();");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o() {
        this.n.loadDataWithBaseURL(RemoteSettings.FORWARD_SLASH_STRING, "<html></html>", "text/html", (String) null, "");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p() {
        b bVar;
        d();
        if (this.f3264b != null && (bVar = this.n) != null && bVar.getParent() == null) {
            this.f3264b.addView(this.n);
            b(this.n, this.s.getSize(), this.s.D0());
            if (this.s.isOpenMeasurementEnabled()) {
                this.s.getAdEventTracker().a((View) this.n);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q() {
        if (!(this.n == null || this.u == null)) {
            a();
        }
        E();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r() {
        if (this.u != null) {
            if (o.a()) {
                o oVar = this.e;
                oVar.a("AppLovinAdView", "Detaching expanded ad: " + this.u.b());
            }
            this.v = this.u;
            this.u = null;
            a(this.i);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s() {
        com.applovin.impl.sdk.ad.a aVar;
        f fVar = this.v;
        if (fVar != null || this.u != null) {
            if (fVar != null) {
                aVar = fVar.b();
                this.v.dismiss();
                this.v = null;
            } else {
                aVar = this.u.b();
                this.u.dismiss();
                this.u = null;
            }
            l2.a(this.C, (AppLovinAd) aVar, (AppLovinAdView) this.f3264b);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t() {
        f().loadUrl("chrome://crash");
    }

    /* access modifiers changed from: private */
    public void v() {
        com.applovin.impl.sdk.ad.b bVar = this.s;
        n2 n2Var = new n2();
        n2Var.a().a(bVar).a(i());
        if (!a7.a(bVar.getSize())) {
            n2Var.a().a("Fullscreen Ad Properties").b(bVar);
        }
        n2Var.a(this.c);
        n2Var.a();
        if (o.a()) {
            this.e.a("AppLovinAdView", n2Var.toString());
        }
    }

    private void x() {
        if (this.s.b1()) {
            int c2 = this.c.q().c();
            if (i.a(c2)) {
                this.n.a("javascript:al_muteSwitchOn();");
            } else if (c2 == 2) {
                this.n.a("javascript:al_muteSwitchOff();");
            }
        }
    }

    private void y() {
        if (a7.a(this.i)) {
            if (((Boolean) this.c.a(l4.C1)).booleanValue()) {
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
            }
            if (((Boolean) this.c.a(l4.D1)).booleanValue()) {
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_shown"));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_hidden"));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_failure"));
            }
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_intent_launch_success"));
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_intent_launch_failure"));
            if (((Boolean) this.c.a(l4.E1)).booleanValue()) {
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.external_redirect_success"));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.external_redirect_failure"));
            }
            if (((Boolean) this.c.a(l4.F1)).booleanValue()) {
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.preload_success"));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.preload_failure"));
            }
        }
    }

    public void A() {
        if (o.a()) {
            this.e.a("AppLovinAdView", "AdView fully watched...");
        }
        b bVar = this.g;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    public void B() {
        y();
        if (this.s != null && this.s.C0()) {
            g.a(this.n, this.c);
        }
        b("javascript:al_onAttachedToWindow();");
    }

    public void C() {
        if (this.y) {
            if (this.s == null || !this.s.i1()) {
                l2.b(this.B, (AppLovinAd) this.s);
            }
            if (this.s != null && this.s.isOpenMeasurementEnabled() && a7.a(this.s.getSize())) {
                this.s.getAdEventTracker().f();
            }
            if (this.n != null && this.u != null) {
                if (o.a()) {
                    this.e.a("AppLovinAdView", "onDetachedFromWindowCalled with expanded ad present");
                }
                c();
            } else if (o.a()) {
                this.e.a("AppLovinAdView", "onDetachedFromWindowCalled without an expanded ad present");
            }
            b("javascript:al_onDetachedFromWindow();");
        }
    }

    public void D() {
        if (this.y && !this.z) {
            this.z = true;
        }
    }

    public void F() {
        if (this.y) {
            AppLovinAd appLovinAd = (AppLovinAd) this.w.getAndSet((Object) null);
            if (appLovinAd != null) {
                c(appLovinAd);
            }
            this.z = false;
        }
    }

    public String getCommunicatorId() {
        return "a";
    }

    public AppLovinAdSize k() {
        return this.i;
    }

    public String l() {
        return this.j;
    }

    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("crash_applovin_ad_webview".equals(appLovinCommunicatorMessage.getTopic())) {
            a((Runnable) new C3410HISPj7KHQ7(this, 4));
        }
    }

    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (action != null) {
            char c2 = 65535;
            switch (action.hashCode()) {
                case -1770043299:
                    if (action.equals("com.applovin.custom_intent_launch_failure")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1638166742:
                    if (action.equals("com.applovin.external_redirect_success")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -859884819:
                    if (action.equals("com.applovin.custom_tabs_failure")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case -857571151:
                    if (action.equals("com.applovin.external_redirect_failure")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case -794532889:
                    if (action.equals("com.applovin.custom_tabs_hidden")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case -481430233:
                    if (action.equals(SessionTracker.ACTION_APPLICATION_PAUSED)) {
                        c2 = 5;
                        break;
                    }
                    break;
                case -292584652:
                    if (action.equals("com.applovin.custom_tabs_shown")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case -151691010:
                    if (action.equals(SessionTracker.ACTION_APPLICATION_RESUMED)) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 329711075:
                    if (action.equals("com.applovin.preload_success")) {
                        c2 = 8;
                        break;
                    }
                    break;
                case 1110306666:
                    if (action.equals("com.applovin.preload_failure")) {
                        c2 = 9;
                        break;
                    }
                    break;
                case 1744328406:
                    if (action.equals("com.applovin.custom_intent_launch_success")) {
                        c2 = 10;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                case 10:
                    a(action, map);
                    return;
                case 1:
                case 3:
                    c(action, map);
                    return;
                case 2:
                case 4:
                case 6:
                    b(action, map);
                    return;
                case 5:
                    m();
                    return;
                case 7:
                    n();
                    return;
                case 8:
                case 9:
                    d(action, map);
                    return;
                default:
                    return;
            }
        }
    }

    public void u() {
        if (this.c == null || this.m == null || this.a == null || !this.y) {
            o.i("AppLovinAdView", "Unable to load next ad: AppLovinAdView is not initialized.");
        } else {
            this.d.loadNextAd(this.j, this.i, this.m);
        }
    }

    public void w() {
        if ((this.a instanceof i1) && this.s != null && this.s.U() == b.C0017b.DISMISS) {
            ((i1) this.a).dismiss("postitial_click");
        }
    }

    public void z() {
        if (this.u == null && this.v == null) {
            if (o.a()) {
                o oVar = this.e;
                oVar.a("AppLovinAdView", "Ad: " + this.s + " closed.");
            }
            a(this.r);
            l2.b(this.B, (AppLovinAd) this.s);
            this.s = null;
            return;
        }
        a();
    }

    /* access modifiers changed from: private */
    public static void b(View view, AppLovinAdSize appLovinAdSize, boolean z2) {
        int i2;
        if (view != null) {
            DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
            String label = appLovinAdSize.getLabel();
            AppLovinAdSize appLovinAdSize2 = AppLovinAdSize.INTERSTITIAL;
            int i3 = -1;
            if (label.equals(appLovinAdSize2.getLabel()) || z2) {
                i2 = -1;
            } else {
                i2 = appLovinAdSize.getWidth() == -1 ? displayMetrics.widthPixels : (int) TypedValue.applyDimension(1, (float) appLovinAdSize.getWidth(), displayMetrics);
            }
            if (!appLovinAdSize.getLabel().equals(appLovinAdSize2.getLabel()) && !z2) {
                i3 = appLovinAdSize.getHeight() == -1 ? displayMetrics.heightPixels : (int) TypedValue.applyDimension(1, (float) appLovinAdSize.getHeight(), displayMetrics);
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            }
            layoutParams.width = i2;
            layoutParams.height = i3;
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) layoutParams).addRule(13);
            }
            view.setLayoutParams(layoutParams);
        }
    }

    private void c() {
        a((Runnable) new C3410HISPj7KHQ7(this, 2));
    }

    private void d() {
        a((Runnable) new C3410HISPj7KHQ7(this, 0));
    }

    public AppLovinAdViewEventListener e() {
        return this.C;
    }

    public b f() {
        return this.n;
    }

    public com.applovin.impl.sdk.ad.b g() {
        return this.s;
    }

    public C1662OooOO0o h() {
        return this.k;
    }

    public AppLovinAdView i() {
        return (AppLovinAdView) this.f3264b;
    }

    public com.applovin.impl.sdk.k j() {
        return this.c;
    }

    private void d(String str, Map map) {
        a(b8.d(str, map));
    }

    public void c(int i2) {
        String a2 = r7.a(i2);
        if (o.a()) {
            o oVar = this.e;
            oVar.a("AppLovinAdView", "onWindowVisibilityChanged( " + a2 + " )");
        }
        b(OooOOO0.OooO00o("javascript:al_onWindowVisibilityChanged( ", a2, " );"));
    }

    public void a(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.A = appLovinAdLoadListener;
    }

    public void a(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        this.B = appLovinAdDisplayListener;
    }

    public void a(AppLovinAdViewEventListener appLovinAdViewEventListener) {
        this.C = appLovinAdViewEventListener;
    }

    public void a(AppLovinAdClickListener appLovinAdClickListener) {
        this.D = appLovinAdClickListener;
    }

    private void a(AppLovinAdView appLovinAdView, com.applovin.impl.sdk.k kVar, AppLovinAdSize appLovinAdSize, String str, Context context) {
        if (appLovinAdView == null) {
            throw new IllegalArgumentException("No parent view specified");
        } else if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified");
        } else if (appLovinAdSize != null) {
            this.c = kVar;
            this.d = kVar.k();
            this.e = kVar.O();
            this.f = AppLovinCommunicator.getInstance(context);
            this.i = appLovinAdSize;
            this.j = str;
            if (!(context instanceof AppLovinFullscreenActivity)) {
                context = context.getApplicationContext();
            }
            this.a = context;
            this.f3264b = appLovinAdView;
            this.l = new c(this, kVar);
            this.r = new c(this, (C0004a) null);
            this.q = new d(this, (C0004a) null);
            this.m = new e(this, kVar);
            a(appLovinAdSize);
        } else {
            throw new IllegalArgumentException("No ad size specified");
        }
    }

    public void c(AppLovinAd appLovinAd) {
        a(appLovinAd, (String) null);
    }

    public void c(WebView webView) {
        a(webView, (String) null);
    }

    private void c(String str, Map map) {
        a(b8.c(str, map));
    }

    public void b() {
        a((Runnable) new C3410HISPj7KHQ7(this, 3));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(WebView webView) {
        this.s.getAdEventTracker().c(webView);
        k kVar = this.p;
        if (kVar == null || !kVar.a()) {
            this.s.getAdEventTracker().a((View) webView);
        } else {
            s3 adEventTracker = this.s.getAdEventTracker();
            k kVar2 = this.p;
            adEventTracker.b((View) webView, Collections.singletonList(new u3(kVar2, FriendlyObstructionPurpose.NOT_VISIBLE, kVar2.getIdentifier())));
        }
        this.s.getAdEventTracker().h();
        this.s.getAdEventTracker().g();
    }

    public void a(AppLovinAdSize appLovinAdSize) {
        try {
            b bVar = new b(this.l, this.c, this.a);
            this.n = bVar;
            bVar.setBackgroundColor(0);
            this.n.setWillNotCacheDrawing(false);
            this.f3264b.setBackgroundColor(0);
            this.f3264b.addView(this.n);
            a((View) this.n, appLovinAdSize);
            if (!this.y) {
                a(this.r);
            }
            a((Runnable) new C3410HISPj7KHQ7(this, 5));
            this.y = true;
        } catch (Throwable th) {
            o.c("AppLovinAdView", "Failed to initialize AdWebView", th);
            this.c.E().a("AppLovinAdView", "initAdWebView", th);
            this.x.set(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(MotionEvent motionEvent) {
        if (this.u == null && (this.s instanceof com.applovin.impl.sdk.ad.a) && this.n != null) {
            com.applovin.impl.sdk.ad.a aVar = (com.applovin.impl.sdk.ad.a) this.s;
            Context context = this.a;
            Activity b2 = context instanceof Activity ? (Activity) context : r7.b(this.n, this.c);
            if (b2 == null || b2.isFinishing()) {
                o.h("AppLovinAdView", "Unable to expand ad. No Activity found.");
                Uri m2 = aVar.m();
                if (m2 != null) {
                    this.d.trackAndLaunchClick(aVar, i(), this, m2, motionEvent, (Bundle) null);
                }
                this.n.a("javascript:al_onFailedExpand();");
                return;
            }
            ViewGroup viewGroup = this.f3264b;
            if (viewGroup != null) {
                viewGroup.removeView(this.n);
            }
            f fVar = new f(aVar, this.n, b2, this.c);
            this.u = fVar;
            fVar.setOnDismissListener(new C3380OooO0OO(this, 1));
            this.u.show();
            l2.c(this.C, (AppLovinAd) this.s, (AppLovinAdView) this.f3264b);
            if (this.s.isOpenMeasurementEnabled()) {
                this.s.getAdEventTracker().a((View) this.u.c());
            }
        }
    }

    private static void a(View view, AppLovinAdSize appLovinAdSize) {
        b(view, appLovinAdSize, false);
    }

    public void a(AppLovinAdView appLovinAdView, Context context, AppLovinAdSize appLovinAdSize, String str, AppLovinSdk appLovinSdk, AttributeSet attributeSet) {
        if (appLovinAdView == null) {
            throw new IllegalArgumentException("No parent view specified");
        } else if (context == null) {
            o.h("AppLovinAdView", "Unable to build AppLovinAdView: no context provided. Please use a different constructor for this view.");
        } else {
            if (appLovinAdSize == null && (appLovinAdSize = r.a(attributeSet)) == null) {
                appLovinAdSize = AppLovinAdSize.BANNER;
            }
            AppLovinAdSize appLovinAdSize2 = appLovinAdSize;
            if (appLovinSdk == null) {
                appLovinSdk = AppLovinSdk.getInstance(context);
            }
            if (appLovinSdk != null) {
                a(appLovinAdView, appLovinSdk.a(), appLovinAdSize2, str, context);
                if (r.b(attributeSet)) {
                    u();
                }
            }
        }
    }

    public void b(AppLovinAd appLovinAd) {
        if (appLovinAd != null) {
            if (!this.z) {
                c(appLovinAd);
            } else {
                this.w.set(appLovinAd);
                if (o.a()) {
                    this.e.a("AppLovinAdView", "Ad view has paused when an ad was received, ad saved for later");
                }
            }
            a((Runnable) new C3406SJowARcXwM(25, this, appLovinAd));
            return;
        }
        if (o.a()) {
            this.e.b("AppLovinAdView", "No provided when to the view controller");
        }
        b(-1);
    }

    public void a(String str, Object obj) {
        this.h.put(str, obj);
    }

    public void a(boolean z2) {
        if (o.a()) {
            o oVar = this.e;
            oVar.a("AppLovinAdView", "onWindowFocusChanged( " + z2 + " )");
        }
        b("javascript:al_onWindowFocusChanged( " + z2 + " );");
    }

    public void a(AppLovinAd appLovinAd, String str) {
        if (appLovinAd != null) {
            a7.b(appLovinAd, this.c);
            if (this.y) {
                if (appLovinAd.getSize() != AppLovinAdSize.INTERSTITIAL) {
                    Map a2 = a2.a((AppLovinAdImpl) appLovinAd);
                    CollectionUtils.putStringIfValid("source", "renderAd", a2);
                    this.c.g().d(y1.p, a2);
                }
                com.applovin.impl.sdk.ad.b bVar = (com.applovin.impl.sdk.ad.b) a7.a(appLovinAd, this.c);
                if (bVar == null) {
                    o.h("AppLovinAdView", "Unable to retrieve the loaded ad: " + appLovinAd);
                    l2.a(this.B, "Unable to retrieve the loaded ad");
                    Map a3 = a2.a((AppLovinAdImpl) appLovinAd);
                    CollectionUtils.putStringIfValid("source", "noAdToRender", a3);
                    CollectionUtils.putStringIfValid("error_message", "Unable to retrieve the loaded ad", a3);
                    this.c.g().d(y1.s, a3);
                } else if (bVar == this.s) {
                    o.h("AppLovinAdView", "Attempting to show ad again: " + bVar);
                    if (((Boolean) this.c.a(l4.G1)).booleanValue()) {
                        if (this.B instanceof f2) {
                            l2.a(this.B, "Attempting to show ad again");
                        } else if (!a7.c(this.c)) {
                            this.c.g().a(y1.w0, bVar, (Map) CollectionUtils.hashMap("source", "attemptingAdReRender"));
                        } else {
                            throw new IllegalStateException("Attempting to show ad again");
                        }
                    }
                    HashMap<String, String> hashMap = CollectionUtils.hashMap("source", "attemptingAdReRender");
                    CollectionUtils.putStringIfValid("error_message", "Attempting to show ad again", hashMap);
                    this.c.g().a(y1.s, bVar, (Map) hashMap);
                } else {
                    if (o.a()) {
                        o oVar = this.e;
                        oVar.a("AppLovinAdView", "Rendering ad #" + bVar.getAdIdNumber() + " (" + bVar.getSize() + ")");
                    }
                    l2.b(this.B, (AppLovinAd) this.s);
                    if (this.s != null && this.s.isOpenMeasurementEnabled()) {
                        this.s.getAdEventTracker().f();
                    }
                    this.w.set((Object) null);
                    this.t = null;
                    this.s = bVar;
                    if (this.s.I0()) {
                        this.k = this.c.A().a(this);
                        this.c.A().b(this.s.D(), this.k);
                    }
                    if (!this.z && a7.a(this.i)) {
                        this.c.k().trackImpression(bVar);
                    }
                    if (this.u != null) {
                        c();
                    }
                    a(this.q);
                }
            } else {
                o.i("AppLovinAdView", "Unable to render ad: AppLovinAdView is not initialized.");
            }
        } else {
            throw new IllegalArgumentException("No ad specified");
        }
    }

    /* access modifiers changed from: private */
    public void b(int i2) {
        if (!this.z) {
            a(this.r);
        }
        a((Runnable) new OooO0OO(this, i2, 3));
    }

    private void b(String str) {
        if (((Boolean) this.c.a(l4.C1)).booleanValue()) {
            a(str);
        }
    }

    private void b(String str, Map map) {
        a(b8.b(str, map));
    }

    public void b(Uri uri) {
        if (this.s != null && this.s.K0() && this.o == null) {
            String queryParameter = uri.getQueryParameter("tracking_id");
            if (TextUtils.isEmpty(queryParameter)) {
                this.c.O();
                if (o.a()) {
                    this.c.O().b("AppLovinAdView", "Invalid tracking id. Cannot initialize GA");
                    return;
                }
                return;
            }
            WebView webView = new WebView(this.a);
            this.o = webView;
            webView.setWebViewClient(new C0004a());
            this.o.getSettings().setJavaScriptEnabled(true);
            this.o.loadDataWithBaseURL((String) this.c.a(l4.F6), "<html><head><link rel=\"icon\" href=\"data:,\"><G-SCRIPT_TAG></head><body></body></html>".replace("<G-SCRIPT_TAG>", "<script src='https://www.googletagmanager.com/gtag/js?id=<G-TRACKING_ID>'></script><script>window.dataLayer = window.dataLayer || [];function gtag(){dataLayer.push(arguments);}gtag('js', new Date());gtag('config', '<G-TRACKING_ID>')</script>".replace("<G-TRACKING_ID>", queryParameter)), "text/html", C.UTF8_NAME, (String) null);
        }
    }

    public void a(WebView webView, String str) {
        if (this.s != null) {
            a((Runnable) new C3375BsUTWEAMAI(webView, 2));
            if (!((Boolean) this.c.a(l4.U5)).booleanValue() || (str != null && str.startsWith(this.s.k()))) {
                try {
                    if (this.s != this.t) {
                        this.t = this.s;
                        x();
                        this.n.setAdHtmlLoaded(true);
                        if (this.B != null) {
                            this.c.z().d(this.s);
                            if (this.s.E0()) {
                                this.c.g().a(y1.r, this.s, (Map) CollectionUtils.hashMap("details", a2.b(this.s)));
                            } else {
                                this.c.g().a(y1.q, this.s);
                                l2.a(this.B, (AppLovinAd) this.s);
                            }
                            if (this.s.c1()) {
                                JSONObject jSONObject = new JSONObject();
                                JsonUtils.putString(jSONObject, "template_browser_package_name", (String) this.c.p0().a(n4.N, ""));
                                b bVar = this.n;
                                bVar.a("javascript:al_onAdViewRendered(" + jSONObject + ");");
                            } else {
                                this.n.a("javascript:al_onAdViewRendered();");
                            }
                            if (this.s.E0()) {
                                b bVar2 = this.n;
                                bVar2.a("javascript:al_onAdRestored( '" + this.s.h0() + "' );");
                            }
                        }
                        if ((this.s instanceof com.applovin.impl.sdk.ad.a) && this.s.isOpenMeasurementEnabled()) {
                            this.c.q0().a((w4) new f6(this.c, "StartOMSDK", new C3406SJowARcXwM(24, this, webView)), r5.b.OTHER, 500);
                        }
                    }
                } catch (Throwable th) {
                    o.c("AppLovinAdView", "Exception while notifying ad display listener", th);
                    com.applovin.impl.sdk.k kVar = this.c;
                    if (kVar != null) {
                        kVar.E().a("AppLovinAdView", "onAdHtmlLoaded", th);
                    }
                }
            }
        }
    }

    public void a(MotionEvent motionEvent) {
        a((Runnable) new C3406SJowARcXwM(23, this, motionEvent));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        a();
    }

    public void a() {
        a((Runnable) new C3410HISPj7KHQ7(this, 1));
    }

    public void a(com.applovin.impl.sdk.ad.b bVar, AppLovinAdView appLovinAdView, Uri uri, MotionEvent motionEvent, Bundle bundle) {
        if (appLovinAdView != null) {
            this.d.trackAndLaunchClick(bVar, appLovinAdView, this, uri, motionEvent, bundle);
        } else if (o.a()) {
            this.e.b("AppLovinAdView", "Unable to process ad click - AppLovinAdView destroyed prematurely");
        }
        l2.a(this.D, (AppLovinAd) bVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(AppLovinAd appLovinAd) {
        if (this.x.compareAndSet(true, false)) {
            a(this.i);
        }
        try {
            if (this.A != null) {
                this.A.adReceived(appLovinAd);
            }
        } catch (Throwable th) {
            o.h("AppLovinAdView", "Exception while running ad load callback: " + th.getMessage());
            com.applovin.impl.sdk.k kVar = this.c;
            if (kVar != null) {
                kVar.E().a("AppLovinAdView", "notifyAdLoadedCallback", th);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(int i2) {
        try {
            if (this.A != null) {
                this.A.failedToReceiveAd(i2);
            }
        } catch (Throwable th) {
            o.c("AppLovinAdView", "Exception while running app load callback", th);
            com.applovin.impl.sdk.k kVar = this.c;
            if (kVar != null) {
                kVar.E().a("AppLovinAdView", "notifyAdLoadFailedCallback", th);
            }
        }
    }

    private void a(Runnable runnable) {
        AppLovinSdkUtils.runOnUiThread(runnable);
    }

    public void a(b bVar) {
        this.g = bVar;
    }

    private void a(String str, Map map) {
        a(b8.a(str, map));
    }

    private void a(String str) {
        if (this.s != null && this.n != null && a7.a(this.s.getSize()) && StringUtils.isValidString(str)) {
            this.n.a(str);
        }
    }

    public void a(Uri uri) {
        if (this.s != null && this.s.K0()) {
            if (this.o == null) {
                this.c.O();
                if (o.a()) {
                    this.c.O().a("AppLovinAdView", "GA is not initialized. Cannot fire GA event");
                    return;
                }
                return;
            }
            String queryParameter = uri.getQueryParameter("event_name");
            String queryParameter2 = uri.getQueryParameter("event_params_json");
            if (TextUtils.isEmpty(queryParameter)) {
                this.c.O();
                if (o.a()) {
                    this.c.O().a("AppLovinAdView", "Invalid GA event name. Cannot fire GA event");
                    return;
                }
                return;
            }
            a((Runnable) new SJowARcXwM(this, 25, queryParameter2, queryParameter));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(String str, String str2) {
        String str3;
        if (StringUtils.isValidString(str)) {
            str3 = C2371HISPj7KHQ7.OooO00o("gtag('event', '", str2, "', ", str, ");");
        } else {
            str3 = OooOOO0.OooO00o("gtag('event', '", str2, "')");
        }
        b8.a(this.o, str3);
    }
}
