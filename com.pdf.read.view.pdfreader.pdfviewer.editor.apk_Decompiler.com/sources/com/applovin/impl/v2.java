package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAppOpenAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxNativeAdAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class v2 implements Comparable, AppLovinCommunicatorSubscriber {
    private final List A;
    private final List B;
    private final List C;
    private final List D;
    private final Map E;
    private final boolean F;
    private final boolean G;
    private final n6 H;
    private final boolean I;
    private final String J;
    private final Map K;
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final a f3553b;
    private int c;
    private final boolean d;
    private final boolean e;
    private final boolean f;
    private final boolean g;
    private boolean h;
    private final boolean i;
    private final boolean j;
    private final boolean k;
    private final boolean l;
    private final boolean m;
    private final boolean n;
    private final boolean o;
    private final String p;
    private final String q;
    private String r;
    private String s;
    private final String t;
    private final String u;
    private final String v;
    private final String w;
    private final int x;
    private final List y;
    private final List z;

    public enum a {
        MISSING("MISSING"),
        INCOMPLETE_INTEGRATION("INCOMPLETE INTEGRATION"),
        INVALID_INTEGRATION("INVALID INTEGRATION"),
        COMPLETE("COMPLETE");
        
        private final String a;

        private a(String str) {
            this.a = str;
        }

        /* access modifiers changed from: private */
        public String b() {
            return this.a;
        }
    }

    public enum b {
        NOT_SUPPORTED("Not Supported", -65536, "This network does not support test mode."),
        INVALID_INTEGRATION("Invalid Integration", -65536, "Please address all the integration issue(s) marked in red above."),
        NOT_INITIALIZED("Not Initialized", -65536, "Please configure this network in your MAX dashboard."),
        DISABLED("Enable", -16776961, "Please re-launch the app to enable test ads."),
        READY("", -16776961, "");
        
        private final String a;

        /* renamed from: b  reason: collision with root package name */
        private final int f3555b;
        private final String c;

        private b(String str, int i2, String str2) {
            this.a = str;
            this.f3555b = i2;
            this.c = str2;
        }

        public String b() {
            return this.c;
        }

        public String c() {
            return this.a;
        }

        public int d() {
            return this.f3555b;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:66:0x0217  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0260 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0276  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0282  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x02bb  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x02ce  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0320  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public v2(org.json.JSONObject r20, com.applovin.impl.sdk.k r21) {
        /*
            r19 = this;
            r1 = r19
            r2 = r20
            r3 = r21
            java.lang.String r4 = "MediatedNetwork"
            r19.<init>()
            r1.a = r3
            java.lang.String r0 = "name"
            java.lang.String r5 = ""
            java.lang.String r0 = com.applovin.impl.sdk.utils.JsonUtils.getString(r2, r0, r5)
            r1.p = r0
            java.lang.String r6 = "display_name"
            java.lang.String r6 = com.applovin.impl.sdk.utils.JsonUtils.getString(r2, r6, r5)
            r1.q = r6
            java.lang.String r6 = "adapter_class"
            java.lang.String r7 = com.applovin.impl.sdk.utils.JsonUtils.getString(r2, r6, r5)
            r1.r = r7
            java.lang.String r7 = "latest_adapter_version"
            java.lang.String r7 = com.applovin.impl.sdk.utils.JsonUtils.getString(r2, r7, r5)
            r1.u = r7
            java.util.List r7 = r19.a((org.json.JSONObject) r20)
            r1.B = r7
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            java.lang.String r8 = "hide_if_missing"
            java.lang.Boolean r8 = com.applovin.impl.sdk.utils.JsonUtils.getBoolean(r2, r8, r7)
            boolean r8 = r8.booleanValue()
            r1.k = r8
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>()
            java.lang.String r9 = "configuration"
            org.json.JSONObject r8 = com.applovin.impl.sdk.utils.JsonUtils.getJSONObject((org.json.JSONObject) r2, (java.lang.String) r9, (org.json.JSONObject) r8)
            java.util.List r9 = r1.a((org.json.JSONObject) r8, (com.applovin.impl.sdk.k) r3)
            r1.z = r9
            java.lang.String r9 = "java_8_required"
            java.lang.Boolean r9 = com.applovin.impl.sdk.utils.JsonUtils.getBoolean(r8, r9, r7)
            boolean r9 = r9.booleanValue()
            r1.o = r9
            java.lang.String r9 = "has_micro_sdk"
            java.lang.Boolean r9 = com.applovin.impl.sdk.utils.JsonUtils.getBoolean(r8, r9, r7)
            boolean r9 = r9.booleanValue()
            r1.F = r9
            java.lang.String r9 = "hide_initialization_status"
            java.lang.Boolean r7 = com.applovin.impl.sdk.utils.JsonUtils.getBoolean(r8, r9, r7)
            boolean r7 = r7.booleanValue()
            r1.G = r7
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            java.lang.String r9 = "check_sdk_adapter_version_mismatch"
            java.lang.Boolean r7 = com.applovin.impl.sdk.utils.JsonUtils.getBoolean(r8, r9, r7)
            boolean r7 = r7.booleanValue()
            r1.n = r7
            java.lang.String r7 = "live_network_filtering_names"
            r9 = 0
            java.util.List r7 = com.applovin.impl.sdk.utils.JsonUtils.getList(r8, r7, r9)
            r1.C = r7
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
            java.lang.String r10 = "test_mode"
            org.json.JSONObject r7 = com.applovin.impl.sdk.utils.JsonUtils.getJSONObject((org.json.JSONObject) r8, (java.lang.String) r10, (org.json.JSONObject) r7)
            java.lang.String r11 = "network_names"
            org.json.JSONObject r11 = com.applovin.impl.sdk.utils.JsonUtils.getJSONObject((org.json.JSONObject) r7, (java.lang.String) r11, (org.json.JSONObject) r9)
            if (r11 == 0) goto L_0x00eb
            int r12 = r11.length()
            if (r12 <= 0) goto L_0x00eb
            java.util.ArrayList r12 = new java.util.ArrayList
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.util.List r0 = java.util.Arrays.asList(r0)
            r12.<init>(r0)
            java.util.HashMap r0 = new java.util.HashMap
            int r13 = r11.length()
            r0.<init>(r13)
            java.util.Iterator r13 = r11.keys()
        L_0x00c2:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L_0x00e6
            java.lang.Object r14 = r13.next()
            java.lang.String r14 = (java.lang.String) r14
            com.applovin.mediation.MaxAdFormat r15 = com.applovin.mediation.MaxAdFormat.formatFromString(r14)
            java.lang.String r14 = com.applovin.impl.sdk.utils.JsonUtils.getString(r11, r14, r9)
            if (r15 == 0) goto L_0x00c2
            boolean r16 = android.text.TextUtils.isEmpty(r14)
            if (r16 == 0) goto L_0x00df
            goto L_0x00c2
        L_0x00df:
            r12.add(r14)
            r0.put(r15, r14)
            goto L_0x00c2
        L_0x00e6:
            r1.D = r12
            r1.E = r0
            goto L_0x00f7
        L_0x00eb:
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.util.List r0 = java.util.Arrays.asList(r0)
            r1.D = r0
            r1.E = r9
        L_0x00f7:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            org.json.JSONObject r0 = com.applovin.impl.sdk.utils.JsonUtils.getJSONObject((org.json.JSONObject) r2, (java.lang.String) r10, (org.json.JSONObject) r0)
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            java.lang.String r11 = "supported"
            java.lang.Boolean r11 = com.applovin.impl.sdk.utils.JsonUtils.getBoolean(r0, r11, r10)
            boolean r11 = r11.booleanValue()
            r1.i = r11
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            java.lang.String r12 = "test_mode_requires_init"
            java.lang.Boolean r11 = com.applovin.impl.sdk.utils.JsonUtils.getBoolean(r2, r12, r11)
            boolean r11 = r11.booleanValue()
            r1.j = r11
            java.lang.String r11 = "message"
            java.lang.String r0 = com.applovin.impl.sdk.utils.JsonUtils.getString(r0, r11, r9)
            r1.v = r0
            java.lang.String r0 = "tcf_config"
            org.json.JSONObject r0 = com.applovin.impl.sdk.utils.JsonUtils.getJSONObject(r8, r0)
            com.applovin.impl.n6 r11 = new com.applovin.impl.n6
            java.lang.String r12 = r1.q
            r11.<init>(r0, r12)
            r1.H = r11
            java.lang.String r0 = "existence_classes"
            java.util.List r0 = com.applovin.impl.sdk.utils.JsonUtils.getList(r2, r0, r9)
            if (r0 == 0) goto L_0x0142
            boolean r0 = com.applovin.impl.a7.a((java.util.List) r0)
            r1.d = r0
            goto L_0x014e
        L_0x0142:
            java.lang.String r0 = "existence_class"
            java.lang.String r0 = com.applovin.impl.sdk.utils.JsonUtils.getString(r2, r0, r5)
            boolean r0 = com.applovin.impl.a7.a((java.lang.String) r0)
            r1.d = r0
        L_0x014e:
            java.util.List r11 = java.util.Collections.emptyList()
            java.lang.String r0 = r1.r
            java.lang.String r12 = "init_adapter_class"
            java.lang.String r12 = com.applovin.impl.sdk.utils.JsonUtils.getString(r8, r12, r9)
            if (r12 == 0) goto L_0x015e
            r1.r = r12
        L_0x015e:
            com.applovin.mediation.adapter.MaxAdapter r0 = com.applovin.impl.l3.a((java.lang.String) r0, (com.applovin.impl.sdk.k) r3)
            r12 = 1
            if (r0 == 0) goto L_0x0226
            r1.e = r12
            java.lang.String r14 = r0.getAdapterVersion()     // Catch:{ all -> 0x01bb }
            java.lang.String r15 = com.applovin.impl.l3.a((com.applovin.mediation.adapter.MaxAdapter) r0)     // Catch:{ all -> 0x01b8 }
            java.lang.String r12 = r1.r     // Catch:{ all -> 0x019e }
            boolean r12 = com.applovin.impl.l3.a((com.applovin.mediation.adapter.MaxAdapter) r0, (java.lang.String) r12)     // Catch:{ all -> 0x019e }
            r1.h = r12     // Catch:{ all -> 0x019e }
            java.lang.String r12 = "is_mrec_supported"
            java.lang.Boolean r7 = com.applovin.impl.sdk.utils.JsonUtils.getBoolean(r7, r12, r10)     // Catch:{ all -> 0x019e }
            boolean r7 = r7.booleanValue()     // Catch:{ all -> 0x019e }
            java.util.List r11 = r1.a((com.applovin.mediation.adapter.MaxAdapter) r0, (boolean) r7)     // Catch:{ all -> 0x019e }
            java.lang.String r7 = "native_ad_view_config"
            org.json.JSONObject r7 = com.applovin.impl.sdk.utils.JsonUtils.getJSONObject((org.json.JSONObject) r8, (java.lang.String) r7, (org.json.JSONObject) r9)     // Catch:{ all -> 0x019e }
            if (r7 == 0) goto L_0x01ad
            java.lang.String r10 = "min_adapter_version"
            java.lang.String r10 = com.applovin.impl.sdk.utils.JsonUtils.getString(r7, r10, r9)     // Catch:{ all -> 0x019e }
            if (r10 == 0) goto L_0x01a2
            int r10 = com.applovin.impl.a7.a((java.lang.String) r14, (java.lang.String) r10)     // Catch:{ all -> 0x019e }
            if (r10 < 0) goto L_0x019c
            goto L_0x01a2
        L_0x019c:
            r10 = 0
            goto L_0x01a3
        L_0x019e:
            r0 = move-exception
        L_0x019f:
            r7 = r9
            r10 = 0
            goto L_0x01bf
        L_0x01a2:
            r10 = 1
        L_0x01a3:
            java.lang.String r12 = "network_name"
            java.lang.String r7 = com.applovin.impl.sdk.utils.JsonUtils.getString(r7, r12, r9)     // Catch:{ all -> 0x01aa }
            goto L_0x01af
        L_0x01aa:
            r0 = move-exception
            r7 = r9
            goto L_0x01bf
        L_0x01ad:
            r7 = r9
            r10 = 0
        L_0x01af:
            boolean r0 = r0.isBeta()     // Catch:{ all -> 0x01b6 }
            r9 = r7
            r7 = r0
            goto L_0x01dc
        L_0x01b6:
            r0 = move-exception
            goto L_0x01bf
        L_0x01b8:
            r0 = move-exception
            r15 = r5
            goto L_0x019f
        L_0x01bb:
            r0 = move-exception
            r14 = r5
            r15 = r14
            goto L_0x019f
        L_0x01bf:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r9 = "Failed to load adapter for network "
            r12.<init>(r9)
            java.lang.String r9 = r1.p
            r12.append(r9)
            java.lang.String r9 = ". Please check that you have a compatible network SDK integrated. Error: "
            r12.append(r9)
            r12.append(r0)
            java.lang.String r0 = r12.toString()
            com.applovin.impl.sdk.o.h(r4, r0)
            r9 = r7
            r7 = 0
        L_0x01dc:
            java.lang.String r0 = r1.r     // Catch:{ all -> 0x020a }
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ all -> 0x020a }
            java.lang.String r12 = "loadNativeAd"
            java.lang.Class<com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters> r13 = com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters.class
            r17 = r7
            java.lang.Class<android.app.Activity> r7 = android.app.Activity.class
            r18 = r9
            java.lang.Class<com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener> r9 = com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener.class
            java.lang.Class[] r7 = new java.lang.Class[]{r13, r7, r9}     // Catch:{ all -> 0x0204 }
            java.lang.reflect.Method r7 = r0.getMethod(r12, r7)     // Catch:{ all -> 0x0204 }
            java.lang.Class r7 = r7.getDeclaringClass()     // Catch:{ all -> 0x0204 }
            boolean r0 = r7.equals(r0)     // Catch:{ all -> 0x0204 }
            r4 = r0
            r7 = r17
            r0 = r18
            goto L_0x022f
        L_0x0204:
            r0 = move-exception
            goto L_0x020e
        L_0x0206:
            r0 = move-exception
        L_0x0207:
            r18 = r9
            goto L_0x020e
        L_0x020a:
            r0 = move-exception
            r17 = r7
            goto L_0x0207
        L_0x020e:
            r21.O()
            boolean r7 = com.applovin.impl.sdk.o.a()
            if (r7 == 0) goto L_0x0220
            com.applovin.impl.sdk.o r7 = r21.O()
            java.lang.String r9 = "Failed to check if adapter overrides MaxNativeAdAdapter"
            r7.a(r4, r9, r0)
        L_0x0220:
            r7 = r17
            r0 = r18
            r4 = 0
            goto L_0x022f
        L_0x0226:
            r4 = 0
            r1.e = r4
            r14 = r5
            r15 = r14
            r0 = 0
            r4 = 0
            r7 = 0
            r10 = 0
        L_0x022f:
            r1.t = r14
            r1.s = r15
            r1.y = r11
            r1.l = r4
            r1.m = r10
            r1.w = r0
            java.util.List r0 = r1.a(r8, r14, r3)
            r1.A = r0
            java.lang.String r0 = "alternative_network"
            r4 = 0
            org.json.JSONObject r0 = com.applovin.impl.sdk.utils.JsonUtils.getJSONObject((org.json.JSONObject) r2, (java.lang.String) r0, (org.json.JSONObject) r4)
            java.lang.String r0 = com.applovin.impl.sdk.utils.JsonUtils.getString(r0, r6, r5)
            boolean r0 = com.applovin.impl.a7.a((java.lang.String) r0)
            r1.g = r0
            com.applovin.impl.v2$a r0 = r19.a()
            r1.f3553b = r0
            java.lang.String r0 = r1.u
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0264
            if (r7 != 0) goto L_0x0264
            r0 = 1
            goto L_0x0265
        L_0x0264:
            r0 = 0
        L_0x0265:
            r1.f = r0
            android.content.Context r0 = com.applovin.impl.sdk.k.o()
            java.lang.String r2 = r1.p
            java.lang.String r4 = "_"
            int r2 = r2.lastIndexOf(r4)
            r4 = -1
            if (r2 == r4) goto L_0x0282
            java.lang.String r4 = r1.p
            java.lang.String r4 = r4.toLowerCase()
            r5 = 0
            java.lang.String r2 = r4.substring(r5, r2)
            goto L_0x0288
        L_0x0282:
            java.lang.String r2 = r1.p
            java.lang.String r2 = r2.toLowerCase()
        L_0x0288:
            android.content.res.Resources r4 = r0.getResources()
            java.lang.String r5 = "applovin_ic_mediation_"
            java.lang.String r2 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0o(r5, r2)
            java.lang.String r5 = r0.getPackageName()
            java.lang.String r6 = "drawable"
            int r2 = r4.getIdentifier(r2, r6, r5)
            r1.x = r2
            com.applovin.mediation.adapter.MaxAdapter$InitializationStatus r2 = com.applovin.mediation.adapter.MaxAdapter.InitializationStatus.NOT_INITIALIZED
            int r2 = r2.getCode()
            r1.c = r2
            com.applovin.communicator.AppLovinCommunicator r0 = com.applovin.communicator.AppLovinCommunicator.getInstance(r0)
            java.lang.String r2 = "adapter_initialization_status"
            r0.subscribe((com.applovin.communicator.AppLovinCommunicatorSubscriber) r1, (java.lang.String) r2)
            com.applovin.impl.mediation.f r0 = r21.S()
            java.lang.String r2 = r1.r
            java.lang.Integer r0 = r0.a((java.lang.String) r2)
            if (r0 == 0) goto L_0x02c1
            int r0 = r0.intValue()
            r1.c = r0
        L_0x02c1:
            java.lang.String r0 = "amazon_marketplace"
            r2 = 0
            org.json.JSONObject r0 = com.applovin.impl.sdk.utils.JsonUtils.getJSONObject((org.json.JSONObject) r8, (java.lang.String) r0, (org.json.JSONObject) r2)
            if (r0 == 0) goto L_0x0320
            boolean r3 = r1.d
            if (r3 == 0) goto L_0x0320
            r3 = 1
            r1.I = r3
            java.lang.String r3 = "test_mode_app_id"
            java.lang.String r3 = com.applovin.impl.sdk.utils.JsonUtils.getString(r0, r3, r2)
            r1.J = r3
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r3 = "test_mode_slot_ids"
            org.json.JSONObject r0 = com.applovin.impl.sdk.utils.JsonUtils.getJSONObject((org.json.JSONObject) r0, (java.lang.String) r3, (org.json.JSONObject) r2)
            java.util.HashMap r2 = new java.util.HashMap
            int r3 = r0.length()
            r2.<init>(r3)
            java.util.Iterator r3 = r0.keys()
        L_0x02f1:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x031d
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            com.applovin.mediation.MaxAdFormat r5 = com.applovin.mediation.MaxAdFormat.formatFromString(r4)
            r6 = 0
            org.json.JSONObject r4 = com.applovin.impl.sdk.utils.JsonUtils.getJSONObject((org.json.JSONObject) r0, (java.lang.String) r4, (org.json.JSONObject) r6)
            if (r5 == 0) goto L_0x02f1
            if (r4 != 0) goto L_0x030b
            goto L_0x02f1
        L_0x030b:
            java.lang.String r7 = "uuid"
            java.lang.String r7 = com.applovin.impl.sdk.utils.JsonUtils.getString(r4, r7, r6)
            if (r7 != 0) goto L_0x0314
            goto L_0x02f1
        L_0x0314:
            com.applovin.impl.w r6 = new com.applovin.impl.w
            r6.<init>(r7, r4, r5)
            r2.put(r5, r6)
            goto L_0x02f1
        L_0x031d:
            r1.K = r2
            goto L_0x0328
        L_0x0320:
            r2 = 0
            r1.I = r2
            r2 = 0
            r1.J = r2
            r1.K = r2
        L_0x0328:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.v2.<init>(org.json.JSONObject, com.applovin.impl.sdk.k):void");
    }

    private a a() {
        a aVar;
        if (this.d) {
            if (this.e) {
                aVar = a.COMPLETE;
            } else if (this.g) {
                aVar = a.MISSING;
            } else {
                aVar = a.INCOMPLETE_INTEGRATION;
            }
        } else if (this.e) {
            aVar = a.INCOMPLETE_INTEGRATION;
        } else {
            aVar = a.MISSING;
        }
        if (aVar == a.MISSING) {
            return aVar;
        }
        for (c4 c2 : this.z) {
            if (!c2.c()) {
                return a.INVALID_INTEGRATION;
            }
        }
        for (f1 c3 : this.A) {
            if (!c3.c()) {
                return a.INVALID_INTEGRATION;
            }
        }
        if (!this.o || k.F0()) {
            return F() ? a.INCOMPLETE_INTEGRATION : aVar;
        }
        return a.INVALID_INTEGRATION;
    }

    public boolean A() {
        return this.e;
    }

    public boolean B() {
        return this.f;
    }

    public boolean C() {
        return this.h;
    }

    public boolean D() {
        return this.I;
    }

    public boolean E() {
        return this.o;
    }

    public boolean F() {
        if (!this.n || !StringUtils.isValidString(this.s)) {
            return false;
        }
        return !a7.d(this.s).equals(a7.a(this.t, this.s.split("\\.").length));
    }

    public boolean G() {
        return this.d;
    }

    public boolean H() {
        return this.f3553b == a.MISSING && this.k;
    }

    public boolean I() {
        return this.G;
    }

    public boolean J() {
        return this.l;
    }

    public boolean K() {
        return this.m;
    }

    public String b() {
        return this.r;
    }

    public String c() {
        return this.t;
    }

    public Map d() {
        return this.K;
    }

    public String e() {
        return this.J;
    }

    public List f() {
        return this.A;
    }

    public String g() {
        return this.q;
    }

    public String getCommunicatorId() {
        return "MediatedNetwork";
    }

    public int h() {
        return this.x;
    }

    public int i() {
        return this.c;
    }

    public final String j() {
        StringBuilder sb = new StringBuilder("\n---------- ");
        sb.append(this.p);
        sb.append(" ----------\nStatus  - ");
        sb.append(this.f3553b.b());
        sb.append("\nSDK     - ");
        String str = "UNAVAILABLE";
        sb.append((!this.d || TextUtils.isEmpty(this.s)) ? str : this.s);
        sb.append("\nAdapter - ");
        if (this.e && !TextUtils.isEmpty(this.t)) {
            str = this.t;
        }
        sb.append(str);
        for (c4 c4Var : n()) {
            if (!c4Var.c()) {
                sb.append("\n* MISSING ");
                sb.append(c4Var.b());
                sb.append(": ");
                sb.append(c4Var.a());
            }
        }
        for (f1 f1Var : f()) {
            if (!f1Var.c()) {
                sb.append("\n* MISSING ");
                sb.append(f1Var.b());
                sb.append(": ");
                sb.append(f1Var.a());
            }
        }
        return sb.toString();
    }

    public String k() {
        return this.u;
    }

    public List l() {
        return this.C;
    }

    public String m() {
        return this.p;
    }

    public List n() {
        return this.z;
    }

    public final k o() {
        return this.a;
    }

    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        String string = appLovinCommunicatorMessage.getMessageData().getString("adapter_class", "");
        if (this.r.equals(string)) {
            this.c = appLovinCommunicatorMessage.getMessageData().getInt("init_status", 0);
            MaxAdapter a2 = l3.a(string, this.a);
            if (a2 != null) {
                String a3 = l3.a(a2);
                if (!this.s.equals(a3)) {
                    this.s = a3;
                    this.a.u().a(this.s, string);
                }
            }
        }
    }

    public String p() {
        return this.s;
    }

    public a q() {
        return this.f3553b;
    }

    public List r() {
        return this.y;
    }

    public List s() {
        return this.B;
    }

    public n6 t() {
        return this.H;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MediatedNetwork{name=");
        sb.append(this.p);
        sb.append(", displayName=");
        sb.append(this.q);
        sb.append(", sdkAvailable=");
        sb.append(this.d);
        sb.append(", sdkVersion=");
        sb.append(this.s);
        sb.append(", adapterAvailable=");
        sb.append(this.e);
        sb.append(", adapterVersion=");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.t, "}");
    }

    public List u() {
        return this.D;
    }

    public String v() {
        return this.v;
    }

    public String w() {
        return this.w;
    }

    public Map x() {
        return this.E;
    }

    public b y() {
        if (!this.i) {
            return b.NOT_SUPPORTED;
        }
        a aVar = this.f3553b;
        return (aVar == a.COMPLETE || (aVar == a.INCOMPLETE_INTEGRATION && G() && A())) ? !this.a.s0().c() ? b.DISABLED : (!this.j || !(this.c == MaxAdapter.InitializationStatus.INITIALIZED_FAILURE.getCode() || this.c == MaxAdapter.InitializationStatus.INITIALIZING.getCode())) ? b.READY : b.NOT_INITIALIZED : b.INVALID_INTEGRATION;
    }

    public boolean z() {
        return this.F;
    }

    private List a(MaxAdapter maxAdapter, boolean z2) {
        ArrayList arrayList = new ArrayList(5);
        if (maxAdapter instanceof MaxInterstitialAdapter) {
            arrayList.add(MaxAdFormat.INTERSTITIAL);
        }
        if (maxAdapter instanceof MaxAppOpenAdapter) {
            arrayList.add(MaxAdFormat.APP_OPEN);
        }
        if (maxAdapter instanceof MaxRewardedAdapter) {
            arrayList.add(MaxAdFormat.REWARDED);
        }
        if (maxAdapter instanceof MaxAdViewAdapter) {
            arrayList.add(MaxAdFormat.BANNER);
            arrayList.add(MaxAdFormat.LEADER);
            if (z2) {
                arrayList.add(MaxAdFormat.MREC);
            }
        }
        if (maxAdapter instanceof MaxNativeAdAdapter) {
            arrayList.add(MaxAdFormat.NATIVE);
        }
        return arrayList;
    }

    private List a(JSONObject jSONObject, k kVar) {
        ArrayList arrayList = new ArrayList();
        if (this.r.equals("com.applovin.mediation.adapters.AppLovinMediationAdapter")) {
            c4 c4Var = new c4("com.google.android.gms.permission.AD_ID", "Please add\n<uses-permission android:name=\"com.google.android.gms.permission.AD_ID\" />\nto your AndroidManifest.xml", k.o());
            if (c4Var.c()) {
                arrayList.add(c4Var);
            }
        }
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "permissions", new JSONObject());
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            try {
                String next = keys.next();
                arrayList.add(new c4(next, jSONObject2.getString(next), k.o()));
            } catch (JSONException unused) {
            }
        }
        return arrayList;
    }

    private List a(JSONObject jSONObject) {
        return JsonUtils.optList(JsonUtils.getJSONArray(jSONObject, "supported_regions", (JSONArray) null), (List) null);
    }

    private List a(JSONObject jSONObject, String str, k kVar) {
        JSONArray OooO = C3038OoooO.OooO(jSONObject, "dependencies");
        JSONArray OooO2 = C3038OoooO.OooO(jSONObject, "dependencies_v2");
        ArrayList arrayList = new ArrayList(OooO2.length() + OooO.length());
        for (int i2 = 0; i2 < OooO.length(); i2++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(OooO, i2, (JSONObject) null);
            if (jSONObject2 != null) {
                arrayList.add(new f1(jSONObject2, kVar));
            }
        }
        for (int i3 = 0; i3 < OooO2.length(); i3++) {
            JSONObject jSONObject3 = JsonUtils.getJSONObject(OooO2, i3, (JSONObject) null);
            if (jSONObject3 != null && f1.a(str, JsonUtils.getString(jSONObject3, "min_adapter_version", (String) null), JsonUtils.getString(jSONObject3, "max_adapter_version", (String) null))) {
                arrayList.add(new f1(jSONObject3, kVar));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public int compareTo(v2 v2Var) {
        return this.q.compareToIgnoreCase(v2Var.q);
    }
}
