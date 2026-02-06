package com.applovin.impl.sdk;

import android.content.Intent;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.a7;
import com.applovin.impl.d1;
import com.applovin.impl.f6;
import com.applovin.impl.i4;
import com.applovin.impl.l4;
import com.applovin.impl.n1;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.network.d;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.w4;
import com.applovin.sdk.AppLovinEventParameters;
import com.applovin.sdk.AppLovinEventService;
import com.applovin.sdk.AppLovinEventTypes;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.internal.ServerProtocol;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.d9;
import com.ironsource.ne;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.C1827HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;

public class EventServiceImpl implements AppLovinEventService {
    public static final List<String> ALLOW_PRE_INIT_EVENT_TYPES = Arrays.asList(new String[]{"landing", d9.h.e0, "resumed", "cf_start", "tos_ok", "gdpr_ok"});
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final AtomicBoolean f3484b = new AtomicBoolean();

    public EventServiceImpl(k kVar) {
        this.a = kVar;
    }

    private void a(String str, Map map) {
        boolean contains = ALLOW_PRE_INIT_EVENT_TYPES.contains(str);
        this.a.q0().a((w4) new f6(this.a, contains, "submitTrackEventPostback", new C1827HISPj7KHQ7((Object) this, (Object) str, (Object) map, contains, 7)), r5.b.OTHER);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(String str, Map map, Map map2) {
        Map map3 = CollectionUtils.map("AppLovin-Event", str);
        map3.put("AppLovin-SDK-Name", "AppLovin-MAX");
        d.b d = d.b().d(b()).a(a()).a(map3).c(a(str, map, map2)).a(((Boolean) this.a.a(l4.L4)).booleanValue()).a(i4.a.a(((Integer) this.a.a(l4.W4)).intValue())).d(false);
        if (this.a.s0().c()) {
            d.b(CollectionUtils.map("axon_test_code", "1"));
        }
        this.a.e0().e(d.a());
    }

    private void c(String str, Map map, Map map2) {
        if (map.containsKey(FirebaseAnalytics.Param.ITEMS)) {
            Object obj = map.get(FirebaseAnalytics.Param.ITEMS);
            if (!(obj instanceof List)) {
                a("Invalid 'items' value: expected a list.");
                return;
            }
            for (Object obj2 : (List) obj) {
                if (!(obj2 instanceof Map)) {
                    a("Invalid element in 'items': expected a map.");
                    return;
                }
            }
        }
        this.a.q0().a((w4) new f6(this.a, false, C0810OooO0o.OooO0o("track_event:", str), new C3377HISPj7KHQ7(10, str, (Object) this, (Object) map, (Object) map2)), r5.b.OTHER);
    }

    private String d() {
        return C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), (String) this.a.a(l4.t0), "4.0/pix");
    }

    public void maybeTrackAppOpenEvent() {
        if (this.f3484b.compareAndSet(false, true)) {
            this.a.G().trackEvent("landing");
        }
    }

    public String toString() {
        return "EventService{}";
    }

    public void trackCheckout(String str, Map<String, String> map) {
        Map<String, String> map2 = CollectionUtils.map(map);
        map2.put("transaction_id", str);
        trackEvent(AppLovinEventTypes.USER_COMPLETED_CHECKOUT, map2);
    }

    public void trackEvent(String str) {
        trackEvent(str, new HashMap());
    }

    public void trackEventSynchronously(String str) {
        this.a.O();
        if (o.a()) {
            o O = this.a.O();
            O.a("AppLovinEventService", "Tracking event: \"" + str + "\" synchronously");
        }
        n1 n1Var = new n1(str, new HashMap());
        boolean contains = this.a.c(l4.A0).contains(n1Var.c());
        Map a2 = a(n1Var, true, contains);
        HashMap hashMap = new HashMap(n1Var.d());
        if (((Boolean) this.a.a(l4.e5)).booleanValue() || ((Boolean) this.a.a(l4.Z4)).booleanValue()) {
            hashMap.putAll(a2);
            a2 = null;
        }
        this.a.e0().e(d.b().d(d()).a(c()).b(a2).c((Map) hashMap).a(a(n1Var, contains)).c(((Boolean) this.a.a(l4.o5)).booleanValue()).a(((Boolean) this.a.a(l4.L4)).booleanValue()).a());
    }

    public void trackInAppPurchase(Intent intent, Map<String, String> map) {
        Map<String, String> map2 = CollectionUtils.map(map);
        try {
            map2.put(AppLovinEventParameters.IN_APP_PURCHASE_DATA, intent.getStringExtra("INAPP_PURCHASE_DATA"));
            map2.put(AppLovinEventParameters.IN_APP_DATA_SIGNATURE, intent.getStringExtra("INAPP_DATA_SIGNATURE"));
        } catch (Throwable th) {
            o.c("AppLovinEventService", "Unable to track in app purchase - invalid purchase intent", th);
            this.a.E().a("AppLovinEventService", "trackIAP", th);
        }
        trackEvent(AppLovinEventTypes.USER_COMPLETED_IN_APP_PURCHASE, map2);
    }

    public void trackEvent(String str, Map<String, ?> map) {
        trackEvent(str, map, new HashMap());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(String str, Map map, boolean z) {
        n1 n1Var = new n1(str, map);
        boolean contains = this.a.c(l4.A0).contains(n1Var.c());
        Map a2 = a(n1Var, false, contains);
        HashMap hashMap = new HashMap(n1Var.d());
        if (((Boolean) this.a.a(l4.e5)).booleanValue() || ((Boolean) this.a.a(l4.Z4)).booleanValue()) {
            hashMap.putAll(a2);
            a2 = null;
        }
        this.a.e0().e(d.b().d(d()).a(c()).a(a(n1Var, contains)).b(a2).c((Map) hashMap).c(((Boolean) this.a.a(l4.o5)).booleanValue()).a(((Boolean) this.a.a(l4.L4)).booleanValue()).d(z).a(i4.a.a(((Integer) this.a.a(l4.V4)).intValue())).a());
    }

    public void trackEvent(String str, Map<String, ?> map, Map<String, Object> map2) {
        if (TextUtils.isEmpty(str)) {
            a("Unable to track empty event");
        } else if (this.a.c(l4.B0).contains(str)) {
            c(str, map, map2);
        } else {
            a(str, (Map) map);
        }
    }

    private String b() {
        return C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), (String) this.a.a(l4.v0), "v1/app");
    }

    private String c() {
        return C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), (String) this.a.a(l4.u0), "4.0/pix");
    }

    private void a(String str) {
        o.h("AppLovinEventService", str);
        if (a7.c(this.a)) {
            throw new IllegalArgumentException(str);
        }
    }

    private Map a(n1 n1Var, boolean z, boolean z2) {
        Map a2 = this.a.B().a((Map) null, z, false);
        a2.put("event_id", n1Var.b());
        a2.put("ts", Long.toString(n1Var.a()));
        if (z2) {
            a2.put(NotificationCompat.CATEGORY_EVENT, n1Var.c());
        } else {
            a2.put(NotificationCompat.CATEGORY_EVENT, "postinstall");
            a2.put("sub_event", n1Var.c());
        }
        return a7.a(a2);
    }

    private Map a(n1 n1Var, boolean z) {
        HashMap hashMap = new HashMap();
        if (z) {
            hashMap.put("AppLovin-Event", n1Var.c());
        } else {
            hashMap.put("AppLovin-Event", "postinstall");
            hashMap.put("AppLovin-Sub-Event", n1Var.c());
        }
        return hashMap;
    }

    private Map a(String str, Map map, Map map2) {
        HashMap hashMap = new HashMap();
        n1 n1Var = new n1(str, map);
        hashMap.put("id", n1Var.b());
        hashMap.put("name", n1Var.c());
        hashMap.put("data", n1Var.d());
        hashMap.put("timestamp", d1.a(n1Var.a()));
        Map D = this.a.B().D();
        hashMap.put("app_info", D);
        hashMap.put(DeviceRequestsHelper.DEVICE_INFO_PARAM, this.a.B().n());
        CollectionUtils.putObjectToStringIfValid("dedupe_id", map2.get("dedupe_id"), hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("connectEventKey", this.a.r());
        CollectionUtils.putStringIfValid("eventId", this.a.F(), hashMap2);
        hashMap2.put(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, AppLovinSdk.VERSION);
        hashMap2.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.a.i0());
        hashMap2.put(ne.G, this.a.B().x());
        if (((Boolean) this.a.a(l4.z3)).booleanValue()) {
            CollectionUtils.putStringIfValid("art", this.a.s(), hashMap2);
        }
        HashMap hashMap3 = new HashMap();
        hashMap3.put("firstVisitTs", D.get("ia_v2"));
        hashMap3.put("lastVisitTs", D.get("last_launch_ms"));
        hashMap3.put("visitCount", D.get("app_launch_count"));
        hashMap3.put("currentVisitStartTs", D.get("alts_ms"));
        hashMap2.put("visitInfo", hashMap3);
        hashMap.put("axon", hashMap2);
        return hashMap;
    }

    private String a() {
        return C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), (String) this.a.a(l4.w0), "v1/app");
    }
}
