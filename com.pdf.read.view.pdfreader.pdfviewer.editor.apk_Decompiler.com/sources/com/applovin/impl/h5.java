package com.applovin.impl;

import android.net.Uri;
import android.os.SystemClock;
import com.applovin.impl.i4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.network.a;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.google.android.gms.security.ProviderInstaller;
import com.ironsource.d9;
import com.ironsource.ko;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

public class h5 extends w4 {
    private static final AtomicBoolean j = new AtomicBoolean();
    private final int g;
    private final Object h = new Object();
    /* access modifiers changed from: private */
    public b i;

    public interface b {
        void a(JSONObject jSONObject);
    }

    public class c extends w4 {
        public c(k kVar) {
            super("TaskTimeoutFetchBasicSettings", kVar, true);
        }

        public void run() {
            if (h5.this.i != null) {
                if (o.a()) {
                    this.c.b(this.f3570b, "Timing out fetch basic settings...");
                }
                h5.this.a(new JSONObject());
            }
        }
    }

    public h5(int i2, k kVar, b bVar) {
        super("TaskFetchBasicSettings", kVar, true);
        this.g = i2;
        this.i = bVar;
    }

    private HashMap b(String str) {
        return a(str, 0, 0, (JSONObject) null, (String) null);
    }

    private String f() {
        return n0.a((String) this.a.a(l4.o0), "5.0/i", b());
    }

