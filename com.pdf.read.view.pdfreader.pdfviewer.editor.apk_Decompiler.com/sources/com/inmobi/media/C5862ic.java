package com.inmobi.media;

import com.facebook.internal.ServerProtocol;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.ic  reason: case insensitive filesystem */
public final class C5862ic implements O9, Fa, J2 {
    public static final C5862ic a;

    /* renamed from: b  reason: collision with root package name */
    public static final String f4514b = "ic";
    public static final List c;
    public static final AtomicBoolean d = new AtomicBoolean(false);
    public static volatile TelemetryConfig e;
    public static C5824g4 f;
    public static volatile C6037uc g;
    public static final C5847hc h = C5847hc.a;
    public static C5982qc i;

    static {
        C5862ic icVar = new C5862ic();
        a = icVar;
        ArrayList o00o0O = OooOO0O.o00o0O("AdLoadCalled", "AdLoadDroppedAtSDK", "AdLoadSuccessful", "AdLoadFailed", "ServerFill", "ServerNoFill", "ServerError", "AssetDownloaded", "AdShowCalled", "AdShowSuccessful", "AdShowFailed", "AdGetSignalsCalled", "AdGetSignalsSucceeded", "AdGetSignalsFailed", "UnifiedIdNetworkCallRequested", "UnifiedIdNetworkResponseFailure", "FetchApiInvoked", "FetchCallbackFailure", "AdImpressionSuccessful", "RenderSuccess", "ParseSuccess", "PageStarted", "WebViewLoadFinished", "FireAdReady", "WebViewLoadCalled", "FireAdFailed", "ResourceCacheMiss", "ResourceCacheHit", "ResourceDiskCacheFileMissing", "ResourceDiskCacheFileEvicted", "LowAvailableSpaceForCache", "WebViewRenderProcessGoneEvent", "clickStartCalled", "landingsStartSuccess", "landingsStartFailed", "browserOpenFailed", "landingsPageStarted", "landingsCompleteSuccess", "landingsCompleteFailed", "ImmersiveNotSupported", "AdNotReady", "IAPFetchFailed", "BillingClientConnectionError", "BillingClientNotCompatible");
        c = o00o0O;
        LinkedHashMap linkedHashMap = K2.a;
        Config a2 = I2.a("telemetry", Kb.b(), icVar);
        C8255OooO0o0.OooOO0O(a2, "null cannot be cast to non-null type com.inmobi.commons.core.configs.TelemetryConfig");
        e = (TelemetryConfig) a2;
        TelemetryConfig telemetryConfig = e;
        g = new C6037uc(new C5907lc(telemetryConfig.getEnabled(), telemetryConfig.getAssetConfig().isImageEnabled(), telemetryConfig.getAssetConfig().isGifEnabled(), telemetryConfig.getAssetConfig().isVideoEnabled(), telemetryConfig.isGeneralEventsDisabled(), telemetryConfig.getPriorityEventsList(), telemetryConfig.getSamplingFactor()), OooOO0.o0000oo0(o00o0O));
    }

    public static final void b(String str, Map map, C5922mc mcVar) {
        C8255OooO0o0.OooOOO0(str, "eventType");
        C8255OooO0o0.OooOOO0(map, "keyValueMap");
        C8255OooO0o0.OooOOO0(mcVar, "telemetryEventType");
        Kb.a((Runnable) new C3429HISPj7KHQ7(str, 25, map, mcVar));
    }

    public static final void c() {
        if (!d.getAndSet(true)) {
            C5862ic icVar = a;
            if (R1.a((R1) Db.e()) > 0) {
                icVar.b();
            }
            Kb.f().a(new int[]{2, 1, 150, 152, 151}, (Function1) h);
            i = new C5982qc(e);
        }
    }

    public final void a(Config config) {
        C8255OooO0o0.OooOOO0(config, "config");
        if (config instanceof TelemetryConfig) {
            TelemetryConfig telemetryConfig = (TelemetryConfig) config;
            e = telemetryConfig;
            g = new C6037uc(new C5907lc(telemetryConfig.getEnabled(), telemetryConfig.getAssetConfig().isImageEnabled(), telemetryConfig.getAssetConfig().isGifEnabled(), telemetryConfig.getAssetConfig().isVideoEnabled(), telemetryConfig.isGeneralEventsDisabled(), telemetryConfig.getPriorityEventsList(), telemetryConfig.getSamplingFactor()), OooOO0.o0000oo0(c));
            C5982qc qcVar = i;
            if (qcVar != null) {
                qcVar.a = telemetryConfig;
            }
        }
    }

