package com.applovin.impl;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.network.d;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.facebook.bolts.SJowARcXwM;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.google.ads.mediation.applovin.AppLovinMediationAdapter;
import com.ironsource.a4;
import com.ironsource.dc;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;

public abstract class x6 {

    public class a extends b {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.applovin.impl.adview.a f3578b;
        final /* synthetic */ k c;

        public a(String str, com.applovin.impl.adview.a aVar, k kVar) {
            this.a = str;
            this.f3578b = aVar;
            this.c = kVar;
        }

        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (activity instanceof AppLovinWebViewActivity) {
                ((AppLovinWebViewActivity) activity).loadUrl(this.a, (AppLovinWebViewActivity.EventListener) null);
                l2.c(this.f3578b.e(), (AppLovinAd) this.f3578b.g(), this.f3578b.i());
            }
        }

        public void onActivityDestroyed(Activity activity) {
            if (activity instanceof AppLovinWebViewActivity) {
                l2.a(this.f3578b.e(), (AppLovinAd) this.f3578b.g(), this.f3578b.i());
                this.c.e().b(this);
            }
        }
    }

    public static boolean a(Uri uri, Context context, k kVar) {
        return b(uri, (b) null, context, kVar);
    }

    public static boolean b(Uri uri, b bVar, Context context, k kVar) {
        return a(uri, (String) null, bVar, context, kVar);
    }

    public static void c(Uri uri, b bVar, k kVar) {
        String emptyIfNull = StringUtils.emptyIfNull(uri.getQueryParameter("error"));
        String emptyIfNull2 = StringUtils.emptyIfNull(uri.getQueryParameter("exception"));
        String emptyIfNull3 = StringUtils.emptyIfNull(uri.getQueryParameter("details"));
        HashMap<String, String> hashMap = CollectionUtils.hashMap("source", emptyIfNull);
        CollectionUtils.putStringIfValid("top_main_method", emptyIfNull2, hashMap);
        CollectionUtils.putStringIfValid("details", emptyIfNull3, hashMap);
        if (bVar != null) {
            hashMap.putAll(a2.a((AppLovinAdImpl) bVar));
            hashMap.putAll(a2.a(bVar));
        }
        kVar.E().d(y1.D0, (Map) hashMap);
    }

    public static boolean a(Uri uri, String str, b bVar, Context context, k kVar) {
        boolean z = false;
        String str2 = "com.applovin.external_redirect_failure";
        if (uri == null) {
            AppLovinBroadcastManager.sendBroadcast(new Intent(str2), (Map<String, Object>) null);
            return false;
        }
        try {
            kVar.O();
            if (o.a()) {
                o O = kVar.O();
                O.d("UriUtils", "Opening URI: " + uri);
            }
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            if (!(context instanceof Activity)) {
                intent.setFlags(268435456);
            }
            intent.setPackage(StringUtils.defaultIfEmpty(str, a(intent, uri, bVar, context)));
            kVar.m0().pauseForClick();
            context.startActivity(intent);
            z = true;
        } catch (Throwable th) {
            kVar.O();
            if (o.a()) {
                o O2 = kVar.O();
                O2.a("UriUtils", "Unable to open \"" + uri + "\".", th);
            }
            HashMap<String, String> hashMap = CollectionUtils.hashMap("url", uri.toString());
            hashMap.put("name", (Object) null);
            if (bVar != null) {
                hashMap.putAll(a2.a((AppLovinAdImpl) bVar));
                hashMap.putAll(a2.a(bVar));
            }
            if ("play.google.com".equals(uri.getHost())) {
                CollectionUtils.putStringIfValid("details", (String) kVar.B().L().get("ps_version"), hashMap);
            }
            kVar.E().a("UriUtils", "openUri", th, (Map) hashMap);
        }
        if (!z) {
            kVar.m0().resumeForClick();
        }
        if (z) {
            str2 = "com.applovin.external_redirect_success";
        }
        AppLovinBroadcastManager.sendBroadcast(new Intent(str2), CollectionUtils.map("url", uri));
        return z;
    }

    public static boolean b(Uri uri) {
        return uri != null && "applovin".equalsIgnoreCase(uri.getScheme()) && AppLovinMediationAdapter.APPLOVIN_SDK_ERROR_DOMAIN.equalsIgnoreCase(uri.getHost()) && "/adservice/deeplink".equals(uri.getPath());
    }

    public static void b(Uri uri, b bVar, k kVar) {
        String queryParameter = uri.getQueryParameter("url");
        if (!StringUtils.isValidString(queryParameter)) {
            kVar.O();
            if (o.a()) {
                kVar.O().b("UriUtils", "Could not find resource URL to preload from query parameters");
            }
            AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.preload_failure"), CollectionUtils.map("error", "Invalid URL"));
        } else if (bVar == null) {
            kVar.O();
            if (o.a()) {
                kVar.O().b("UriUtils", "Cannot preload resource: ad is null");
            }
            Map map = CollectionUtils.map("error", "Invalid ad reference");
            map.put(DownloadModel.RESOURCE_URL, queryParameter);
            AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.preload_failure"), map);
        } else {
            kVar.O();
            if (o.a()) {
                C3038OoooO.OooOOO0("Attempting to preload resource: ", queryParameter, kVar.O(), "UriUtils");
            }
            kVar.q0().a((w4) new f6(kVar, false, "preloadResource", new SJowARcXwM(kVar, 22, queryParameter, bVar)), r5.b.CACHING);
        }
    }

    private static String a(Intent intent, Uri uri, b bVar, Context context) {
        if ("market".equals(intent.getScheme()) || "play.google.com".equals(uri.getHost())) {
            if (Boolean.FALSE.equals(a(context))) {
                return "com.android.vending";
            }
            return null;
        }
        if (TournamentShareDialogURIBuilder.scheme.equals(intent.getScheme()) && bVar != null) {
            if (bVar.l1()) {
                String G = l.G();
                if (a(G, context)) {
                    return G;
                }
            }
            for (String str : bVar.X()) {
                if (a(str, context)) {
                    return str;
                }
            }
        }
        return null;
    }

    private static boolean a(String str, Context context) {
        if (!TextUtils.isEmpty(str) && context.getPackageManager().getLaunchIntentForPackage(str) != null) {
            return true;
        }
        return false;
    }

    public static void a(Uri uri, com.applovin.impl.adview.a aVar, k kVar) {
        com.applovin.impl.adview.b f = aVar.f();
        String queryParameter = uri.getQueryParameter(dc.q);
        String str = null;
        if (TextUtils.isEmpty(queryParameter)) {
            kVar.O();
            if (o.a()) {
                kVar.O().b("UriUtils", "Could not find url to load from query in original uri");
            }
            AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.external_redirect_failure"), (Map<String, Object>) null);
            return;
        }
        o4 p0 = kVar.p0();
        n4 n4Var = n4.N;
        String str2 = (String) p0.a(n4Var, (Object) null);
        if (uri.getQueryParameterNames().contains("browser")) {
            String queryParameter2 = uri.getQueryParameter("browser");
            if (!TextUtils.isEmpty(queryParameter2)) {
                str = queryParameter2;
            }
            if (Boolean.parseBoolean(uri.getQueryParameter("retain_browser"))) {
                kVar.p0().b(n4Var, str);
            }
            str2 = str;
        }
        String queryParameter3 = uri.getQueryParameter("load_type");
        if (a4.e.equalsIgnoreCase(queryParameter3)) {
            kVar.O();
            if (o.a()) {
                C3038OoooO.OooOOO0("Loading new page externally: ", queryParameter, kVar.O(), "UriUtils");
            }
            a(queryParameter, str2, aVar, kVar);
        } else if ("internal".equalsIgnoreCase(queryParameter3)) {
            kVar.O();
            if (o.a()) {
                C3038OoooO.OooOOO0("Loading new page in WebView: ", queryParameter, kVar.O(), "UriUtils");
            }
            f.loadUrl(queryParameter);
            String queryParameter4 = uri.getQueryParameter("bg_color");
            if (StringUtils.isValidString(queryParameter4)) {
                f.setBackgroundColor(Color.parseColor(queryParameter4));
            }
        } else if ("in_app".equalsIgnoreCase(queryParameter3)) {
            kVar.O();
            if (o.a()) {
                C3038OoooO.OooOOO0("Loading new page in slide-up webview: ", queryParameter, kVar.O(), "UriUtils");
            }
            kVar.e().a(new a(queryParameter, aVar, kVar));
            Intent intent = new Intent(k.o(), AppLovinWebViewActivity.class);
            intent.putExtra(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, kVar.i0());
            intent.setFlags(268435456);
            k.o().startActivity(intent);
        } else if ("in_app_v2".equalsIgnoreCase(queryParameter3)) {
            aVar.a(aVar.g(), aVar.i(), (Uri) null, f.getAndClearLastClickEvent(), (Bundle) null);
            if (aVar.h() != null) {
                kVar.O();
                if (o.a()) {
                    C3038OoooO.OooOOO0("Loading new page in Custom Tabs: ", queryParameter, kVar.O(), "UriUtils");
                }
                kVar.A().a(queryParameter, aVar, kVar.u0());
                return;
            }
            kVar.O();
            if (o.a()) {
                C3038OoooO.OooOOO0("Custom Tabs not supported, loading new page externally: ", queryParameter, kVar.O(), "UriUtils");
            }
            a(queryParameter, str2, aVar, kVar);
        } else {
            kVar.O();
            if (o.a()) {
                kVar.O().b("UriUtils", "Could not find load type in original uri");
            }
        }
    }

    public static void a(Uri uri, b bVar, k kVar) {
        String queryParameter = uri.getQueryParameter(dc.q);
        if (URLUtil.isValidUrl(queryParameter)) {
            String appendQueryParameter = StringUtils.appendQueryParameter(queryParameter, "clcode", bVar.getClCode());
            kVar.e0().e(d.b().d(appendQueryParameter).a(false).b(Boolean.parseBoolean(uri.getQueryParameter("fire_from_webview"))).a());
            return;
        }
        kVar.O();
        if (o.a()) {
            o O = kVar.O();
            O.b("UriUtils", "Could not find postback url to fire from query in original uri: " + uri);
        }
    }

    public static Bundle a(Uri uri) {
        Bundle bundle = new Bundle();
        for (String next : uri.getQueryParameterNames()) {
            bundle.putString(next, uri.getQueryParameter(next));
        }
        return bundle;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00c6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ void a(com.applovin.impl.sdk.k r20, java.lang.String r21, com.applovin.impl.sdk.ad.b r22) {
        /*
            r10 = r21
            java.lang.String r11 = "com.applovin.preload_failure"
            java.lang.String r12 = "error"
            java.lang.String r13 = "resource_url"
            java.lang.String r14 = "UriUtils"
            java.lang.String r0 = "Failed to cache resource: "
            java.lang.String r15 = "Successfully cached resource at: "
            com.applovin.impl.sdk.m r9 = r20.H()     // Catch:{ all -> 0x00bb }
            android.content.Context r8 = com.applovin.impl.sdk.k.o()     // Catch:{ all -> 0x00bb }
            android.content.Context r2 = com.applovin.impl.sdk.k.o()     // Catch:{ all -> 0x00bb }
            java.lang.String r4 = r22.getCachePrefix()     // Catch:{ all -> 0x00bb }
            java.util.List r5 = r22.c0()     // Catch:{ all -> 0x00bb }
            r7 = r22
            int r16 = r9.a((java.lang.String) r10, (com.applovin.impl.sdk.ad.b) r7)     // Catch:{ all -> 0x00bb }
            java.lang.String r17 = r22.i0()     // Catch:{ all -> 0x00bb }
            java.util.Map r18 = com.applovin.impl.a2.a((com.applovin.impl.sdk.ad.AppLovinAdImpl) r22)     // Catch:{ all -> 0x00bb }
            r6 = 1
            r1 = r9
            r3 = r21
            r7 = r16
            r19 = r8
            r8 = r17
            r16 = r11
            r11 = r9
            r9 = r18
            java.lang.String r1 = r1.a(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0070 }
            if (r1 == 0) goto L_0x0089
            r2 = r19
            java.io.File r0 = r11.a((java.lang.String) r1, (android.content.Context) r2)     // Catch:{ all -> 0x0070 }
            android.net.Uri r0 = android.net.Uri.fromFile(r0)     // Catch:{ all -> 0x0070 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0070 }
            r20.O()     // Catch:{ all -> 0x0070 }
            boolean r1 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0070 }
            if (r1 == 0) goto L_0x0074
            com.applovin.impl.sdk.o r1 = r20.O()     // Catch:{ all -> 0x0070 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0070 }
            r2.<init>(r15)     // Catch:{ all -> 0x0070 }
            r2.append(r0)     // Catch:{ all -> 0x0070 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0070 }
            r1.a((java.lang.String) r14, (java.lang.String) r2)     // Catch:{ all -> 0x0070 }
            goto L_0x0074
        L_0x0070:
            r0 = move-exception
            r2 = r16
            goto L_0x00bd
        L_0x0074:
            java.util.Map r1 = com.applovin.impl.sdk.utils.CollectionUtils.map(r13, r10)     // Catch:{ all -> 0x0070 }
            java.lang.String r2 = "cached_url"
            r1.put(r2, r0)     // Catch:{ all -> 0x0070 }
            android.content.Intent r0 = new android.content.Intent     // Catch:{ all -> 0x0070 }
            java.lang.String r2 = "com.applovin.preload_success"
            r0.<init>(r2)     // Catch:{ all -> 0x0070 }
            com.applovin.impl.sdk.AppLovinBroadcastManager.sendBroadcast(r0, r1)     // Catch:{ all -> 0x0070 }
            goto L_0x00fd
        L_0x0089:
            r20.O()     // Catch:{ all -> 0x0070 }
            boolean r1 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0070 }
            if (r1 == 0) goto L_0x00a5
            com.applovin.impl.sdk.o r1 = r20.O()     // Catch:{ all -> 0x0070 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0070 }
            r2.<init>(r0)     // Catch:{ all -> 0x0070 }
            r2.append(r10)     // Catch:{ all -> 0x0070 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x0070 }
            r1.k(r14, r0)     // Catch:{ all -> 0x0070 }
        L_0x00a5:
            java.lang.String r0 = "Failed to cache resource"
            java.util.Map r0 = com.applovin.impl.sdk.utils.CollectionUtils.map(r12, r0)     // Catch:{ all -> 0x0070 }
            r0.put(r13, r10)     // Catch:{ all -> 0x0070 }
            android.content.Intent r1 = new android.content.Intent     // Catch:{ all -> 0x0070 }
            r2 = r16
            r1.<init>(r2)     // Catch:{ all -> 0x00b9 }
            com.applovin.impl.sdk.AppLovinBroadcastManager.sendBroadcast(r1, r0)     // Catch:{ all -> 0x00b9 }
            goto L_0x00fd
        L_0x00b9:
            r0 = move-exception
            goto L_0x00bd
        L_0x00bb:
            r0 = move-exception
            r2 = r11
        L_0x00bd:
            r20.O()
            boolean r1 = com.applovin.impl.sdk.o.a()
            if (r1 == 0) goto L_0x00cf
            com.applovin.impl.sdk.o r1 = r20.O()
            java.lang.String r3 = "Exception while caching resource"
            r1.a(r14, r3, r0)
        L_0x00cf:
            java.lang.String r1 = "url"
            java.util.Map r1 = com.applovin.impl.sdk.utils.CollectionUtils.map(r1, r10)
            java.util.Map r3 = com.applovin.impl.a2.a((com.applovin.impl.sdk.ad.AppLovinAdImpl) r22)
            r1.putAll(r3)
            java.util.Map r3 = com.applovin.impl.a2.a((com.applovin.impl.sdk.ad.b) r22)
            r1.putAll(r3)
            com.applovin.impl.m1 r3 = r20.E()
            java.lang.String r4 = "handlePreload"
            r3.a((java.lang.String) r14, (java.lang.String) r4, (java.lang.Throwable) r0, (java.util.Map) r1)
            java.lang.String r0 = "Internal error while caching"
            java.util.Map r0 = com.applovin.impl.sdk.utils.CollectionUtils.map(r12, r0)
            r0.put(r13, r10)
            android.content.Intent r1 = new android.content.Intent
            r1.<init>(r2)
            com.applovin.impl.sdk.AppLovinBroadcastManager.sendBroadcast(r1, r0)
        L_0x00fd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.x6.a(com.applovin.impl.sdk.k, java.lang.String, com.applovin.impl.sdk.ad.b):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0148  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(android.net.Uri r11, com.applovin.impl.sdk.ad.b r12, com.applovin.adview.AppLovinAdView r13, com.applovin.impl.sdk.k r14) {
        /*
            java.lang.String r0 = "UriUtils"
            java.lang.String r1 = "Attempting to launch intent with configuration:\n"
            com.applovin.impl.w6 r2 = new com.applovin.impl.w6
            r2.<init>()
            java.lang.String r3 = "context_source"
            java.lang.String r3 = r11.getQueryParameter(r3)
            android.content.Context r13 = a((java.lang.String) r3, (com.applovin.adview.AppLovinAdView) r13, (com.applovin.impl.sdk.k) r14)
            r3 = 0
            java.lang.String r4 = "identifier"
            java.lang.String r4 = r11.getQueryParameter(r4)     // Catch:{ all -> 0x00a3 }
            com.applovin.impl.w6 r4 = r2.f(r4)     // Catch:{ all -> 0x00a3 }
            java.lang.String r5 = "action"
            java.lang.String r5 = r11.getQueryParameter(r5)     // Catch:{ all -> 0x00a3 }
            com.applovin.impl.w6 r4 = r4.d(r5)     // Catch:{ all -> 0x00a3 }
            java.lang.String r5 = "data"
            java.lang.String r5 = r11.getQueryParameter(r5)     // Catch:{ all -> 0x00a3 }
            java.lang.String r6 = "type"
            java.lang.String r6 = r11.getQueryParameter(r6)     // Catch:{ all -> 0x00a3 }
            com.applovin.impl.w6 r4 = r4.a(r5, r6)     // Catch:{ all -> 0x00a3 }
            java.lang.String r5 = "flags"
            java.lang.String r5 = r11.getQueryParameter(r5)     // Catch:{ all -> 0x00a3 }
            com.applovin.impl.w6 r4 = r4.b(r5)     // Catch:{ all -> 0x00a3 }
            java.lang.String r5 = "extras"
            java.lang.String r5 = r11.getQueryParameter(r5)     // Catch:{ all -> 0x00a3 }
            com.applovin.impl.w6 r4 = r4.e(r5)     // Catch:{ all -> 0x00a3 }
            java.lang.String r5 = "categories"
            java.lang.String r5 = r11.getQueryParameter(r5)     // Catch:{ all -> 0x00a3 }
            com.applovin.impl.w6 r4 = r4.a(r5)     // Catch:{ all -> 0x00a3 }
            java.lang.String r5 = "clip_data_uri"
            java.lang.String r5 = r11.getQueryParameter(r5)     // Catch:{ all -> 0x00a3 }
            java.lang.String r6 = "clip_data_mime_type"
            java.lang.String r6 = r11.getQueryParameter(r6)     // Catch:{ all -> 0x00a3 }
            java.lang.String r7 = "clip_data_label"
            java.lang.String r7 = r11.getQueryParameter(r7)     // Catch:{ all -> 0x00a3 }
            com.applovin.impl.w6 r4 = r4.a(r5, r6, r7)     // Catch:{ all -> 0x00a3 }
            java.lang.String r5 = "source_bounds"
            java.lang.String r5 = r11.getQueryParameter(r5)     // Catch:{ all -> 0x00a3 }
            com.applovin.impl.w6 r4 = r4.h(r5)     // Catch:{ all -> 0x00a3 }
            java.lang.String r5 = "component"
            java.lang.String r5 = r11.getQueryParameter(r5)     // Catch:{ all -> 0x00a3 }
            java.lang.String r6 = "class_name"
            java.lang.String r6 = r11.getQueryParameter(r6)     // Catch:{ all -> 0x00a3 }
            java.lang.String r7 = "package"
            java.lang.String r7 = r11.getQueryParameter(r7)     // Catch:{ all -> 0x00a3 }
            com.applovin.impl.w6 r4 = r4.b(r5, r6, r7)     // Catch:{ all -> 0x00a3 }
            java.lang.String r5 = "selector_action"
            java.lang.String r5 = r11.getQueryParameter(r5)     // Catch:{ all -> 0x00a3 }
            r4.g(r5)     // Catch:{ all -> 0x00a3 }
            boolean r4 = r13 instanceof android.app.Activity     // Catch:{ all -> 0x00a3 }
            if (r4 != 0) goto L_0x00a7
            r4 = 268435456(0x10000000, float:2.5243549E-29)
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ all -> 0x00a3 }
            r2.b(r4)     // Catch:{ all -> 0x00a3 }
            goto L_0x00a7
        L_0x00a3:
            r1 = move-exception
            r5 = r1
            goto L_0x013f
        L_0x00a7:
            java.lang.String r4 = "use_chooser"
            java.lang.String r4 = r11.getQueryParameter(r4)     // Catch:{ all -> 0x00a3 }
            boolean r4 = java.lang.Boolean.parseBoolean(r4)     // Catch:{ all -> 0x00a3 }
            if (r4 == 0) goto L_0x00be
            java.lang.String r4 = "chooser_title"
            java.lang.String r4 = r11.getQueryParameter(r4)     // Catch:{ all -> 0x00a3 }
            android.content.Intent r2 = r2.c(r4)     // Catch:{ all -> 0x00a3 }
            goto L_0x00c2
        L_0x00be:
            android.content.Intent r2 = r2.a()     // Catch:{ all -> 0x00a3 }
        L_0x00c2:
            r14.O()     // Catch:{ all -> 0x00e3 }
            boolean r4 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x00e3 }
            if (r4 == 0) goto L_0x00e7
            com.applovin.impl.sdk.o r4 = r14.O()     // Catch:{ all -> 0x00e3 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e3 }
            r5.<init>(r1)     // Catch:{ all -> 0x00e3 }
            java.lang.String r1 = a((android.content.Intent) r2)     // Catch:{ all -> 0x00e3 }
            r5.append(r1)     // Catch:{ all -> 0x00e3 }
            java.lang.String r1 = r5.toString()     // Catch:{ all -> 0x00e3 }
            r4.a((java.lang.String) r0, (java.lang.String) r1)     // Catch:{ all -> 0x00e3 }
            goto L_0x00e7
        L_0x00e3:
            r1 = move-exception
            r5 = r1
            r3 = r2
            goto L_0x013f
        L_0x00e7:
            android.content.pm.PackageManager r1 = r13.getPackageManager()     // Catch:{ all -> 0x00e3 }
            android.content.ComponentName r1 = r2.resolveActivity(r1)     // Catch:{ all -> 0x00e3 }
            if (r1 == 0) goto L_0x011e
            r13.startActivity(r2)     // Catch:{ all -> 0x00e3 }
            r14.O()     // Catch:{ all -> 0x00e3 }
            boolean r1 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x00e3 }
            if (r1 == 0) goto L_0x0106
            com.applovin.impl.sdk.o r1 = r14.O()     // Catch:{ all -> 0x00e3 }
            java.lang.String r4 = "Successfully launched intent"
            r1.a((java.lang.String) r0, (java.lang.String) r4)     // Catch:{ all -> 0x00e3 }
        L_0x0106:
            android.content.Intent r1 = new android.content.Intent     // Catch:{ all -> 0x00e3 }
            java.lang.String r4 = "com.applovin.custom_intent_launch_success"
            r1.<init>(r4)     // Catch:{ all -> 0x00e3 }
            com.applovin.impl.sdk.AppLovinBroadcastManager.sendBroadcast(r1, r3)     // Catch:{ all -> 0x00e3 }
            java.util.Map r1 = a((android.content.Intent) r2, (android.net.Uri) r11, (com.applovin.impl.sdk.ad.b) r12)     // Catch:{ all -> 0x00e3 }
            com.applovin.impl.f r3 = r14.g()     // Catch:{ all -> 0x00e3 }
            com.applovin.impl.y1 r4 = com.applovin.impl.y1.L     // Catch:{ all -> 0x00e3 }
            r3.d((com.applovin.impl.y1) r4, (java.util.Map) r1)     // Catch:{ all -> 0x00e3 }
            goto L_0x015e
        L_0x011e:
            r14.O()     // Catch:{ all -> 0x00e3 }
            boolean r1 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x00e3 }
            if (r1 == 0) goto L_0x0130
            com.applovin.impl.sdk.o r1 = r14.O()     // Catch:{ all -> 0x00e3 }
            java.lang.String r3 = "No activity found to handle the intent"
            r1.b(r0, r3)     // Catch:{ all -> 0x00e3 }
        L_0x0130:
            java.util.Map r7 = a((android.content.Intent) r2, (android.net.Uri) r11, (com.applovin.impl.sdk.ad.b) r12)     // Catch:{ all -> 0x00e3 }
            java.lang.String r4 = "noActivityToHandleIntent"
            r5 = 0
            r6 = r11
            r8 = r12
            r9 = r13
            r10 = r14
            a(r4, r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x00e3 }
            goto L_0x015e
        L_0x013f:
            r14.O()
            boolean r1 = com.applovin.impl.sdk.o.a()
            if (r1 == 0) goto L_0x0151
            com.applovin.impl.sdk.o r1 = r14.O()
            java.lang.String r2 = "Exception while launching intent"
            r1.a(r0, r2, r5)
        L_0x0151:
            java.util.Map r7 = a((android.content.Intent) r3, (android.net.Uri) r11, (com.applovin.impl.sdk.ad.b) r12)
            java.lang.String r4 = "intentLaunchException"
            r6 = r11
            r8 = r12
            r9 = r13
            r10 = r14
            a(r4, r5, r6, r7, r8, r9, r10)
        L_0x015e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.x6.a(android.net.Uri, com.applovin.impl.sdk.ad.b, com.applovin.adview.AppLovinAdView, com.applovin.impl.sdk.k):void");
    }

    private static Context a(String str, AppLovinAdView appLovinAdView, k kVar) {
        if ("application".equalsIgnoreCase(str)) {
            return k.o();
        }
        if ("activity".equalsIgnoreCase(str)) {
            Activity b2 = r7.b(appLovinAdView, kVar);
            if (b2 != null) {
                return b2;
            }
            kVar.O();
            if (o.a()) {
                kVar.O().k("UriUtils", "Could not retrieve the activity context. Falling back to view context.");
            }
        }
        return appLovinAdView.getContext();
    }

    private static void a(String str, Throwable th, Uri uri, Map map, b bVar, Context context, k kVar) {
        AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_intent_launch_failure"), (Map<String, Object>) null);
        HashMap hashMap = new HashMap(map);
        if (th != null) {
            kVar.E().a("UriUtils", "launchCustomIntent", th, map);
            CollectionUtils.putStringIfValid("top_main_method", th.toString(), hashMap);
        }
        CollectionUtils.putStringIfValid("source", str, hashMap);
        kVar.g().d(y1.M, (Map) hashMap);
        a(uri, bVar, context, kVar);
    }

    private static void a(Uri uri, b bVar, Context context, k kVar) {
        String queryParameter = uri.getQueryParameter("fallback_url");
        if (TextUtils.isEmpty(queryParameter)) {
            kVar.O();
            if (o.a()) {
                kVar.O().b("UriUtils", "Could not find fallback URL to open from query parameters");
                return;
            }
            return;
        }
        kVar.O();
        if (o.a()) {
            C3038OoooO.OooOOO0("Opening fallback URL: ", queryParameter, kVar.O(), "UriUtils");
        }
        b(Uri.parse(queryParameter), bVar, context, kVar);
    }

    private static Map a(Intent intent, Uri uri, b bVar) {
        Map a2 = a2.a((AppLovinAdImpl) bVar);
        CollectionUtils.putStringIfValid("url", uri.toString(), a2);
        CollectionUtils.putStringIfValid("details", a(intent), a2);
        return a2;
    }

    private static String a(Intent intent) {
        if (intent == null) {
            return "Intent not available";
        }
        ComponentName component = intent.getComponent();
        StringBuilder sb = new StringBuilder("Identifier: ");
        sb.append(k0.i() ? intent.getIdentifier() : null);
        sb.append("\nAction: ");
        sb.append(intent.getAction());
        sb.append("\nData: ");
        sb.append(intent.getData());
        sb.append("\nType: ");
        sb.append(intent.getType());
        sb.append("\nFlags: ");
        sb.append(intent.getFlags());
        sb.append("\nExtras: ");
        sb.append(intent.getExtras());
        sb.append("\nCategories: ");
        sb.append(intent.getCategories());
        sb.append("\nClipData: ");
        sb.append(intent.getClipData());
        sb.append("\nSourceBounds: ");
        sb.append(intent.getSourceBounds());
        sb.append("\nComponent: ");
        sb.append(component != null ? component.flattenToString() : intent.getPackage());
        sb.append("\nSelector: ");
        sb.append(intent.getSelector());
        return sb.toString();
    }

    private static void a(String str, String str2, com.applovin.impl.adview.a aVar, k kVar) {
        a(Uri.parse(str), str2, aVar.g(), aVar.f().getContext(), kVar);
        l2.b(aVar.e(), (AppLovinAd) aVar.g(), aVar.i());
    }

    public static Boolean a(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            boolean z = true;
            packageManager.getPackageInfo("com.android.vending", 1);
            int applicationEnabledSetting = packageManager.getApplicationEnabledSetting("com.android.vending");
            if (applicationEnabledSetting != 2) {
                if (applicationEnabledSetting != 3) {
                    z = false;
                }
            }
            return Boolean.valueOf(z);
        } catch (PackageManager.NameNotFoundException unused) {
            return Boolean.TRUE;
        } catch (Throwable unused2) {
            return null;
        }
    }
}