    private String g() {
        return n0.a((String) this.a.a(l4.n0), "5.0/i", b());
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(46:0|1|2|(38:4|(1:6)|10|(1:12)|13|(1:15)|16|(1:18)(1:19)|(1:23)|24|(1:26)|27|(1:29)|30|(1:32)|33|34|(1:36)|37|38|(1:44)|45|(1:50)|51|(1:53)|54|(1:56)|57|(1:59)|60|(1:62)|63|(1:67)|68|(1:70)|71|(3:73|(1:75)|76)|81)|9|10|(0)|13|(0)|16|(0)(0)|21|23|24|(0)|27|(0)|30|(0)|33|34|(0)|37|38|40|42|44|45|48|50|51|(0)|54|(0)|57|(0)|60|(0)|63|65|67|68|(0)|71|(0)|81) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x024d */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x00a1 A[Catch:{ JSONException -> 0x0062 }] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x00ae A[Catch:{ JSONException -> 0x0062 }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0139 A[Catch:{ JSONException -> 0x0062 }] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0144 A[Catch:{ JSONException -> 0x0062 }] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0174 A[Catch:{ JSONException -> 0x0062 }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x01f9 A[Catch:{ JSONException -> 0x0062 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x020c A[Catch:{ JSONException -> 0x0062 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x022e A[Catch:{ all -> 0x024d }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x02e6 A[Catch:{ JSONException -> 0x0062 }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0301 A[Catch:{ JSONException -> 0x0062 }] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x031c A[Catch:{ JSONException -> 0x0062 }] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x033e A[Catch:{ JSONException -> 0x0062 }] */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x037b A[Catch:{ JSONException -> 0x0062 }] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x038a A[Catch:{ JSONException -> 0x0062 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.json.JSONObject e() {
        /*
            r26 = this;
            r1 = r26
            java.lang.String r0 = "video_decoders"
            java.lang.String r2 = "supported_abis"
            java.lang.String r3 = "screen_size_in"
            java.lang.String r4 = "is_tablet"
            java.lang.String r5 = "revision"
            java.lang.String r6 = "model"
            java.lang.String r7 = "hardware"
            java.lang.String r8 = "brand_name"
            java.lang.String r9 = "brand"
            java.lang.String r10 = "locale"
            java.lang.String r11 = "os"
            java.lang.String r12 = "platform"
            java.lang.String r13 = "IABTCF_AddtlConsent"
            java.lang.String r14 = "IABTCF_gdprApplies"
            java.lang.String r15 = "IABTCF_TCString"
            r16 = r0
            java.lang.String r0 = "session_id"
            r17 = r2
            java.lang.String r2 = "target_sdk"
            r18 = r3
            java.lang.String r3 = "tg"
            r19 = r4
            java.lang.String r4 = "debug"
            r20 = r5
            java.lang.String r5 = "app_version"
            r21 = r6
            java.lang.String r6 = "package_name"
            r22 = r7
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
            r23 = r8
            com.applovin.impl.sdk.k r8 = r1.a     // Catch:{ JSONException -> 0x0062 }
            r24 = r9
            com.applovin.impl.l4 r9 = com.applovin.impl.l4.Z4     // Catch:{ JSONException -> 0x0062 }
            java.lang.Object r8 = r8.a((com.applovin.impl.l4) r9)     // Catch:{ JSONException -> 0x0062 }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ JSONException -> 0x0062 }
            boolean r8 = r8.booleanValue()     // Catch:{ JSONException -> 0x0062 }
            if (r8 != 0) goto L_0x0065
            com.applovin.impl.sdk.k r8 = r1.a     // Catch:{ JSONException -> 0x0062 }
            java.lang.Object r8 = r8.a((com.applovin.impl.l4) r9)     // Catch:{ JSONException -> 0x0062 }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ JSONException -> 0x0062 }
            boolean r8 = r8.booleanValue()     // Catch:{ JSONException -> 0x0062 }
            if (r8 == 0) goto L_0x0072
            goto L_0x0065
        L_0x0062:
            r0 = move-exception
            goto L_0x03c3
        L_0x0065:
            java.lang.String r8 = "rid"
            java.util.UUID r9 = java.util.UUID.randomUUID()     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r9 = r9.toString()     // Catch:{ JSONException -> 0x0062 }
            r7.put(r8, r9)     // Catch:{ JSONException -> 0x0062 }
        L_0x0072:
            java.lang.String r8 = "sdk_version"
            java.lang.String r9 = com.applovin.sdk.AppLovinSdk.VERSION     // Catch:{ JSONException -> 0x0062 }
            r7.put(r8, r9)     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r8 = "ad_review_sdk_version"
            java.lang.String r9 = com.applovin.impl.i.b()     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.utils.JsonUtils.putStringIfValid(r7, r8, r9)     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r8 = "init_count"
            int r9 = r1.g     // Catch:{ JSONException -> 0x0062 }
            r7.put(r8, r9)     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r8 = "server_installed_at"
            com.applovin.impl.sdk.k r9 = r1.a     // Catch:{ JSONException -> 0x0062 }
            r25 = r10
            com.applovin.impl.l4 r10 = com.applovin.impl.l4.o     // Catch:{ JSONException -> 0x0062 }
            java.lang.Object r9 = r9.a((com.applovin.impl.l4) r10)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r8, r9)     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.k r8 = r1.a     // Catch:{ JSONException -> 0x0062 }
            boolean r8 = r8.C0()     // Catch:{ JSONException -> 0x0062 }
            r9 = 1
            if (r8 == 0) goto L_0x00a6
            java.lang.String r8 = "first_install"
            r7.put(r8, r9)     // Catch:{ JSONException -> 0x0062 }
        L_0x00a6:
            com.applovin.impl.sdk.k r8 = r1.a     // Catch:{ JSONException -> 0x0062 }
            boolean r8 = r8.z0()     // Catch:{ JSONException -> 0x0062 }
            if (r8 != 0) goto L_0x00b3
            java.lang.String r8 = "first_install_v2"
            r7.put(r8, r9)     // Catch:{ JSONException -> 0x0062 }
        L_0x00b3:
            java.lang.String r8 = "process_name"
            android.content.Context r10 = r26.a()     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r10 = com.applovin.impl.a7.b((android.content.Context) r10)     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.utils.JsonUtils.putStringIfValid(r7, r8, r10)     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r8 = "is_main_process"
            android.content.Context r10 = r26.a()     // Catch:{ JSONException -> 0x0062 }
            java.lang.Boolean r10 = com.applovin.impl.a7.g((android.content.Context) r10)     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.utils.JsonUtils.putBooleanIfValid(r7, r8, r10)     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r8 = "plugin_version"
            com.applovin.impl.sdk.k r10 = r1.a     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.l4 r9 = com.applovin.impl.l4.B3     // Catch:{ JSONException -> 0x0062 }
            java.lang.Object r9 = r10.a((com.applovin.impl.l4) r9)     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.utils.JsonUtils.putStringIfValid(r7, r8, r9)     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r8 = "mediation_provider"
            com.applovin.impl.sdk.k r9 = r1.a     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r9 = r9.V()     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.utils.JsonUtils.putStringIfValid(r7, r8, r9)     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r8 = "mediation_provider_v2"
            com.applovin.impl.sdk.k r9 = r1.a     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r9 = r9.D()     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.utils.JsonUtils.putStringIfValid(r7, r8, r9)     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r8 = "installed_mediation_adapters"
            com.applovin.impl.sdk.k r9 = r1.a     // Catch:{ JSONException -> 0x0062 }
            org.json.JSONArray r9 = com.applovin.impl.l3.b((com.applovin.impl.sdk.k) r9)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r8, r9)     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.k r8 = r1.a     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.l r8 = r8.B()     // Catch:{ JSONException -> 0x0062 }
            java.util.Map r8 = r8.D()     // Catch:{ JSONException -> 0x0062 }
            java.lang.Object r9 = r8.get(r6)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r6, r9)     // Catch:{ JSONException -> 0x0062 }
            java.lang.Object r6 = r8.get(r5)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r5, r6)     // Catch:{ JSONException -> 0x0062 }
            java.lang.Object r5 = r8.get(r4)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r4, r5)     // Catch:{ JSONException -> 0x0062 }
            java.lang.Object r4 = r8.get(r3)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r3, r4)     // Catch:{ JSONException -> 0x0062 }
            java.lang.Object r3 = r8.get(r2)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r2, r3)     // Catch:{ JSONException -> 0x0062 }
            java.lang.Object r2 = r8.get(r0)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r0, r2)     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.k r0 = r1.a     // Catch:{ JSONException -> 0x0062 }
            com.applovin.sdk.AppLovinSdkInitializationConfiguration r0 = r0.K()     // Catch:{ JSONException -> 0x0062 }
            if (r0 == 0) goto L_0x0144
            com.applovin.impl.sdk.k r0 = r1.a     // Catch:{ JSONException -> 0x0062 }
            com.applovin.sdk.AppLovinSdkInitializationConfiguration r0 = r0.K()     // Catch:{ JSONException -> 0x0062 }
            java.util.List r0 = r0.getAdUnitIds()     // Catch:{ JSONException -> 0x0062 }
            goto L_0x0145
        L_0x0144:
            r0 = 0
        L_0x0145:
            if (r0 == 0) goto L_0x015e
            int r2 = r0.size()     // Catch:{ JSONException -> 0x0062 }
            if (r2 <= 0) goto L_0x015e
            java.util.List r0 = com.applovin.impl.sdk.utils.CollectionUtils.removeTrimmedEmptyStrings(r0)     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r2 = "ad_unit_ids"
            int r3 = r0.size()     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r0 = com.applovin.impl.sdk.utils.CollectionUtils.implode(r0, r3)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r2, r0)     // Catch:{ JSONException -> 0x0062 }
        L_0x015e:
            java.lang.Object r0 = r8.get(r15)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r15, r0)     // Catch:{ JSONException -> 0x0062 }
            java.lang.Object r0 = r8.get(r14)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r14, r0)     // Catch:{ JSONException -> 0x0062 }
            java.lang.Object r0 = r8.get(r13)     // Catch:{ JSONException -> 0x0062 }
            boolean r2 = r0 instanceof java.lang.String     // Catch:{ JSONException -> 0x0062 }
            if (r2 == 0) goto L_0x0179
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.utils.JsonUtils.putStringIfValid(r7, r13, r0)     // Catch:{ JSONException -> 0x0062 }
        L_0x0179:
            java.lang.String r0 = "consent_flow_info"
            com.applovin.impl.sdk.k r2 = r1.a     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.p0 r2 = r2.y()     // Catch:{ JSONException -> 0x0062 }
            org.json.JSONObject r2 = r2.b()     // Catch:{ JSONException -> 0x0062 }
            r7.put(r0, r2)     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.k r0 = r1.a     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.l r0 = r0.B()     // Catch:{ JSONException -> 0x0062 }
            java.util.Map r0 = r0.L()     // Catch:{ JSONException -> 0x0062 }
            java.lang.Object r2 = r0.get(r12)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r12, r2)     // Catch:{ JSONException -> 0x0062 }
            java.lang.Object r2 = r0.get(r11)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r11, r2)     // Catch:{ JSONException -> 0x0062 }
            r2 = r25
            java.lang.Object r3 = r0.get(r2)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r2, r3)     // Catch:{ JSONException -> 0x0062 }
            r2 = r24
            java.lang.Object r3 = r0.get(r2)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r2, r3)     // Catch:{ JSONException -> 0x0062 }
            r2 = r23
            java.lang.Object r3 = r0.get(r2)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r2, r3)     // Catch:{ JSONException -> 0x0062 }
            r2 = r22
            java.lang.Object r3 = r0.get(r2)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r2, r3)     // Catch:{ JSONException -> 0x0062 }
            r2 = r21
            java.lang.Object r3 = r0.get(r2)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r2, r3)     // Catch:{ JSONException -> 0x0062 }
            r2 = r20
            java.lang.Object r3 = r0.get(r2)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r2, r3)     // Catch:{ JSONException -> 0x0062 }
            r2 = r19
            java.lang.Object r3 = r0.get(r2)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r2, r3)     // Catch:{ JSONException -> 0x0062 }
            r2 = r18
            java.lang.Object r3 = r0.get(r2)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r2, r3)     // Catch:{ JSONException -> 0x0062 }
            r2 = r17
            java.lang.Object r3 = r0.get(r2)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r2, r3)     // Catch:{ JSONException -> 0x0062 }
            r2 = r16
            java.lang.Object r0 = r0.get(r2)     // Catch:{ JSONException -> 0x0062 }
            if (r0 == 0) goto L_0x01fc
            r7.put(r2, r0)     // Catch:{ JSONException -> 0x0062 }
        L_0x01fc:
            com.applovin.impl.sdk.k r0 = r1.a     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.l4 r2 = com.applovin.impl.l4.M3     // Catch:{ JSONException -> 0x0062 }
            java.lang.Object r0 = r0.a((com.applovin.impl.l4) r2)     // Catch:{ JSONException -> 0x0062 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ JSONException -> 0x0062 }
            boolean r0 = r0.booleanValue()     // Catch:{ JSONException -> 0x0062 }
            if (r0 == 0) goto L_0x021b
            java.lang.String r0 = "mtl"
            com.applovin.impl.sdk.k r2 = r1.a     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.SessionTracker r2 = r2.m0()     // Catch:{ JSONException -> 0x0062 }
            int r2 = r2.getLastTrimMemoryLevel()     // Catch:{ JSONException -> 0x0062 }
            r7.put(r0, r2)     // Catch:{ JSONException -> 0x0062 }
        L_0x021b:
            android.content.Context r0 = com.applovin.impl.sdk.k.o()     // Catch:{ all -> 0x024d }
            java.lang.String r2 = "activity"
            java.lang.Object r0 = r0.getSystemService(r2)     // Catch:{ all -> 0x024d }
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0     // Catch:{ all -> 0x024d }
            android.app.ActivityManager$MemoryInfo r2 = new android.app.ActivityManager$MemoryInfo     // Catch:{ all -> 0x024d }
            r2.<init>()     // Catch:{ all -> 0x024d }
            if (r0 == 0) goto L_0x024d
            r0.getMemoryInfo(r2)     // Catch:{ all -> 0x024d }
            java.lang.String r0 = "fm"
            long r3 = r2.availMem     // Catch:{ all -> 0x024d }
            r7.put(r0, r3)     // Catch:{ all -> 0x024d }
            java.lang.String r0 = "tm"
            long r3 = r2.totalMem     // Catch:{ all -> 0x024d }
            r7.put(r0, r3)     // Catch:{ all -> 0x024d }
            java.lang.String r0 = "lmt"
            long r3 = r2.threshold     // Catch:{ all -> 0x024d }
            r7.put(r0, r3)     // Catch:{ all -> 0x024d }
            java.lang.String r0 = "lm"
            boolean r2 = r2.lowMemory     // Catch:{ all -> 0x024d }
            r7.put(r0, r2)     // Catch:{ all -> 0x024d }
        L_0x024d:
            com.applovin.impl.sdk.k r0 = r1.a     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.l r0 = r0.B()     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.u$a r0 = r0.f()     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r2 = "dnt"
            boolean r3 = r0.c()     // Catch:{ JSONException -> 0x0062 }
            r7.put(r2, r3)     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r2 = "dnt_code"
            com.applovin.impl.u$a$a r3 = r0.b()     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r3 = r3.b()     // Catch:{ JSONException -> 0x0062 }
            r7.put(r2, r3)     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.l0$a r2 = com.applovin.impl.l0.c()     // Catch:{ JSONException -> 0x0062 }
            android.content.Context r3 = r26.a()     // Catch:{ JSONException -> 0x0062 }
            java.lang.Boolean r2 = r2.b(r3)     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.k r3 = r1.a     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.l4 r4 = com.applovin.impl.l4.w3     // Catch:{ JSONException -> 0x0062 }
            java.lang.Object r3 = r3.a((com.applovin.impl.l4) r4)     // Catch:{ JSONException -> 0x0062 }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ JSONException -> 0x0062 }
            boolean r3 = r3.booleanValue()     // Catch:{ JSONException -> 0x0062 }
            if (r3 == 0) goto L_0x02a4
            java.lang.String r3 = r0.a()     // Catch:{ JSONException -> 0x0062 }
            boolean r3 = com.applovin.impl.sdk.utils.StringUtils.isValidString(r3)     // Catch:{ JSONException -> 0x0062 }
            if (r3 == 0) goto L_0x02a4
            java.lang.Boolean r3 = java.lang.Boolean.TRUE     // Catch:{ JSONException -> 0x0062 }
            boolean r3 = r3.equals(r2)     // Catch:{ JSONException -> 0x0062 }
            if (r3 != 0) goto L_0x02a4
            java.lang.String r3 = "idfa"
            java.lang.String r0 = r0.a()     // Catch:{ JSONException -> 0x0062 }
            r7.put(r3, r0)     // Catch:{ JSONException -> 0x0062 }
        L_0x02a4:
            com.applovin.impl.sdk.k r0 = r1.a     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.l r0 = r0.B()     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.l$b r0 = r0.E()     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.k r3 = r1.a     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.l4 r4 = com.applovin.impl.l4.p3     // Catch:{ JSONException -> 0x0062 }
            java.lang.Object r3 = r3.a((com.applovin.impl.l4) r4)     // Catch:{ JSONException -> 0x0062 }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ JSONException -> 0x0062 }
            boolean r3 = r3.booleanValue()     // Catch:{ JSONException -> 0x0062 }
            if (r3 == 0) goto L_0x02d6
            if (r0 == 0) goto L_0x02d6
            java.lang.Boolean r3 = java.lang.Boolean.TRUE     // Catch:{ JSONException -> 0x0062 }
            boolean r2 = r3.equals(r2)     // Catch:{ JSONException -> 0x0062 }
            if (r2 != 0) goto L_0x02d6
            java.lang.String r2 = "idfv"
            java.lang.String r3 = r0.a     // Catch:{ JSONException -> 0x0062 }
            r7.put(r2, r3)     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r2 = "idfv_scope"
            int r0 = r0.f3511b     // Catch:{ JSONException -> 0x0062 }
            r7.put(r2, r0)     // Catch:{ JSONException -> 0x0062 }
        L_0x02d6:
            com.applovin.impl.sdk.k r0 = r1.a     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.l4 r2 = com.applovin.impl.l4.s3     // Catch:{ JSONException -> 0x0062 }
            java.lang.Object r0 = r0.a((com.applovin.impl.l4) r2)     // Catch:{ JSONException -> 0x0062 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ JSONException -> 0x0062 }
            boolean r0 = r0.booleanValue()     // Catch:{ JSONException -> 0x0062 }
            if (r0 == 0) goto L_0x02f1
            java.lang.String r0 = "compass_random_token"
            com.applovin.impl.sdk.k r2 = r1.a     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r2 = r2.v()     // Catch:{ JSONException -> 0x0062 }
            r7.put(r0, r2)     // Catch:{ JSONException -> 0x0062 }
        L_0x02f1:
            com.applovin.impl.sdk.k r0 = r1.a     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.l4 r2 = com.applovin.impl.l4.u3     // Catch:{ JSONException -> 0x0062 }
            java.lang.Object r0 = r0.a((com.applovin.impl.l4) r2)     // Catch:{ JSONException -> 0x0062 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ JSONException -> 0x0062 }
            boolean r0 = r0.booleanValue()     // Catch:{ JSONException -> 0x0062 }
            if (r0 == 0) goto L_0x030c
            java.lang.String r0 = "applovin_random_token"
            com.applovin.impl.sdk.k r2 = r1.a     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r2 = r2.h0()     // Catch:{ JSONException -> 0x0062 }
            r7.put(r0, r2)     // Catch:{ JSONException -> 0x0062 }
        L_0x030c:
            com.applovin.impl.sdk.k r0 = r1.a     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.l4 r2 = com.applovin.impl.l4.y3     // Catch:{ JSONException -> 0x0062 }
            java.lang.Object r0 = r0.a((com.applovin.impl.l4) r2)     // Catch:{ JSONException -> 0x0062 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ JSONException -> 0x0062 }
            boolean r0 = r0.booleanValue()     // Catch:{ JSONException -> 0x0062 }
            if (r0 == 0) goto L_0x0327
            java.lang.String r0 = "art"
            com.applovin.impl.sdk.k r2 = r1.a     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r2 = r2.s()     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.utils.JsonUtils.putStringIfValid(r7, r0, r2)     // Catch:{ JSONException -> 0x0062 }
        L_0x0327:
            java.lang.String r0 = "eventid"
            com.applovin.impl.sdk.k r2 = r1.a     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r2 = r2.F()     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.utils.JsonUtils.putStringIfValid(r7, r0, r2)     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.k r0 = r1.a     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.s6 r0 = r0.s0()     // Catch:{ JSONException -> 0x0062 }
            boolean r0 = r0.c()     // Catch:{ JSONException -> 0x0062 }
            if (r0 == 0) goto L_0x0344
            java.lang.String r0 = "test_mode"
            r2 = 1
            r7.put(r0, r2)     // Catch:{ JSONException -> 0x0062 }
        L_0x0344:
            com.applovin.impl.sdk.k r0 = r1.a     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.s6 r0 = r0.s0()     // Catch:{ JSONException -> 0x0062 }
            java.util.List r0 = r0.b()     // Catch:{ JSONException -> 0x0062 }
            if (r0 == 0) goto L_0x035b
            boolean r2 = r0.isEmpty()     // Catch:{ JSONException -> 0x0062 }
            if (r2 != 0) goto L_0x035b
            java.lang.String r2 = "test_mode_networks"
            r7.put(r2, r0)     // Catch:{ JSONException -> 0x0062 }
        L_0x035b:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.k r2 = r1.a     // Catch:{ JSONException -> 0x0062 }
            com.applovin.sdk.AppLovinSdkSettings r2 = r2.n0()     // Catch:{ JSONException -> 0x0062 }
            java.util.Map r2 = r2.getExtraParameters()     // Catch:{ JSONException -> 0x0062 }
            r0.<init>(r2)     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r2 = "sdk_extra_parameters"
            r7.put(r2, r0)     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.k r0 = r1.a     // Catch:{ JSONException -> 0x0062 }
            java.util.Map r0 = r0.k0()     // Catch:{ JSONException -> 0x0062 }
            boolean r2 = com.applovin.impl.sdk.utils.CollectionUtils.isEmpty(r0)     // Catch:{ JSONException -> 0x0062 }
            if (r2 != 0) goto L_0x0385
            java.lang.String r2 = "segments"
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0062 }
            r3.<init>(r0)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r2, r3)     // Catch:{ JSONException -> 0x0062 }
        L_0x0385:
            int r0 = r1.g     // Catch:{ JSONException -> 0x0062 }
            r2 = 1
            if (r0 <= r2) goto L_0x03df
            com.applovin.impl.sdk.k r0 = r1.a     // Catch:{ JSONException -> 0x0062 }
            com.applovin.impl.sdk.array.ArrayService r0 = r0.p()     // Catch:{ JSONException -> 0x0062 }
            java.lang.Boolean r2 = r0.getIsDirectDownloadEnabled()     // Catch:{ JSONException -> 0x0062 }
            if (r2 == 0) goto L_0x039f
            java.lang.String r2 = "ah_dd_enabled"
            java.lang.Boolean r3 = r0.getIsDirectDownloadEnabled()     // Catch:{ JSONException -> 0x0062 }
            r7.put(r2, r3)     // Catch:{ JSONException -> 0x0062 }
        L_0x039f:
            java.lang.String r2 = "ah_sdk_version_code"
            long r3 = r0.getAppHubVersionCode()     // Catch:{ JSONException -> 0x0062 }
            r7.put(r2, r3)     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r2 = "ah_random_user_token"
            java.lang.String r3 = r0.getRandomUserToken()     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r3 = com.applovin.impl.sdk.utils.StringUtils.emptyIfNull(r3)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r2, r3)     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r2 = "ah_sdk_package_name"
            java.lang.String r0 = r0.getAppHubPackageName()     // Catch:{ JSONException -> 0x0062 }
            java.lang.String r0 = com.applovin.impl.sdk.utils.StringUtils.emptyIfNull(r0)     // Catch:{ JSONException -> 0x0062 }
            r7.put(r2, r0)     // Catch:{ JSONException -> 0x0062 }
            goto L_0x03df
        L_0x03c3:
            boolean r2 = com.applovin.impl.sdk.o.a()
            if (r2 == 0) goto L_0x03d2
            com.applovin.impl.sdk.o r2 = r1.c
            java.lang.String r3 = r1.f3570b
            java.lang.String r4 = "Failed to create JSON body"
            r2.a(r3, r4, r0)
        L_0x03d2:
            com.applovin.impl.sdk.k r2 = r1.a
            com.applovin.impl.m1 r2 = r2.E()
            java.lang.String r3 = r1.f3570b
            java.lang.String r4 = "createJSONBody"
            r2.a((java.lang.String) r3, (java.lang.String) r4, (java.lang.Throwable) r0)
        L_0x03df:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.h5.e():org.json.JSONObject");
    }

    public Map h() {
        HashMap hashMap = new HashMap();
        if (!((Boolean) this.a.a(l4.a5)).booleanValue() && !((Boolean) this.a.a(l4.Z4)).booleanValue()) {
            hashMap.put("rid", UUID.randomUUID().toString());
        }
        if (!((Boolean) this.a.a(l4.L4)).booleanValue()) {
            hashMap.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.a.i0());
        }
        CollectionUtils.putStringIfValid("connectEventKey", this.a.r(), hashMap);
        Boolean b2 = l0.b().b(a());
        if (b2 != null) {
            hashMap.put("huc", b2.toString());
        }
        Boolean b3 = l0.c().b(a());
        if (b3 != null) {
            hashMap.put("aru", b3.toString());
        }
        Boolean b4 = l0.a().b(a());
        if (b4 != null) {
            hashMap.put("dns", b4.toString());
        }
        return hashMap;
    }

    public void run() {
        if (!k0.i() && j.compareAndSet(false, true)) {
            try {
                ProviderInstaller.installIfNeeded(k.o());
            } catch (Throwable th) {
                if (o.a()) {
                    this.c.a(this.f3570b, "Cannot update security provider", th);
                }
            }
        }
        this.a.v0().d(y1.f, (Map) b(g()));
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Map h2 = h();
        a.C0020a b2 = com.applovin.impl.sdk.network.a.a(this.a).b(g()).a(f()).b(h2).a(e()).b(((Boolean) this.a.a(l4.l5)).booleanValue()).c(ko.f4878b).a((Object) new JSONObject()).a(((Integer) this.a.a(l4.U2)).intValue()).b(((Integer) this.a.a(l4.X2)).intValue());
        k kVar = this.a;
        l4 l4Var = l4.T2;
        com.applovin.impl.sdk.network.a a2 = b2.c(((Integer) kVar.a(l4Var)).intValue()).e(((Boolean) this.a.a(l4.g3)).booleanValue()).a(i4.a.a(((Integer) this.a.a(l4.Q4)).intValue())).f(true).a();
        this.a.q0().a((w4) new c(this.a), r5.b.TIMEOUT, ((long) ((Integer) this.a.a(l4Var)).intValue()) + 250);
        a aVar = new a(a2, this.a, d(), elapsedRealtime);
        aVar.c(l4.n0);
        aVar.b(l4.o0);
        this.a.q0().a((w4) aVar);
    }

    public class a extends z5 {
        final /* synthetic */ long m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(com.applovin.impl.sdk.network.a aVar, k kVar, boolean z, long j) {
            super(aVar, kVar, z);
            this.m = j;
        }

        public void a(String str, JSONObject jSONObject, int i) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.m;
            h5.this.a(jSONObject);
            this.a.v0().d(y1.g, (Map) h5.this.a(str, elapsedRealtime, i, jSONObject, (String) null));
        }

        public void a(String str, int i, String str2, JSONObject jSONObject) {
            JSONObject jSONObject2;
            if (o.a()) {
                o oVar = this.c;
                String str3 = this.f3570b;
                oVar.b(str3, "Unable to fetch basic SDK settings: server returned " + i);
            }
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.m;
            if (jSONObject != null) {
                jSONObject2 = jSONObject;
            } else {
                jSONObject2 = new JSONObject();
            }
            h5.this.a(jSONObject2);
            this.a.v0().d(y1.h, (Map) h5.this.a(str, elapsedRealtime, i, jSONObject, str2));
        }
    }

    /* access modifiers changed from: private */
    public HashMap a(String str, long j2, int i2, JSONObject jSONObject, String str2) {
        Uri build = Uri.parse(str).buildUpon().clearQuery().build();
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putString(jSONObject2, d9.i.D, build.getHost());
        if (jSONObject != null) {
            JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "signal_providers", (JSONArray) null);
            JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "auto_init_adapters", (JSONArray) null);
            if (jSONArray != null) {
                JsonUtils.putInt(jSONObject2, "signal_provider_count", jSONArray.length());
            }
            if (jSONArray2 != null) {
                JsonUtils.putInt(jSONObject2, "auto_init_adapter_count", jSONArray2.length());
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put("attempt_number", Integer.toString(this.g));
        hashMap.put("error_message", str2);
        hashMap.put("url", build.toString());
        hashMap.put("details", jSONObject2.toString());
        hashMap.put("duration_ms", Long.toString(j2));
        hashMap.put("code", Integer.toString(i2));
        return hashMap;
    }

    /* access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        b bVar;
        synchronized (this.h) {
            bVar = this.i;
            this.i = null;
        }
        if (bVar != null) {
            bVar.a(jSONObject);
        }
    }
}