    public final void b() {
        if (d.get()) {
            C5779d4 eventConfig = e.getEventConfig();
            eventConfig.k = e.getTelemetryUrl();
            C5824g4 g4Var = f;
            if (g4Var == null) {
                f = new C5824g4(Db.e(), this, eventConfig, this);
            } else {
                g4Var.i = eventConfig;
            }
            C5824g4 g4Var2 = f;
            if (g4Var2 != null) {
                C5779d4 d4Var = g4Var2.i;
                if (!g4Var2.f.get() && d4Var != null) {
                    g4Var2.a(d4Var.c, true);
                }
            }
        }
    }

    public static final void c(String str, Map map, C5922mc mcVar) {
        String str2;
        C8255OooO0o0.OooOOO0(str, "$eventType");
        C8255OooO0o0.OooOOO0(map, "$keyValueMap");
        C8255OooO0o0.OooOOO0(mcVar, "$telemetryEventType");
        Objects.toString(map);
        try {
            if (g != null) {
                C5862ic icVar = a;
                if (!a(str, map, mcVar)) {
                    C6037uc ucVar = g;
                    if (ucVar != null) {
                        int a2 = ucVar.a(mcVar, str);
                        if (a2 == 0) {
                            map.put("samplingRate", Integer.valueOf(C8275HISPj7KHQ7.OoooO((((double) 1) - e.getSamplingFactor()) * ((double) 100))));
                        } else if (a2 == 1) {
                            map.put("samplingRate", 100);
                        } else {
                            return;
                        }
                        int ordinal = mcVar.ordinal();
                        if (ordinal == 0) {
                            str2 = "sdk";
                        } else if (ordinal == 1) {
                            str2 = "template";
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        C5967pc pcVar = new C5967pc(str, (String) null, str2);
                        map.put("eventType", pcVar.a);
                        String uuid = UUID.randomUUID().toString();
                        C8255OooO0o0.OooOO0o(uuid, "toString(...)");
                        map.put("eventId", uuid);
                        map.put("isTemplateEvent", Boolean.valueOf(mcVar == C5922mc.TEMPLATE));
                        String jSONObject = new JSONObject(map).toString();
                        C8255OooO0o0.OooOO0o(jSONObject, "toString(...)");
                        pcVar.d = jSONObject;
                        int a3 = (R1.a((R1) Db.e()) + 1) - e.getMaxEventsToPersist();
                        if (a3 > 0) {
                            Db.e().a(a3);
                            int a4 = C5937nc.a() + a3;
                            if (a4 != -1) {
                                C5937nc.f4544b = a4;
                                C5796e6 e6Var = C5937nc.a;
                                if (e6Var != null) {
                                    C5796e6.a(e6Var, "count", a4, false, 4, (Object) null);
                                }
                            }
                        }
                        Db.e().a((Object) pcVar);
                        icVar.b();
                        return;
                    }
                    C8255OooO0o0.Ooooo00("mTelemetryValidator");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x003d, code lost:
        if (r0.f.contains(r3) == false) goto L_0x008e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0066, code lost:
        if (r5.a.f4529b == false) goto L_0x008e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0079, code lost:
        if (r5.a.c == false) goto L_0x008e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x008c, code lost:
        if (r5.a.d == false) goto L_0x008e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean a(java.lang.String r3, java.util.Map r4, com.inmobi.media.C5922mc r5) {
        /*
            com.inmobi.media.uc r0 = g
            if (r0 == 0) goto L_0x0093
            java.lang.String r1 = "telemetryEventType"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r1)
            java.lang.String r1 = "keyValueMap"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r1)
            java.lang.String r1 = "eventType"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r1)
            com.inmobi.media.lc r1 = r0.a
            boolean r1 = r1.a
            r2 = 1
            if (r1 != 0) goto L_0x001c
            goto L_0x008e
        L_0x001c:
            int r5 = r5.ordinal()
            if (r5 == 0) goto L_0x002c
            if (r5 != r2) goto L_0x0026
            goto L_0x0090
        L_0x0026:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L_0x002c:
            com.inmobi.media.Eb r5 = r0.f4579b
            r5.getClass()
            com.inmobi.media.lc r0 = r5.a
            boolean r1 = r0.e
            if (r1 == 0) goto L_0x0040
            java.util.List r0 = r0.f
            boolean r0 = r0.contains(r3)
            if (r0 != 0) goto L_0x0040
            goto L_0x008e
        L_0x0040:
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L_0x0090
            java.lang.String r0 = "AssetDownloaded"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L_0x0090
            java.lang.String r3 = "assetType"
            boolean r0 = r4.containsKey(r3)
            if (r0 == 0) goto L_0x0090
            java.lang.Object r0 = r4.get(r3)
            java.lang.String r1 = "image"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0069
            com.inmobi.media.lc r0 = r5.a
            boolean r0 = r0.f4529b
            if (r0 != 0) goto L_0x0069
            goto L_0x008e
        L_0x0069:
            java.lang.Object r0 = r4.get(r3)
            java.lang.String r1 = "gif"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x007c
            com.inmobi.media.lc r0 = r5.a
            boolean r0 = r0.c
            if (r0 != 0) goto L_0x007c
            goto L_0x008e
        L_0x007c:
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r4 = "video"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x0090
            com.inmobi.media.lc r3 = r5.a
            boolean r3 = r3.d
            if (r3 != 0) goto L_0x0090
        L_0x008e:
            r3 = 0
            goto L_0x0091
        L_0x0090:
            r3 = r2
        L_0x0091:
            r3 = r3 ^ r2
            return r3
        L_0x0093:
            java.lang.String r3 = "mTelemetryValidator"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r3)
            r3 = 0
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5862ic.a(java.lang.String, java.util.Map, com.inmobi.media.mc):boolean");
    }

    public final C5809f4 a() {
        int i2;
        String str;
        if (E3.a.p() == 1) {
            i2 = e.getWifiConfig().a();
        } else {
            i2 = e.getMobileConfig().a();
        }
        ArrayList o0000ooO = OooOO0.o0000ooO(Db.e().b(i2));
        if (!a("DatabaseMaxLimitReachedV2", HISPj7KHQ7.BsUTWEAMAI(), C5922mc.SDK) && o0000ooO.size() < i2 && C5937nc.a() > 0) {
            int a2 = C5937nc.a();
            C5967pc pcVar = new C5967pc("DatabaseMaxLimitReachedV2", (String) null, "sdk");
            String jSONObject = new JSONObject(HISPj7KHQ7.cWbN6pumKk(new Pair("eventId", OooOOO0.cWbN6pumKk("toString(...)")), new Pair("eventType", "DatabaseMaxLimitReachedV2"), new Pair("samplingRate", 100), new Pair("isTemplateEvent", Boolean.FALSE), new Pair("eventLostCount", Integer.valueOf(a2)))).toString();
            C8255OooO0o0.OooOO0o(jSONObject, "toString(...)");
            pcVar.d = jSONObject;
            C5937nc.c = Integer.valueOf(pcVar.c);
            o0000ooO.add(pcVar);
        }
        if (o0000ooO.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = o0000ooO.iterator();
        while (it2.hasNext()) {
            arrayList.add(Integer.valueOf(((C5967pc) it2.next()).c));
        }
        try {
            String b2 = Kb.b();
            if (b2 == null) {
                b2 = "";
            }
            LinkedHashMap OyIbF7L6XB = HISPj7KHQ7.OyIbF7L6XB(new Pair("im-accid", b2), new Pair(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, "4.0.0"), new Pair("mk-version", Lb.a()), new Pair("u-appbid", C5761c1.a), new Pair("tp", Lb.d()));
            String f2 = Lb.f();
            if (f2 != null) {
                OyIbF7L6XB.put("tp-v", f2);
            }
            JSONObject jSONObject2 = new JSONObject(OyIbF7L6XB);
            JSONArray jSONArray = new JSONArray();
            Iterator it3 = o0000ooO.iterator();
            while (it3.hasNext()) {
                C5967pc pcVar2 = (C5967pc) it3.next();
                if (oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(pcVar2.a()).toString().length() > 0) {
                    jSONArray.put(new JSONObject(pcVar2.a()));
                }
            }
            jSONObject2.put("payload", jSONArray);
            str = jSONObject2.toString();
        } catch (JSONException unused) {
            str = null;
        }
        if (str != null) {
            return new C5809f4(arrayList, str);
        }
        return null;
    }
}
