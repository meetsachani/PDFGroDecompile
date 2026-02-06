package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.environment.StringUtils;
import com.ironsource.jg;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.u8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class qt {
    protected static final boolean A = false;
    protected static final String A0 = "waitUntilAllProvidersFinishInit";
    protected static final String A1 = "providerNetworkKey";
    protected static final int B = 60;
    protected static final String B0 = "sharedManagersThread";
    protected static final String B1 = "spId";
    protected static final int C = 10000;
    protected static final String C0 = "parallelLoad";
    protected static final String C1 = "mpis";
    protected static final int D = 10000;
    protected static final String D0 = "bidderExclusive";
    protected static final String D1 = "auction";
    protected static final int E = -1;
    protected static final String E0 = "adapterTimeOutInSeconds";
    protected static final String E1 = "auctionData";
    protected static final int F = 5000;
    protected static final String F0 = "atim";
    protected static final String F1 = "auctioneerURL";
    protected static final int G = 3;
    protected static final String G0 = "bannerInterval";
    protected static final String G1 = "extAuctioneerURL";
    protected static final int H = 3;
    protected static final String H0 = "isOneFlow";
    protected static final String H1 = "objectPerWaterfall";
    protected static final int I = 3;
    protected static final String I0 = "expiredDurationInMinutes";
    protected static final String I1 = "minTimeBeforeFirstAuction";
    protected static final int J = 0;
    protected static final String J0 = "server";
    protected static final String J1 = "timeToWaitBeforeAuction";
    protected static final int K = 2;
    protected static final String K0 = "publisher";
    protected static final String K1 = "timeToWaitBeforeLoad";
    protected static final int L = 15;
    protected static final String L0 = "console";
    protected static final String L1 = "auctionRetryInterval";
    protected static final long M = 10000;
    protected static final String M0 = "sendUltraEvents";
    protected static final String M1 = "isLoadWhileShow";
    protected static final long N = 3000;
    protected static final String N0 = "sendEventsToggle";
    protected static final String N1 = "auctionTrials";
    protected static final boolean O = false;
    protected static final String O0 = "eventsCompression";
    protected static final String O1 = "auctionTimeout";
    protected static final boolean P = false;
    protected static final String P0 = "eventsCompressionLevel";
    protected static final String P1 = "auctionSavedHistory";
    protected static final int Q = 30000;
    protected static final String Q0 = "serverEventsURL";
    protected static final String Q1 = "disableLoadWhileShowSupportFor";
    protected static final int R = -1;
    protected static final String R0 = "serverEventsType";
    protected static final String R1 = "tokenPerAdapter";
    protected static final int S = 5000;
    protected static final String S0 = "backupThreshold";
    protected static final String S1 = "enableAuctionFallback";
    protected static final int T = 1;
    protected static final String T0 = "maxNumberOfEvents";
    protected static final String T1 = "timeToDeleteOldWaterfallAfterAuction";
    protected static final boolean U = false;
    protected static final String U0 = "maxEventsPerBatch";
    protected static final String U1 = "compressAuctionRequest";
    protected static final int V = 15000;
    protected static final String V0 = "optOut";
    protected static final String V1 = "compressAuctionResponse";
    protected static final int W = 15000;
    protected static final String W0 = "optIn";
    protected static final String W1 = "encryptionVersion";
    protected static final String X = "providerOrder";
    protected static final String X0 = "triggerEvents";
    protected static final String X1 = "shouldSendBannerBURLFromImpression";
    protected static final String Y = "providerSettings";
    protected static final String Y0 = "nonConnectivityEvents";
    protected static final String Y1 = "impressionTimeout";
    protected static final String Z = "configurations";
    protected static final String Z0 = "shouldSendPublisherLogsOnUIThread";
    protected static final String Z1 = "optInKeys";
    protected static final String a0 = "genericParams";
    protected static final String a1 = "pixel";
    protected static final String a2 = "tokenGenericParams";
    protected static final String b0 = "adUnits";
    protected static final String b1 = "pixelEventsUrl";
    protected static final String b2 = "compressToken";
    protected static final String c0 = "providerLoadName";
    protected static final String c1 = "pixelEventsEnabled";
    protected static final String c2 = "compressExternalToken";
    protected static final String d0 = "application";
    protected static final String d1 = "placements";
    protected static final String d2 = "instanceType";
    protected static final String e0 = "rewardedVideo";
    protected static final String e1 = "placementId";
    protected static final String e2 = "maxAdsPerSession";
    protected static final String f0 = "interstitial";
    protected static final String f1 = "placementName";
    protected static final String f2 = "reward";
    protected static final String g0 = "banner";
    protected static final String g1 = "delivery";
    protected static final String g2 = "name";
    protected static final String h0 = "nativeAd";
    protected static final String h1 = "isDefault";
    protected static final String h2 = "amount";
    protected static final String i0 = "integration";
    protected static final String i1 = "capping";
    protected static final String i2 = "bannerRefreshRate";
    protected static final String j0 = "loggers";
    protected static final String j1 = "pacing";
    protected static final String j2 = "protocolVersion";
    protected static final String k0 = "segment";
    protected static final String k1 = "enabled";
    protected static final String k2 = "adFormats";
    public static final String l = "appKey";
    protected static final String l0 = "events";
    protected static final String l1 = "maxImpressions";
    protected static final String l2 = "adUnits";
    public static final String m = "userId";
    protected static final String m0 = "crashReporter";
    protected static final String m1 = "numOfSeconds";
    protected static final String m2 = "rewarded";
    public static final String n = "response";
    protected static final String n0 = "token";
    protected static final String n1 = "unit";
    protected static final String o = "error";
    protected static final String o0 = "external";
    protected static final String o1 = "virtualItemName";
    protected static final int p = 3;
    protected static final String p0 = "mediationTypes";
    protected static final String p1 = "virtualItemCount";
    protected static final boolean q = false;
    protected static final String q0 = "providerDefaultInstance";
    protected static final String q1 = "uuidEnabled";
    protected static final boolean r = true;
    protected static final String r0 = "testSuite";
    protected static final String r1 = "abt";
    protected static final boolean s = true;
    protected static final String s0 = "controllerUrl";
    protected static final String s1 = "delayLoadFailure";
    protected static final int t = 2;
    protected static final String t0 = "AdQuality";
    protected static final String t1 = "keysToInclude";
    protected static final int u = 2;
    protected static final String u0 = "initMode";
    protected static final String u1 = "reporterURL";
    protected static final int v = 1;
    protected static final String v0 = "adq_init_blob";
    protected static final String v1 = "reporterKeyword";
    protected static final int w = 1;
    protected static final String w0 = "settings";
    protected static final String w1 = "includeANR";
    protected static final boolean x = true;
    protected static final String x0 = "collectBiddingDataTimeout";
    protected static final String x1 = "timeout";
    protected static final boolean y = false;
    protected static final String y0 = "providers";
    protected static final String y1 = "setIgnoreDebugger";
    protected static final boolean z = false;
    protected static final String z0 = "parallelInit";
    protected static final String z1 = "adSourceName";
    private cr a;

    /* renamed from: b  reason: collision with root package name */
    private er f5089b;
    private u8 c;
    private String d;
    private String e;
    private JSONObject f;
    private Context g;
    private a h = a.NOT_SET;
    private jg.a i;
    private boolean j = false;
    private nc k;

    public enum a {
        NOT_SET("0"),
        CACHE("1"),
        SERVER("2");
        
        private final String a;

        private a(String str) {
            this.a = str;
        }

        public String a() {
            return this.a;
        }
    }

    public qt(Context context, String str, String str2, String str3) {
        this.g = context;
        this.i = on.O().m();
        try {
            this.f = TextUtils.isEmpty(str3) ? new JSONObject() : new JSONObject(str3);
            this.j = n();
            s();
            q();
            r();
            this.d = TextUtils.isEmpty(str) ? "" : str;
            this.e = TextUtils.isEmpty(str2) ? "" : str2;
            b(this.f);
        } catch (JSONException e3) {
            q9.d().a((Throwable) e3);
            IronLog.INTERNAL.error(e3.toString());
            a();
        }
    }

    private int a(JSONObject jSONObject, JSONObject jSONObject2, String str, int i3) {
        int i4 = 0;
        if (jSONObject.has(str)) {
            i4 = jSONObject.optInt(str, 0);
        } else if (jSONObject2.has(str)) {
            i4 = jSONObject2.optInt(str, 0);
        }
        return i4 == 0 ? i3 : i4;
    }

    @NotNull
    public static jw b(@Nullable qt qtVar) {
        return (qtVar == null || !qtVar.p()) ? jw.a() : qtVar.c().b().k();
    }

    private com.ironsource.mediationsdk.adquality.a c(JSONObject jSONObject) {
        com.ironsource.mediationsdk.adquality.a aVar = new com.ironsource.mediationsdk.adquality.a();
        JSONObject c3 = c(jSONObject, "AdQuality");
        if (c3 != null) {
            aVar.a(c3.optInt("initMode", 0));
            new hk().b(c3.optString("adq_init_blob"));
        }
        return aVar;
    }

    private Context d() {
        return this.g;
    }

    private InterstitialPlacement e(JSONObject jSONObject) {
        if (jSONObject != null) {
            int optInt = jSONObject.optInt("placementId", -1);
            String optString = jSONObject.optString("placementName", "");
            boolean optBoolean = jSONObject.optBoolean(h1, false);
            nq a3 = a(jSONObject);
            if (optInt >= 0 && !TextUtils.isEmpty(optString)) {
                InterstitialPlacement interstitialPlacement = new InterstitialPlacement(optInt, optString, optBoolean, a3);
                if (a3 == null) {
                    return interstitialPlacement;
                }
                this.i.c(this.g, interstitialPlacement, IronSource.AD_UNIT.INTERSTITIAL);
                return interstitialPlacement;
            }
        }
        return null;
    }

    private eo f(JSONObject jSONObject) {
        if (jSONObject != null) {
            int optInt = jSONObject.optInt("placementId", -1);
            String optString = jSONObject.optString("placementName", "");
            boolean optBoolean = jSONObject.optBoolean(h1, false);
            nq a3 = a(jSONObject);
            if (optInt >= 0 && !TextUtils.isEmpty(optString)) {
                eo eoVar = new eo(optInt, optString, optBoolean, a3);
                if (a3 == null) {
                    return eoVar;
                }
                this.i.c(this.g, eoVar, IronSource.AD_UNIT.NATIVE_AD);
                return eoVar;
            }
        }
        return null;
    }

    private Placement g(JSONObject jSONObject) {
        if (jSONObject != null) {
            int optInt = jSONObject.optInt("placementId", -1);
            String optString = jSONObject.optString("placementName", "");
            boolean optBoolean = jSONObject.optBoolean(h1, false);
            String optString2 = jSONObject.optString("virtualItemName", "");
            int optInt2 = jSONObject.optInt("virtualItemCount", -1);
            nq a3 = a(jSONObject);
            if (optInt >= 0 && !TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2) && optInt2 > 0) {
                Placement placement = new Placement(optInt, optString, optBoolean, optString2, optInt2, a3);
                if (a3 == null) {
                    return placement;
                }
                this.i.c(this.g, placement, IronSource.AD_UNIT.REWARDED_VIDEO);
                return placement;
            }
        }
        return null;
    }

    private String l() {
        return this.j ? "rewarded" : "rewardedVideo";
    }

    private boolean m() {
        JSONObject c3;
        JSONArray optJSONArray;
        JSONObject c4 = c(this.f, "providerOrder");
        JSONArray names = c4.names();
        if (names == null) {
            return true;
        }
        JSONObject c5 = c(c(this.f, "configurations"), b());
        for (int i3 = 0; i3 < names.length(); i3++) {
            String optString = names.optString(i3);
            JSONArray optJSONArray2 = c4.optJSONArray(optString);
            if (optJSONArray2 != null && optJSONArray2.length() != 0 && (c3 = c(c5, optString)) != null && ((optJSONArray = c3.optJSONArray("placements")) == null || optJSONArray.length() == 0)) {
                return false;
            }
        }
        return true;
    }

    private boolean n() {
        int i3;
        try {
            i3 = this.f.optInt(j2, 0);
        } catch (Exception e3) {
            q9.d().a((Throwable) e3);
            IronLog.INTERNAL.error(e3.toString());
            i3 = 0;
        }
        return i3 == 1;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x0857: MOVE  (r1v24 java.lang.String) = (r104v0 java.lang.String)
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x068c A[Catch:{ Exception -> 0x0228 }] */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x069f A[Catch:{ Exception -> 0x0228 }] */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x06d8 A[Catch:{ Exception -> 0x0228 }] */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x06eb A[Catch:{ Exception -> 0x0228 }] */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x06f2 A[Catch:{ Exception -> 0x0228 }] */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0742 A[Catch:{ Exception -> 0x0228 }] */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x0798 A[Catch:{ Exception -> 0x0228 }] */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x07b6 A[Catch:{ Exception -> 0x0228 }] */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x07bf A[Catch:{ Exception -> 0x0228 }] */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x07d1 A[Catch:{ Exception -> 0x0228 }] */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x07f0 A[Catch:{ Exception -> 0x0228 }] */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x07fc A[Catch:{ Exception -> 0x0228 }] */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x0881 A[Catch:{ Exception -> 0x0228 }] */
    /* JADX WARNING: Removed duplicated region for block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x00f6  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x026e A[Catch:{ Exception -> 0x0228 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x028b A[Catch:{ Exception -> 0x0228 }] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x03a3 A[Catch:{ Exception -> 0x0228 }] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x03b9 A[Catch:{ Exception -> 0x0228 }] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0532 A[Catch:{ Exception -> 0x0228 }] */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x054b A[Catch:{ Exception -> 0x0228 }] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0570 A[Catch:{ Exception -> 0x0228 }] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0675 A[Catch:{ Exception -> 0x0228 }] */
    private void q() {
        /*
            r110 = this;
            r7 = r110
            java.lang.String r0 = "events"
            org.json.JSONObject r1 = r7.f     // Catch:{ Exception -> 0x007f }
            java.lang.String r2 = "configurations"
            org.json.JSONObject r8 = r7.c(r1, r2)     // Catch:{ Exception -> 0x007f }
            java.lang.String r1 = r110.b()     // Catch:{ Exception -> 0x007f }
            org.json.JSONObject r1 = r7.c(r8, r1)     // Catch:{ Exception -> 0x007f }
            java.lang.String r2 = "application"
            org.json.JSONObject r9 = r7.c(r8, r2)     // Catch:{ Exception -> 0x007f }
            java.lang.String r2 = r110.l()     // Catch:{ Exception -> 0x007f }
            org.json.JSONObject r2 = r7.c(r1, r2)     // Catch:{ Exception -> 0x007f }
            java.lang.String r3 = "interstitial"
            org.json.JSONObject r3 = r7.c(r1, r3)     // Catch:{ Exception -> 0x007f }
            java.lang.String r4 = "banner"
            org.json.JSONObject r10 = r7.c(r1, r4)     // Catch:{ Exception -> 0x007f }
            java.lang.String r4 = "nativeAd"
            org.json.JSONObject r11 = r7.c(r1, r4)     // Catch:{ Exception -> 0x007f }
            org.json.JSONObject r12 = r7.c(r9, r0)     // Catch:{ Exception -> 0x007f }
            java.lang.String r1 = "loggers"
            org.json.JSONObject r13 = r7.c(r9, r1)     // Catch:{ Exception -> 0x007f }
            java.lang.String r1 = "token"
            org.json.JSONObject r14 = r7.c(r9, r1)     // Catch:{ Exception -> 0x007f }
            java.lang.String r1 = "segment"
            org.json.JSONObject r15 = r7.c(r9, r1)     // Catch:{ Exception -> 0x007f }
            java.lang.String r1 = "auction"
            org.json.JSONObject r5 = r7.c(r9, r1)     // Catch:{ Exception -> 0x007f }
            java.lang.String r1 = "crashReporter"
            org.json.JSONObject r6 = r7.c(r9, r1)     // Catch:{ Exception -> 0x007f }
            java.lang.String r1 = "settings"
            org.json.JSONObject r16 = r7.c(r9, r1)     // Catch:{ Exception -> 0x007f }
            java.lang.String r1 = "external"
            org.json.JSONObject r4 = r7.c(r9, r1)     // Catch:{ Exception -> 0x007f }
            java.lang.String r1 = "pixel"
            org.json.JSONObject r1 = r7.c(r12, r1)     // Catch:{ Exception -> 0x007f }
            r17 = r6
            r6 = 1
            if (r9 == 0) goto L_0x0083
            r18 = r1
            java.lang.String r1 = "uuidEnabled"
            boolean r1 = r9.optBoolean(r1, r6)     // Catch:{ Exception -> 0x007f }
            android.content.Context r6 = r7.g     // Catch:{ Exception -> 0x007f }
            r19 = r4
            java.lang.String r4 = "uuidEnabled"
            com.ironsource.mediationsdk.utils.IronSourceUtils.saveBooleanToSharedPrefs(r6, r4, r1)     // Catch:{ Exception -> 0x007f }
            goto L_0x0087
        L_0x007f:
            r0 = move-exception
            r10 = r7
            goto L_0x089f
        L_0x0083:
            r18 = r1
            r19 = r4
        L_0x0087:
            r20 = 0
            if (r12 == 0) goto L_0x00b3
            java.lang.String r1 = "abt"
            java.lang.String r1 = r12.optString(r1)     // Catch:{ Exception -> 0x007f }
            boolean r4 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x007f }
            if (r4 != 0) goto L_0x00b3
            com.ironsource.fg r4 = com.ironsource.on.U()     // Catch:{ Exception -> 0x007f }
            com.ironsource.u3 r4 = r4.z()     // Catch:{ Exception -> 0x007f }
            r4.a((java.lang.String) r1)     // Catch:{ Exception -> 0x007f }
            com.ironsource.wj r4 = com.ironsource.wj.i()     // Catch:{ Exception -> 0x007f }
            r4.a((java.lang.String) r1)     // Catch:{ Exception -> 0x007f }
            com.ironsource.ds r4 = com.ironsource.ds.i()     // Catch:{ Exception -> 0x007f }
            r4.a((java.lang.String) r1)     // Catch:{ Exception -> 0x007f }
            r31 = r1
            goto L_0x00b5
        L_0x00b3:
            r31 = r20
        L_0x00b5:
            java.lang.String r1 = "sendUltraEvents"
            r6 = 0
            boolean r1 = r12.optBoolean(r1, r6)     // Catch:{ Exception -> 0x007f }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch:{ Exception -> 0x007f }
            com.ironsource.g4 r32 = r7.a((org.json.JSONObject) r12, (java.lang.Boolean) r1)     // Catch:{ Exception -> 0x007f }
            java.lang.String r4 = "auctionSavedHistory"
            java.lang.String r1 = "auctionTimeout"
            java.lang.String r6 = "auctionTrials"
            java.lang.String r7 = "extAuctioneerURL"
            r33 = r8
            java.lang.String r8 = "auctioneerURL"
            r24 = r15
            java.lang.String r15 = "delayLoadFailure"
            r25 = r13
            java.lang.String r13 = "sharedManagersThread"
            r26 = r14
            java.lang.String r14 = "waitUntilAllProvidersFinishInit"
            r27 = r11
            java.lang.String r11 = "parallelInit"
            r28 = r3
            r29 = r4
            java.lang.String r3 = "collectBiddingDataTimeout"
            java.lang.String r4 = "providers"
            r30 = r10
            java.lang.String r10 = "placements"
            r36 = r1
            java.lang.String r1 = "auctionData"
            r37 = r6
            java.lang.String r6 = ""
            if (r2 == 0) goto L_0x026e
            r39 = r7
            org.json.JSONArray r7 = r2.optJSONArray(r10)     // Catch:{ Exception -> 0x0269 }
            r41 = r7
            r40 = r10
            r10 = r110
            org.json.JSONObject r7 = r10.c(r2, r0)     // Catch:{ Exception -> 0x0228 }
            r42 = r0
            org.json.JSONObject r0 = r10.d(r2, r4)     // Catch:{ Exception -> 0x0228 }
            r44 = r4
            r43 = r5
            r4 = 3000(0xbb8, double:1.482E-320)
            long r54 = r2.optLong(r3, r4)     // Catch:{ Exception -> 0x0228 }
            r4 = 0
            boolean r56 = r0.optBoolean(r11, r4)     // Catch:{ Exception -> 0x0228 }
            boolean r57 = r0.optBoolean(r14, r4)     // Catch:{ Exception -> 0x0228 }
            r0 = 1
            boolean r58 = r2.optBoolean(r13, r0)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r4 = "parallelLoad"
            r5 = 2
            int r46 = r10.a((org.json.JSONObject) r2, (org.json.JSONObject) r9, (java.lang.String) r4, (int) r5)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r4 = "bidderExclusive"
            boolean r47 = r10.a((org.json.JSONObject) r2, (org.json.JSONObject) r9, (java.lang.String) r4, (boolean) r0)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r0 = "adapterTimeOutInSeconds"
            r4 = 60
            int r48 = r10.a((org.json.JSONObject) r2, (org.json.JSONObject) r9, (java.lang.String) r0, (int) r4)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r0 = "expiredDurationInMinutes"
            r4 = -1
            int r49 = r10.a((org.json.JSONObject) r2, (org.json.JSONObject) r9, (java.lang.String) r0, (int) r4)     // Catch:{ Exception -> 0x0228 }
            r0 = 3
            int r52 = r10.a((org.json.JSONObject) r2, (org.json.JSONObject) r9, (java.lang.String) r15, (int) r0)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r0 = "isOneFlow"
            r4 = 0
            boolean r53 = r10.a((org.json.JSONObject) r2, (org.json.JSONObject) r9, (java.lang.String) r0, (boolean) r4)     // Catch:{ Exception -> 0x0228 }
            org.json.JSONObject r0 = com.ironsource.mediationsdk.utils.IronSourceUtils.mergeJsons(r7, r12)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r2 = "sendUltraEvents"
            boolean r2 = r0.optBoolean(r2, r4)     // Catch:{ Exception -> 0x0228 }
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.g4 r50 = r10.a((org.json.JSONObject) r0, (java.lang.Boolean) r2)     // Catch:{ Exception -> 0x0228 }
            if (r43 == 0) goto L_0x022e
            java.lang.String r0 = r110.l()     // Catch:{ Exception -> 0x0228 }
            r5 = r43
            org.json.JSONObject r0 = r10.c(r5, r0)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r60 = r5.optString(r1, r6)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r61 = r5.optString(r8, r6)     // Catch:{ Exception -> 0x0228 }
            r7 = r39
            java.lang.String r62 = r5.optString(r7, r6)     // Catch:{ Exception -> 0x0228 }
            r4 = r37
            r2 = 2
            int r63 = r5.optInt(r4, r2)     // Catch:{ Exception -> 0x0228 }
            r39 = r7
            r37 = r8
            r2 = r36
            r7 = 10000(0x2710, double:4.9407E-320)
            long r65 = r5.optLong(r2, r7)     // Catch:{ Exception -> 0x0228 }
            r7 = 15
            r8 = r29
            int r64 = r5.optInt(r8, r7)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r7 = "compressAuctionRequest"
            r36 = r2
            r2 = 0
            boolean r77 = r5.optBoolean(r7, r2)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r7 = "compressAuctionResponse"
            boolean r78 = r5.optBoolean(r7, r2)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r2 = "encryptionVersion"
            r7 = 1
            int r80 = r5.optInt(r2, r7)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r2 = "tokenPerAdapter"
            boolean r82 = r5.optBoolean(r2, r7)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r2 = "enableAuctionFallback"
            boolean r83 = r0.optBoolean(r2, r7)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r2 = "minTimeBeforeFirstAuction"
            r7 = 2000(0x7d0, float:2.803E-42)
            int r2 = r0.optInt(r2, r7)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r7 = "auctionRetryInterval"
            r29 = r8
            r8 = 30000(0x7530, float:4.2039E-41)
            int r7 = r0.optInt(r7, r8)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r8 = "timeToWaitBeforeAuction"
            r43 = r4
            r4 = 5000(0x1388, float:7.006E-42)
            int r4 = r0.optInt(r8, r4)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r8 = "timeToWaitBeforeLoad"
            r84 = r1
            r1 = 50
            int r1 = r0.optInt(r8, r1)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r8 = "objectPerWaterfall"
            r85 = r6
            r6 = 0
            boolean r79 = r0.optBoolean(r8, r6)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r6 = "isLoadWhileShow"
            r8 = 1
            boolean r75 = r0.optBoolean(r6, r8)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r6 = "timeToDeleteOldWaterfallAfterAuction"
            r8 = 30000(0x7530, float:4.2039E-41)
            int r76 = r0.optInt(r6, r8)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.o5 r6 = new com.ironsource.o5     // Catch:{ Exception -> 0x0228 }
            r86 = r9
            long r8 = (long) r2     // Catch:{ Exception -> 0x0228 }
            r87 = r12
            r88 = r13
            long r12 = (long) r7     // Catch:{ Exception -> 0x0228 }
            r7 = r5
            long r4 = (long) r4     // Catch:{ Exception -> 0x0228 }
            long r1 = (long) r1     // Catch:{ Exception -> 0x0228 }
            r81 = 0
            r59 = r6
            r67 = r8
            r69 = r12
            r71 = r4
            r73 = r1
            r59.<init>(r60, r61, r62, r63, r64, r65, r67, r69, r71, r73, r75, r76, r77, r78, r79, r80, r81, r82, r83)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r1 = "disableLoadWhileShowSupportFor"
            org.json.JSONArray r0 = r0.optJSONArray(r1)     // Catch:{ Exception -> 0x0228 }
            if (r0 == 0) goto L_0x022b
            r1 = 0
        L_0x0218:
            int r2 = r0.length()     // Catch:{ Exception -> 0x0228 }
            if (r1 >= r2) goto L_0x022b
            java.lang.String r2 = r0.optString(r1)     // Catch:{ Exception -> 0x0228 }
            r6.a((java.lang.String) r2)     // Catch:{ Exception -> 0x0228 }
            int r1 = r1 + 1
            goto L_0x0218
        L_0x0228:
            r0 = move-exception
            goto L_0x089f
        L_0x022b:
            r51 = r6
            goto L_0x0245
        L_0x022e:
            r84 = r1
            r85 = r6
            r86 = r9
            r87 = r12
            r88 = r13
            r7 = r43
            r43 = r37
            r37 = r8
            com.ironsource.o5 r0 = new com.ironsource.o5     // Catch:{ Exception -> 0x0228 }
            r0.<init>()     // Catch:{ Exception -> 0x0228 }
            r51 = r0
        L_0x0245:
            com.ironsource.bs r0 = new com.ironsource.bs     // Catch:{ Exception -> 0x0228 }
            r45 = r0
            r45.<init>(r46, r47, r48, r49, r50, r51, r52, r53, r54, r56, r57, r58)     // Catch:{ Exception -> 0x0228 }
            if (r41 == 0) goto L_0x0289
            r1 = 0
        L_0x024f:
            int r2 = r41.length()     // Catch:{ Exception -> 0x0228 }
            if (r1 >= r2) goto L_0x0289
            r2 = r41
            org.json.JSONObject r4 = r2.optJSONObject(r1)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.mediationsdk.model.Placement r4 = r10.g(r4)     // Catch:{ Exception -> 0x0228 }
            if (r4 == 0) goto L_0x0264
            r0.a((com.ironsource.mediationsdk.model.Placement) r4)     // Catch:{ Exception -> 0x0228 }
        L_0x0264:
            int r1 = r1 + 1
            r41 = r2
            goto L_0x024f
        L_0x0269:
            r0 = move-exception
            r10 = r110
            goto L_0x089f
        L_0x026e:
            r42 = r0
            r84 = r1
            r44 = r4
            r85 = r6
            r39 = r7
            r86 = r9
            r40 = r10
            r87 = r12
            r88 = r13
            r43 = r37
            r10 = r110
            r7 = r5
            r37 = r8
            r0 = r20
        L_0x0289:
            if (r28 == 0) goto L_0x03a3
            r1 = r28
            r8 = r40
            org.json.JSONArray r2 = r1.optJSONArray(r8)     // Catch:{ Exception -> 0x0228 }
            r9 = r42
            org.json.JSONObject r4 = r10.c(r1, r9)     // Catch:{ Exception -> 0x0228 }
            r5 = r44
            org.json.JSONObject r6 = r10.d(r1, r5)     // Catch:{ Exception -> 0x0228 }
            r12 = 3000(0xbb8, double:1.482E-320)
            long r52 = r1.optLong(r3, r12)     // Catch:{ Exception -> 0x0228 }
            r12 = 0
            boolean r54 = r6.optBoolean(r11, r12)     // Catch:{ Exception -> 0x0228 }
            boolean r55 = r6.optBoolean(r14, r12)     // Catch:{ Exception -> 0x0228 }
            r13 = r88
            r6 = 1
            boolean r56 = r1.optBoolean(r13, r6)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r6 = "parallelLoad"
            r28 = r3
            r12 = r86
            r3 = 2
            int r45 = r10.a((org.json.JSONObject) r1, (org.json.JSONObject) r12, (java.lang.String) r6, (int) r3)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r3 = "bidderExclusive"
            r6 = 0
            boolean r46 = r10.a((org.json.JSONObject) r1, (org.json.JSONObject) r12, (java.lang.String) r3, (boolean) r6)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r3 = "adapterTimeOutInSeconds"
            r6 = 60
            int r47 = r10.a((org.json.JSONObject) r1, (org.json.JSONObject) r12, (java.lang.String) r3, (int) r6)     // Catch:{ Exception -> 0x0228 }
            r6 = 3
            int r50 = r10.a((org.json.JSONObject) r1, (org.json.JSONObject) r12, (java.lang.String) r15, (int) r6)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r3 = "isOneFlow"
            r6 = 0
            boolean r51 = r10.a((org.json.JSONObject) r1, (org.json.JSONObject) r12, (java.lang.String) r3, (boolean) r6)     // Catch:{ Exception -> 0x0228 }
            r6 = r87
            org.json.JSONObject r1 = com.ironsource.mediationsdk.utils.IronSourceUtils.mergeJsons(r4, r6)     // Catch:{ Exception -> 0x0228 }
            java.lang.Boolean r3 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x0228 }
            com.ironsource.g4 r48 = r10.a((org.json.JSONObject) r1, (java.lang.Boolean) r3)     // Catch:{ Exception -> 0x0228 }
            if (r7 == 0) goto L_0x036e
            java.lang.String r1 = "interstitial"
            org.json.JSONObject r1 = r10.c(r7, r1)     // Catch:{ Exception -> 0x0228 }
            r3 = r84
            r4 = r85
            java.lang.String r58 = r7.optString(r3, r4)     // Catch:{ Exception -> 0x0228 }
            r87 = r6
            r6 = r37
            java.lang.String r59 = r7.optString(r6, r4)     // Catch:{ Exception -> 0x0228 }
            r37 = r6
            r6 = r39
            java.lang.String r60 = r7.optString(r6, r4)     // Catch:{ Exception -> 0x0228 }
            r85 = r4
            r39 = r6
            r4 = r43
            r6 = 2
            int r61 = r7.optInt(r4, r6)     // Catch:{ Exception -> 0x0228 }
            r6 = 15
            r43 = r4
            r4 = r29
            int r62 = r7.optInt(r4, r6)     // Catch:{ Exception -> 0x0228 }
            r88 = r13
            r29 = r14
            r6 = r36
            r13 = 10000(0x2710, double:4.9407E-320)
            long r63 = r7.optLong(r6, r13)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r13 = "compressAuctionRequest"
            r14 = 0
            boolean r75 = r7.optBoolean(r13, r14)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r13 = "compressAuctionResponse"
            boolean r76 = r7.optBoolean(r13, r14)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r13 = "encryptionVersion"
            r14 = 1
            int r78 = r7.optInt(r13, r14)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r13 = "tokenPerAdapter"
            boolean r80 = r7.optBoolean(r13, r14)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r13 = "enableAuctionFallback"
            boolean r81 = r1.optBoolean(r13, r14)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r13 = "minTimeBeforeFirstAuction"
            r14 = 2000(0x7d0, float:2.803E-42)
            int r1 = r1.optInt(r13, r14)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.o5 r13 = new com.ironsource.o5     // Catch:{ Exception -> 0x0228 }
            r84 = r3
            r14 = r4
            long r3 = (long) r1     // Catch:{ Exception -> 0x0228 }
            r74 = 0
            r79 = 0
            r77 = 1
            r67 = 0
            r69 = 0
            r71 = 0
            r73 = 1
            r57 = r13
            r65 = r3
            r57.<init>(r58, r59, r60, r61, r62, r63, r65, r67, r69, r71, r73, r74, r75, r76, r77, r78, r79, r80, r81)     // Catch:{ Exception -> 0x0228 }
            r49 = r13
            goto L_0x0381
        L_0x036e:
            r87 = r6
            r88 = r13
            r6 = r36
            r109 = r29
            r29 = r14
            r14 = r109
            com.ironsource.o5 r1 = new com.ironsource.o5     // Catch:{ Exception -> 0x0228 }
            r1.<init>()     // Catch:{ Exception -> 0x0228 }
            r49 = r1
        L_0x0381:
            com.ironsource.uj r1 = new com.ironsource.uj     // Catch:{ Exception -> 0x0228 }
            r44 = r1
            r44.<init>(r45, r46, r47, r48, r49, r50, r51, r52, r54, r55, r56)     // Catch:{ Exception -> 0x0228 }
            if (r2 == 0) goto L_0x03a1
            r4 = 0
        L_0x038b:
            int r3 = r2.length()     // Catch:{ Exception -> 0x0228 }
            if (r4 >= r3) goto L_0x03a1
            org.json.JSONObject r3 = r2.optJSONObject(r4)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.mediationsdk.model.InterstitialPlacement r3 = r10.e(r3)     // Catch:{ Exception -> 0x0228 }
            if (r3 == 0) goto L_0x039e
            r1.a((com.ironsource.mediationsdk.model.InterstitialPlacement) r3)     // Catch:{ Exception -> 0x0228 }
        L_0x039e:
            int r4 = r4 + 1
            goto L_0x038b
        L_0x03a1:
            r13 = r1
            goto L_0x03b7
        L_0x03a3:
            r28 = r3
            r6 = r36
            r8 = r40
            r9 = r42
            r5 = r44
            r12 = r86
            r109 = r29
            r29 = r14
            r14 = r109
            r13 = r20
        L_0x03b7:
            if (r30 == 0) goto L_0x054b
            r4 = r30
            org.json.JSONArray r3 = r4.optJSONArray(r8)     // Catch:{ Exception -> 0x0228 }
            org.json.JSONObject r2 = r10.c(r4, r9)     // Catch:{ Exception -> 0x0228 }
            org.json.JSONObject r1 = r10.d(r4, r5)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r30 = "atim"
            r40 = 10000(0x2710, double:4.9407E-320)
            r91 = r1
            r89 = r6
            r6 = r18
            r90 = r84
            r1 = r110
            r92 = r2
            r2 = r4
            r94 = r3
            r93 = r28
            r3 = r12
            r18 = r43
            r28 = r85
            r43 = r7
            r7 = r14
            r14 = r4
            r109 = r13
            r13 = r5
            r5 = r19
            r19 = r109
            r4 = r30
            r34 = r0
            r98 = r5
            r99 = r6
            r42 = r9
            r97 = r17
            r101 = r28
            r100 = r37
            r9 = r39
            r96 = r43
            r95 = r87
            r0 = 3
            r17 = r8
            r8 = r18
            r5 = r40
            long r45 = r1.a((org.json.JSONObject) r2, (org.json.JSONObject) r3, (java.lang.String) r4, (long) r5)     // Catch:{ Exception -> 0x0228 }
            int r51 = r10.a((org.json.JSONObject) r14, (org.json.JSONObject) r12, (java.lang.String) r15, (int) r0)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r1 = "bannerInterval"
            r2 = 60
            int r49 = r14.optInt(r1, r2)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r1 = "impressionTimeout"
            r2 = 15000(0x3a98, double:7.411E-320)
            long r58 = r14.optLong(r1, r2)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r1 = "isOneFlow"
            r2 = 0
            boolean r52 = r10.a((org.json.JSONObject) r14, (org.json.JSONObject) r12, (java.lang.String) r1, (boolean) r2)     // Catch:{ Exception -> 0x0228 }
            r4 = r93
            r5 = 3000(0xbb8, double:1.482E-320)
            long r53 = r14.optLong(r4, r5)     // Catch:{ Exception -> 0x0228 }
            r1 = r91
            boolean r55 = r1.optBoolean(r11, r2)     // Catch:{ Exception -> 0x0228 }
            r3 = r29
            boolean r56 = r1.optBoolean(r3, r2)     // Catch:{ Exception -> 0x0228 }
            r2 = r88
            r1 = 1
            boolean r57 = r14.optBoolean(r2, r1)     // Catch:{ Exception -> 0x0228 }
            r1 = r92
            r14 = r95
            org.json.JSONObject r1 = com.ironsource.mediationsdk.utils.IronSourceUtils.mergeJsons(r1, r14)     // Catch:{ Exception -> 0x0228 }
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x0228 }
            com.ironsource.g4 r48 = r10.a((org.json.JSONObject) r1, (java.lang.Boolean) r5)     // Catch:{ Exception -> 0x0228 }
            r5 = r96
            if (r5 == 0) goto L_0x050d
            java.lang.String r1 = "banner"
            org.json.JSONObject r1 = r10.c(r5, r1)     // Catch:{ Exception -> 0x0228 }
            if (r1 == 0) goto L_0x04f5
            r6 = r90
            r0 = r101
            java.lang.String r61 = r5.optString(r6, r0)     // Catch:{ Exception -> 0x0228 }
            r6 = r100
            java.lang.String r62 = r5.optString(r6, r0)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r63 = r5.optString(r9, r0)     // Catch:{ Exception -> 0x0228 }
            r37 = r6
            r6 = 2
            int r64 = r5.optInt(r8, r6)     // Catch:{ Exception -> 0x0228 }
            r6 = 15
            int r65 = r5.optInt(r7, r6)     // Catch:{ Exception -> 0x0228 }
            r88 = r2
            r29 = r3
            r6 = r89
            r2 = 10000(0x2710, double:4.9407E-320)
            long r66 = r5.optLong(r6, r2)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r2 = "compressAuctionRequest"
            r3 = 0
            boolean r78 = r5.optBoolean(r2, r3)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r2 = "compressAuctionResponse"
            boolean r79 = r5.optBoolean(r2, r3)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r2 = "encryptionVersion"
            r3 = 1
            int r81 = r5.optInt(r2, r3)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r2 = "tokenPerAdapter"
            boolean r83 = r5.optBoolean(r2, r3)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r2 = "enableAuctionFallback"
            boolean r84 = r1.optBoolean(r2, r3)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r2 = "objectPerWaterfall"
            boolean r80 = r1.optBoolean(r2, r3)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r2 = "minTimeBeforeFirstAuction"
            r3 = 2000(0x7d0, float:2.803E-42)
            int r2 = r1.optInt(r2, r3)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r3 = "shouldSendBannerBURLFromImpression"
            r93 = r4
            r4 = 1
            boolean r82 = r1.optBoolean(r3, r4)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r3 = "isLoadWhileShow"
            r4 = 0
            boolean r76 = r1.optBoolean(r3, r4)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r3 = "timeToWaitBeforeAuction"
            r4 = 50
            int r3 = r1.optInt(r3, r4)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r4 = "auctionRetryInterval"
            r96 = r5
            r5 = 15000(0x3a98, float:2.102E-41)
            int r1 = r1.optInt(r4, r5)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.o5 r4 = new com.ironsource.o5     // Catch:{ Exception -> 0x0228 }
            r89 = r6
            long r5 = (long) r2     // Catch:{ Exception -> 0x0228 }
            long r1 = (long) r1     // Catch:{ Exception -> 0x0228 }
            r18 = r7
            r28 = r8
            long r7 = (long) r3     // Catch:{ Exception -> 0x0228 }
            r74 = 0
            r77 = 0
            r60 = r4
            r68 = r5
            r70 = r1
            r72 = r7
            r60.<init>(r61, r62, r63, r64, r65, r66, r68, r70, r72, r74, r76, r77, r78, r79, r80, r81, r82, r83, r84)     // Catch:{ Exception -> 0x0228 }
            r50 = r4
            goto L_0x0523
        L_0x04f5:
            r88 = r2
            r29 = r3
            r93 = r4
            r96 = r5
            r18 = r7
            r28 = r8
            r37 = r100
            r0 = r101
            com.ironsource.o5 r1 = new com.ironsource.o5     // Catch:{ Exception -> 0x0228 }
            r1.<init>()     // Catch:{ Exception -> 0x0228 }
        L_0x050a:
            r50 = r1
            goto L_0x0523
        L_0x050d:
            r88 = r2
            r29 = r3
            r93 = r4
            r96 = r5
            r18 = r7
            r28 = r8
            r37 = r100
            r0 = r101
            com.ironsource.o5 r1 = new com.ironsource.o5     // Catch:{ Exception -> 0x0228 }
            r1.<init>()     // Catch:{ Exception -> 0x0228 }
            goto L_0x050a
        L_0x0523:
            com.ironsource.u6 r1 = new com.ironsource.u6     // Catch:{ Exception -> 0x0228 }
            r44 = 1
            r47 = 0
            r43 = r1
            r43.<init>(r44, r45, r47, r48, r49, r50, r51, r52, r53, r55, r56, r57, r58)     // Catch:{ Exception -> 0x0228 }
            r2 = r94
            if (r2 == 0) goto L_0x0549
            r6 = 0
        L_0x0533:
            int r3 = r2.length()     // Catch:{ Exception -> 0x0228 }
            if (r6 >= r3) goto L_0x0549
            org.json.JSONObject r3 = r2.optJSONObject(r6)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.h7 r3 = r10.d(r3)     // Catch:{ Exception -> 0x0228 }
            if (r3 == 0) goto L_0x0546
            r1.a((com.ironsource.h7) r3)     // Catch:{ Exception -> 0x0228 }
        L_0x0546:
            int r6 = r6 + 1
            goto L_0x0533
        L_0x0549:
            r7 = r1
            goto L_0x056e
        L_0x054b:
            r34 = r0
            r89 = r6
            r96 = r7
            r42 = r9
            r97 = r17
            r99 = r18
            r98 = r19
            r93 = r28
            r9 = r39
            r28 = r43
            r90 = r84
            r0 = r85
            r17 = r8
            r19 = r13
            r18 = r14
            r14 = r87
            r13 = r5
            r7 = r20
        L_0x056e:
            if (r27 == 0) goto L_0x068c
            r1 = r17
            r8 = r27
            org.json.JSONArray r5 = r8.optJSONArray(r1)     // Catch:{ Exception -> 0x0228 }
            r6 = r42
            org.json.JSONObject r4 = r10.c(r8, r6)     // Catch:{ Exception -> 0x0228 }
            org.json.JSONObject r13 = r10.d(r8, r13)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r17 = "atim"
            r35 = 10000(0x2710, double:4.9407E-320)
            r1 = r110
            r3 = r88
            r2 = r8
            r102 = r3
            r103 = r29
            r3 = r12
            r38 = r7
            r39 = r9
            r7 = r93
            r9 = r4
            r4 = r17
            r101 = r0
            r108 = r5
            r104 = r6
            r17 = r13
            r87 = r14
            r106 = r37
            r105 = r89
            r107 = r90
            r0 = r96
            r13 = 3000(0xbb8, double:1.482E-320)
            r5 = r35
            long r42 = r1.a((org.json.JSONObject) r2, (org.json.JSONObject) r3, (java.lang.String) r4, (long) r5)     // Catch:{ Exception -> 0x0228 }
            r1 = 0
            int r47 = r10.a((org.json.JSONObject) r8, (org.json.JSONObject) r12, (java.lang.String) r15, (int) r1)     // Catch:{ Exception -> 0x0228 }
            long r48 = r8.optLong(r7, r13)     // Catch:{ Exception -> 0x0228 }
            r2 = r17
            boolean r50 = r2.optBoolean(r11, r1)     // Catch:{ Exception -> 0x0228 }
            r3 = r103
            boolean r51 = r2.optBoolean(r3, r1)     // Catch:{ Exception -> 0x0228 }
            r2 = r102
            r1 = 1
            boolean r52 = r8.optBoolean(r2, r1)     // Catch:{ Exception -> 0x0228 }
            r1 = r87
            org.json.JSONObject r2 = com.ironsource.mediationsdk.utils.IronSourceUtils.mergeJsons(r9, r1)     // Catch:{ Exception -> 0x0228 }
            java.lang.Boolean r3 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x0228 }
            com.ironsource.g4 r45 = r10.a((org.json.JSONObject) r2, (java.lang.Boolean) r3)     // Catch:{ Exception -> 0x0228 }
            if (r0 == 0) goto L_0x065c
            java.lang.String r2 = "nativeAd"
            org.json.JSONObject r2 = r10.c(r0, r2)     // Catch:{ Exception -> 0x0228 }
            r4 = r101
            r3 = r107
            if (r2 == 0) goto L_0x0654
            java.lang.String r54 = r0.optString(r3, r4)     // Catch:{ Exception -> 0x0228 }
            r5 = r106
            java.lang.String r55 = r0.optString(r5, r4)     // Catch:{ Exception -> 0x0228 }
            r5 = r39
            java.lang.String r56 = r0.optString(r5, r4)     // Catch:{ Exception -> 0x0228 }
            r5 = r28
            r6 = 2
            int r57 = r0.optInt(r5, r6)     // Catch:{ Exception -> 0x0228 }
            r5 = 15
            r6 = r18
            int r58 = r0.optInt(r6, r5)     // Catch:{ Exception -> 0x0228 }
            r7 = r105
            r5 = 10000(0x2710, double:4.9407E-320)
            long r59 = r0.optLong(r7, r5)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r5 = "tokenPerAdapter"
            r6 = 1
            boolean r76 = r0.optBoolean(r5, r6)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r5 = "enableAuctionFallback"
            boolean r77 = r2.optBoolean(r5, r6)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r5 = "compressAuctionRequest"
            r6 = 0
            boolean r71 = r0.optBoolean(r5, r6)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r5 = "compressAuctionResponse"
            boolean r72 = r0.optBoolean(r5, r6)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r5 = "encryptionVersion"
            r6 = 1
            int r74 = r0.optInt(r5, r6)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r5 = "minTimeBeforeFirstAuction"
            r6 = 2000(0x7d0, float:2.803E-42)
            int r2 = r2.optInt(r5, r6)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.o5 r5 = new com.ironsource.o5     // Catch:{ Exception -> 0x0228 }
            long r6 = (long) r2     // Catch:{ Exception -> 0x0228 }
            r73 = 1
            r75 = 0
            r63 = 0
            r65 = 0
            r67 = 0
            r69 = 1
            r70 = 0
            r53 = r5
            r61 = r6
            r53.<init>(r54, r55, r56, r57, r58, r59, r61, r63, r65, r67, r69, r70, r71, r72, r73, r74, r75, r76, r77)     // Catch:{ Exception -> 0x0228 }
            r46 = r5
            goto L_0x0666
        L_0x0654:
            com.ironsource.o5 r2 = new com.ironsource.o5     // Catch:{ Exception -> 0x0228 }
            r2.<init>()     // Catch:{ Exception -> 0x0228 }
        L_0x0659:
            r46 = r2
            goto L_0x0666
        L_0x065c:
            r4 = r101
            r3 = r107
            com.ironsource.o5 r2 = new com.ironsource.o5     // Catch:{ Exception -> 0x0228 }
            r2.<init>()     // Catch:{ Exception -> 0x0228 }
            goto L_0x0659
        L_0x0666:
            com.ironsource.tn r2 = new com.ironsource.tn     // Catch:{ Exception -> 0x0228 }
            r41 = 1
            r44 = 0
            r40 = r2
            r40.<init>(r41, r42, r44, r45, r46, r47, r48, r50, r51, r52)     // Catch:{ Exception -> 0x0228 }
            r5 = r108
            if (r5 == 0) goto L_0x0698
            r6 = 0
        L_0x0676:
            int r7 = r5.length()     // Catch:{ Exception -> 0x0228 }
            if (r6 >= r7) goto L_0x0698
            org.json.JSONObject r7 = r5.optJSONObject(r6)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.eo r7 = r10.f(r7)     // Catch:{ Exception -> 0x0228 }
            if (r7 == 0) goto L_0x0689
            r2.a((com.ironsource.eo) r7)     // Catch:{ Exception -> 0x0228 }
        L_0x0689:
            int r6 = r6 + 1
            goto L_0x0676
        L_0x068c:
            r4 = r0
            r38 = r7
            r1 = r14
            r104 = r42
            r3 = r90
            r0 = r96
            r2 = r20
        L_0x0698:
            com.ironsource.jw r5 = new com.ironsource.jw     // Catch:{ Exception -> 0x0228 }
            r5.<init>()     // Catch:{ Exception -> 0x0228 }
            if (r26 == 0) goto L_0x06cf
            java.lang.String r6 = "optInKeys"
            r7 = r26
            org.json.JSONArray r6 = r7.optJSONArray(r6)     // Catch:{ Exception -> 0x0228 }
            if (r6 == 0) goto L_0x06ba
            r8 = 0
        L_0x06aa:
            int r9 = r6.length()     // Catch:{ Exception -> 0x0228 }
            if (r8 >= r9) goto L_0x06ba
            java.lang.String r9 = r6.optString(r8)     // Catch:{ Exception -> 0x0228 }
            r5.a((java.lang.String) r9)     // Catch:{ Exception -> 0x0228 }
            int r8 = r8 + 1
            goto L_0x06aa
        L_0x06ba:
            java.lang.String r6 = "tokenGenericParams"
            org.json.JSONObject r6 = r7.optJSONObject(r6)     // Catch:{ Exception -> 0x0228 }
            if (r6 == 0) goto L_0x06c5
            r5.a((org.json.JSONObject) r6)     // Catch:{ Exception -> 0x0228 }
        L_0x06c5:
            java.lang.String r6 = "compressToken"
            r8 = 1
            boolean r6 = r7.optBoolean(r6, r8)     // Catch:{ Exception -> 0x0228 }
            r5.a((boolean) r6)     // Catch:{ Exception -> 0x0228 }
        L_0x06cf:
            com.ironsource.lq r6 = new com.ironsource.lq     // Catch:{ Exception -> 0x0228 }
            r6.<init>()     // Catch:{ Exception -> 0x0228 }
            r7 = r99
            if (r7 == 0) goto L_0x06eb
            java.lang.String r8 = "pixelEventsUrl"
            java.lang.String r9 = "https://o-sdk.mediation.unity3d.com/mediation?adUnit=3"
            java.lang.String r8 = r7.optString(r8, r9)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r9 = "pixelEventsEnabled"
            r11 = 1
            boolean r7 = r7.optBoolean(r9, r11)     // Catch:{ Exception -> 0x0228 }
            r6.a((java.lang.String) r8)     // Catch:{ Exception -> 0x0228 }
            goto L_0x06ed
        L_0x06eb:
            r11 = 1
            r7 = r11
        L_0x06ed:
            r6.b((boolean) r7)     // Catch:{ Exception -> 0x0228 }
            if (r7 == 0) goto L_0x0718
            java.lang.String r7 = "optOut"
            int[] r7 = r10.a((org.json.JSONObject) r1, (java.lang.String) r7)     // Catch:{ Exception -> 0x0228 }
            r6.b((int[]) r7)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r7 = "optIn"
            int[] r7 = r10.a((org.json.JSONObject) r1, (java.lang.String) r7)     // Catch:{ Exception -> 0x0228 }
            r6.a((int[]) r7)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r7 = "eventsCompression"
            r8 = 0
            boolean r7 = r1.optBoolean(r7, r8)     // Catch:{ Exception -> 0x0228 }
            r6.a((boolean) r7)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r7 = "eventsCompressionLevel"
            r8 = -1
            int r7 = r1.optInt(r7, r8)     // Catch:{ Exception -> 0x0228 }
            r6.a((int) r7)     // Catch:{ Exception -> 0x0228 }
        L_0x0718:
            java.lang.String r7 = "server"
            r8 = r25
            r9 = 3
            int r7 = r8.optInt(r7, r9)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r11 = "publisher"
            int r11 = r8.optInt(r11, r9)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r13 = "console"
            int r9 = r8.optInt(r13, r9)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r13 = "shouldSendPublisherLogsOnUIThread"
            r14 = 0
            boolean r8 = r8.optBoolean(r13, r14)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.n4 r13 = new com.ironsource.n4     // Catch:{ Exception -> 0x0228 }
            r13.<init>(r7, r11, r9, r8)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.d4 r7 = new com.ironsource.d4     // Catch:{ Exception -> 0x0228 }
            r7.<init>()     // Catch:{ Exception -> 0x0228 }
            r8 = r97
            if (r8 == 0) goto L_0x0796
            java.lang.String r9 = "enabled"
            r11 = 0
            boolean r9 = r8.optBoolean(r9, r11)     // Catch:{ Exception -> 0x0228 }
            r7.a((boolean) r9)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r9 = "reporterURL"
            java.lang.String r9 = r8.optString(r9, r4)     // Catch:{ Exception -> 0x0228 }
            r7.c((java.lang.String) r9)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r9 = "reporterKeyword"
            java.lang.String r9 = r8.optString(r9, r4)     // Catch:{ Exception -> 0x0228 }
            r7.b((java.lang.String) r9)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r9 = "includeANR"
            r11 = 0
            boolean r9 = r8.optBoolean(r9, r11)     // Catch:{ Exception -> 0x0228 }
            r7.c((boolean) r9)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r9 = "timeout"
            r11 = 5000(0x1388, float:7.006E-42)
            int r9 = r8.optInt(r9, r11)     // Catch:{ Exception -> 0x0228 }
            r7.a((int) r9)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r9 = "setIgnoreDebugger"
            r11 = 0
            boolean r9 = r8.optBoolean(r9, r11)     // Catch:{ Exception -> 0x0228 }
            r7.b((boolean) r9)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r9 = "keysToInclude"
            org.json.JSONArray r8 = r8.optJSONArray(r9)     // Catch:{ Exception -> 0x0228 }
            if (r8 == 0) goto L_0x0796
            r9 = 0
        L_0x0786:
            int r11 = r8.length()     // Catch:{ Exception -> 0x0228 }
            if (r9 >= r11) goto L_0x0796
            java.lang.String r11 = r8.optString(r9)     // Catch:{ Exception -> 0x0228 }
            r7.a((java.lang.String) r11)     // Catch:{ Exception -> 0x0228 }
            int r9 = r9 + 1
            goto L_0x0786
        L_0x0796:
            if (r24 == 0) goto L_0x07b6
            java.lang.String r8 = "name"
            r9 = r24
            java.lang.String r4 = r9.optString(r8, r4)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r8 = "id"
            java.lang.String r11 = "-1"
            java.lang.String r8 = r9.optString(r8, r11)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r11 = "custom"
            org.json.JSONObject r9 = r9.optJSONObject(r11)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.rt r11 = new com.ironsource.rt     // Catch:{ Exception -> 0x0228 }
            r11.<init>(r4, r8, r9)     // Catch:{ Exception -> 0x0228 }
            r23 = r11
            goto L_0x07b8
        L_0x07b6:
            r23 = r20
        L_0x07b8:
            com.ironsource.j4 r4 = new com.ironsource.j4     // Catch:{ Exception -> 0x0228 }
            if (r16 == 0) goto L_0x07bf
        L_0x07bc:
            r8 = r16
            goto L_0x07c5
        L_0x07bf:
            org.json.JSONObject r16 = new org.json.JSONObject     // Catch:{ Exception -> 0x0228 }
            r16.<init>()     // Catch:{ Exception -> 0x0228 }
            goto L_0x07bc
        L_0x07c5:
            r4.<init>(r8)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.i4 r8 = new com.ironsource.i4     // Catch:{ Exception -> 0x0228 }
            r8.<init>()     // Catch:{ Exception -> 0x0228 }
            r9 = r98
            if (r9 == 0) goto L_0x07e7
            java.lang.String r8 = "mediationTypes"
            org.json.JSONObject r8 = r9.optJSONObject(r8)     // Catch:{ Exception -> 0x0228 }
            java.util.HashMap r9 = new java.util.HashMap     // Catch:{ Exception -> 0x0228 }
            r9.<init>()     // Catch:{ Exception -> 0x0228 }
            if (r8 == 0) goto L_0x07e2
            java.util.Map r9 = com.ironsource.mediationsdk.utils.IronSourceUtils.parseJsonToStringMap(r8)     // Catch:{ Exception -> 0x0228 }
        L_0x07e2:
            com.ironsource.i4 r8 = new com.ironsource.i4     // Catch:{ Exception -> 0x0228 }
            r8.<init>(r9)     // Catch:{ Exception -> 0x0228 }
        L_0x07e7:
            r28 = r8
            com.ironsource.x3 r8 = new com.ironsource.x3     // Catch:{ Exception -> 0x0228 }
            r8.<init>()     // Catch:{ Exception -> 0x0228 }
            if (r0 == 0) goto L_0x07fc
            java.lang.String r0 = r0.optString(r3)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.x3 r3 = new com.ironsource.x3     // Catch:{ Exception -> 0x0228 }
            r3.<init>(r0)     // Catch:{ Exception -> 0x0228 }
            r30 = r3
            goto L_0x07fe
        L_0x07fc:
            r30 = r8
        L_0x07fe:
            java.lang.String r0 = "integration"
            r3 = 0
            boolean r25 = r12.optBoolean(r0, r3)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.z3 r0 = new com.ironsource.z3     // Catch:{ Exception -> 0x0228 }
            r21 = r0
            r22 = r13
            r24 = r5
            r26 = r7
            r27 = r4
            r29 = r6
            r21.<init>(r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)     // Catch:{ Exception -> 0x0228 }
            r3 = r33
            com.ironsource.uv r4 = r10.h(r3)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.mediationsdk.adquality.a r3 = r10.c(r3)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.u8$a r5 = new com.ironsource.u8$a     // Catch:{ Exception -> 0x0228 }
            r5.<init>()     // Catch:{ Exception -> 0x0228 }
            r6 = r34
            r5.a((com.ironsource.bs) r6)     // Catch:{ Exception -> 0x0228 }
            r6 = r19
            r5.a((com.ironsource.uj) r6)     // Catch:{ Exception -> 0x0228 }
            r6 = r38
            r5.a((com.ironsource.u6) r6)     // Catch:{ Exception -> 0x0228 }
            r5.a((com.ironsource.tn) r2)     // Catch:{ Exception -> 0x0228 }
            r5.a((com.ironsource.z3) r0)     // Catch:{ Exception -> 0x0228 }
            r5.b((com.ironsource.uv) r4)     // Catch:{ Exception -> 0x0228 }
            r5.a((com.ironsource.mediationsdk.adquality.a) r3)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.u8 r0 = r5.a()     // Catch:{ Exception -> 0x0228 }
            r10.c = r0     // Catch:{ Exception -> 0x0228 }
            com.ironsource.mediationsdk.logger.IronLog r2 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL     // Catch:{ Exception -> 0x0228 }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0228 }
            r2.verbose(r0)     // Catch:{ Exception -> 0x0228 }
            java.lang.String r0 = "genericParams"
            org.json.JSONObject r0 = r10.c(r1, r0)     // Catch:{ Exception -> 0x0228 }
            if (r0 == 0) goto L_0x087f
            r1 = r104
            org.json.JSONObject r2 = r10.c(r0, r1)     // Catch:{ Exception -> 0x0228 }
            if (r2 == 0) goto L_0x087f
            r0.remove(r1)     // Catch:{ Exception -> 0x0228 }
            java.util.Map r1 = com.ironsource.mediationsdk.utils.IronSourceUtils.parseJsonToStringMap(r2)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.fg r2 = com.ironsource.on.U()     // Catch:{ Exception -> 0x0228 }
            com.ironsource.u3 r2 = r2.z()     // Catch:{ Exception -> 0x0228 }
            r2.b((java.util.Map<java.lang.String, java.lang.String>) r1)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.ds r2 = com.ironsource.ds.i()     // Catch:{ Exception -> 0x0228 }
            r2.b((java.util.Map<java.lang.String, java.lang.String>) r1)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.wj r2 = com.ironsource.wj.i()     // Catch:{ Exception -> 0x0228 }
            r2.b((java.util.Map<java.lang.String, java.lang.String>) r1)     // Catch:{ Exception -> 0x0228 }
        L_0x087f:
            if (r0 == 0) goto L_0x08af
            java.util.Map r0 = com.ironsource.mediationsdk.utils.IronSourceUtils.parseJsonToStringMap(r0)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.fg r1 = com.ironsource.on.U()     // Catch:{ Exception -> 0x0228 }
            com.ironsource.u3 r1 = r1.z()     // Catch:{ Exception -> 0x0228 }
            r1.a((java.util.Map<java.lang.String, java.lang.String>) r0)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.ds r1 = com.ironsource.ds.i()     // Catch:{ Exception -> 0x0228 }
            r1.a((java.util.Map<java.lang.String, java.lang.String>) r0)     // Catch:{ Exception -> 0x0228 }
            com.ironsource.wj r1 = com.ironsource.wj.i()     // Catch:{ Exception -> 0x0228 }
            r1.a((java.util.Map<java.lang.String, java.lang.String>) r0)     // Catch:{ Exception -> 0x0228 }
            goto L_0x08af
        L_0x089f:
            com.ironsource.q9 r1 = com.ironsource.q9.d()
            r1.a((java.lang.Throwable) r0)
            com.ironsource.mediationsdk.logger.IronLog r1 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.String r0 = r0.toString()
            r1.error(r0)
        L_0x08af:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.qt.q():void");
    }

    private void r() {
        try {
            JSONObject c3 = c(this.f, "providerOrder");
            JSONArray b3 = b(c3, l());
            JSONArray b4 = b(c3, "interstitial");
            JSONArray b5 = b(c3, "banner");
            JSONArray b6 = b(c3, "nativeAd");
            this.a = new cr();
            if (!(b3 == null || c() == null || c().f() == null)) {
                for (int i3 = 0; i3 < b3.length(); i3++) {
                    String optString = b3.optString(i3);
                    this.a.d(optString);
                    NetworkSettings b7 = er.c().b(optString);
                    if (b7 != null) {
                        b7.setRewardedVideoPriority(i3);
                    }
                }
            }
            if (!(b4 == null || c() == null || c().d() == null)) {
                for (int i4 = 0; i4 < b4.length(); i4++) {
                    String optString2 = b4.optString(i4);
                    this.a.b(optString2);
                    NetworkSettings b8 = er.c().b(optString2);
                    if (b8 != null) {
                        b8.setInterstitialPriority(i4);
                    }
                }
            }
            if (b5 != null) {
                for (int i5 = 0; i5 < b5.length(); i5++) {
                    String optString3 = b5.optString(i5);
                    this.a.a(optString3);
                    NetworkSettings b9 = er.c().b(optString3);
                    if (b9 != null) {
                        b9.setBannerPriority(i5);
                    }
                }
            }
            if (b6 != null) {
                for (int i6 = 0; i6 < b6.length(); i6++) {
                    String optString4 = b6.optString(i6);
                    this.a.c(optString4);
                    NetworkSettings b10 = er.c().b(optString4);
                    if (b10 != null) {
                        b10.setNativeAdPriority(i6);
                    }
                }
            }
        } catch (Exception e3) {
            q9.d().a((Throwable) e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    private void s() {
        JSONObject jSONObject;
        Iterator<String> it2;
        qt qtVar;
        NetworkSettings networkSettings;
        qt qtVar2 = this;
        try {
            qtVar2.f5089b = er.c();
            JSONObject c3 = qtVar2.c(qtVar2.f, "providerSettings");
            Iterator<String> keys = c3.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject optJSONObject = c3.optJSONObject(next);
                if (optJSONObject != null) {
                    boolean optBoolean = optJSONObject.optBoolean("mpis", false);
                    String optString = optJSONObject.optString("spId", "0");
                    String optString2 = optJSONObject.optString("adSourceName", (String) null);
                    String optString3 = optJSONObject.optString("providerNetworkKey", (String) null);
                    String optString4 = optJSONObject.optString("providerLoadName", next);
                    String optString5 = optJSONObject.optString("providerDefaultInstance", optString4);
                    JSONObject c4 = qtVar2.c(optJSONObject, b());
                    JSONObject c5 = qtVar2.c(optJSONObject, "application");
                    JSONObject c6 = qtVar2.c(c4, l());
                    JSONObject c7 = qtVar2.c(c4, "interstitial");
                    JSONObject c8 = qtVar2.c(c4, "banner");
                    JSONObject c9 = qtVar2.c(c4, "nativeAd");
                    JSONObject mergeJsons = IronSourceUtils.mergeJsons(c6, c5);
                    JSONObject mergeJsons2 = IronSourceUtils.mergeJsons(c7, c5);
                    JSONObject mergeJsons3 = IronSourceUtils.mergeJsons(c8, c5);
                    JSONObject mergeJsons4 = IronSourceUtils.mergeJsons(c9, c5);
                    if (qtVar2.f5089b.a(next)) {
                        on.U().z().a(new zb(ac.TROUBLESHOOTING_MERGE_LOCAL_SETTINGS, (JSONObject) null));
                        NetworkSettings b3 = qtVar2.f5089b.b(next);
                        JSONObject rewardedVideoSettings = b3.getRewardedVideoSettings();
                        JSONObject interstitialSettings = b3.getInterstitialSettings();
                        JSONObject bannerSettings = b3.getBannerSettings();
                        JSONObject nativeAdSettings = b3.getNativeAdSettings();
                        b3.setRewardedVideoSettings(IronSourceUtils.mergeJsons(rewardedVideoSettings, mergeJsons));
                        b3.setInterstitialSettings(IronSourceUtils.mergeJsons(interstitialSettings, mergeJsons2));
                        b3.setBannerSettings(IronSourceUtils.mergeJsons(bannerSettings, mergeJsons3));
                        b3.setNativeAdSettings(IronSourceUtils.mergeJsons(nativeAdSettings, mergeJsons4));
                        b3.setIsMultipleInstances(optBoolean);
                        b3.setSubProviderId(optString);
                        b3.setAdSourceNameForEvents(optString2);
                        b3.setProviderNetworkKey(optString3);
                    } else {
                        if (qtVar2.b(optString4)) {
                            jSONObject = c3;
                            NetworkSettings b4 = qtVar2.f5089b.b("Mediation");
                            JSONObject rewardedVideoSettings2 = b4.getRewardedVideoSettings();
                            JSONObject interstitialSettings2 = b4.getInterstitialSettings();
                            JSONObject bannerSettings2 = b4.getBannerSettings();
                            JSONObject nativeAdSettings2 = b4.getNativeAdSettings();
                            it2 = keys;
                            JSONObject jSONObject2 = new JSONObject(rewardedVideoSettings2.toString());
                            String str = optString2;
                            JSONObject jSONObject3 = new JSONObject(interstitialSettings2.toString());
                            try {
                                JSONObject jSONObject4 = new JSONObject(bannerSettings2.toString());
                                JSONObject jSONObject5 = new JSONObject(nativeAdSettings2.toString());
                                networkSettings = new NetworkSettings(next, optString4, optString5, optString3, c5, IronSourceUtils.mergeJsons(jSONObject2, mergeJsons), IronSourceUtils.mergeJsons(jSONObject3, mergeJsons2), IronSourceUtils.mergeJsons(jSONObject4, mergeJsons3), IronSourceUtils.mergeJsons(jSONObject5, mergeJsons4));
                                networkSettings.setIsMultipleInstances(optBoolean);
                                networkSettings.setSubProviderId(optString);
                                networkSettings.setAdSourceNameForEvents(str);
                                qtVar = this;
                            } catch (Exception e3) {
                                e = e3;
                                q9.d().a((Throwable) e);
                                IronLog.INTERNAL.error(e.toString());
                            }
                        } else {
                            jSONObject = c3;
                            it2 = keys;
                            qtVar = qtVar2;
                            String str2 = optString2;
                            networkSettings = new NetworkSettings(next, optString4, optString5, optString3, c5, mergeJsons, mergeJsons2, mergeJsons3, mergeJsons4);
                            networkSettings.setIsMultipleInstances(optBoolean);
                            networkSettings.setSubProviderId(optString);
                            networkSettings.setAdSourceNameForEvents(str2);
                        }
                        try {
                            qtVar.f5089b.a(networkSettings);
                            qtVar2 = qtVar;
                            c3 = jSONObject;
                            keys = it2;
                        } catch (Exception e4) {
                            e = e4;
                            q9.d().a((Throwable) e);
                            IronLog.INTERNAL.error(e.toString());
                        }
                    }
                }
            }
            qtVar2.f5089b.b();
        } catch (Exception e5) {
            e = e5;
            qt qtVar3 = qtVar2;
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    public a h() {
        return this.h;
    }

    public JSONObject i() {
        return this.f;
    }

    public cr j() {
        return this.a;
    }

    public er k() {
        return this.f5089b;
    }

    public boolean o() {
        return !TextUtils.isEmpty(c().g().b());
    }

    public boolean p() {
        JSONObject jSONObject = this.f;
        return (jSONObject == null || jSONObject.has("error") || this.a == null || this.f5089b == null || this.c == null || !m()) ? false : true;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appKey", this.d);
            jSONObject.put("userId", this.e);
            jSONObject.put(n, this.f);
        } catch (JSONException e3) {
            q9.d().a((Throwable) e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        return jSONObject.toString();
    }

    public qt(qt qtVar) {
        try {
            this.g = qtVar.d();
            this.f = new JSONObject(qtVar.f.toString());
            this.d = qtVar.d;
            this.e = qtVar.e;
            this.j = qtVar.j;
            this.a = qtVar.j();
            this.f5089b = qtVar.k();
            this.c = qtVar.c();
            this.h = qtVar.h();
            this.i = on.O().m();
            b(this.f);
        } catch (Exception e3) {
            q9.d().a((Throwable) e3);
            a();
        }
    }

    private long a(JSONObject jSONObject, JSONObject jSONObject2, String str, long j3) {
        long optLong = jSONObject.has(str) ? jSONObject.optLong(str, 0) : jSONObject2.has(str) ? jSONObject2.optLong(str, 0) : 0;
        return optLong == 0 ? j3 : optLong;
    }

    private String b() {
        return this.j ? "adFormats" : w2.c;
    }

    private h7 d(JSONObject jSONObject) {
        if (jSONObject != null) {
            int optInt = jSONObject.optInt("placementId", -1);
            String optString = jSONObject.optString("placementName", "");
            boolean optBoolean = jSONObject.optBoolean(h1, false);
            nq a3 = a(jSONObject);
            if (optInt >= 0 && !TextUtils.isEmpty(optString)) {
                h7 h7Var = new h7(optInt, optString, optBoolean, a3);
                if (a3 == null) {
                    return h7Var;
                }
                this.i.c(this.g, h7Var, IronSource.AD_UNIT.BANNER);
                return h7Var;
            }
        }
        return null;
    }

    private uv h(JSONObject jSONObject) {
        uv uvVar = new uv();
        JSONObject c3 = c(jSONObject, "testSuite");
        if (c3 != null) {
            uvVar.b(c3.optString("controllerUrl"));
        }
        return uvVar;
    }

    public u8 c() {
        return this.c;
    }

    public nc e() {
        return this.k;
    }

    public ti f() {
        return new ti(this.d, this.e);
    }

    public List<IronSource.AD_UNIT> g() {
        cr crVar;
        cr crVar2;
        cr crVar3;
        cr crVar4;
        if (this.f == null || this.c == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!(this.c.f() == null || (crVar4 = this.a) == null || crVar4.d().isEmpty())) {
            arrayList.add(IronSource.AD_UNIT.REWARDED_VIDEO);
        }
        if (!(this.c.d() == null || (crVar3 = this.a) == null || crVar3.b().isEmpty())) {
            arrayList.add(IronSource.AD_UNIT.INTERSTITIAL);
        }
        if (!(this.c.c() == null || (crVar2 = this.a) == null || crVar2.a().isEmpty())) {
            arrayList.add(IronSource.AD_UNIT.BANNER);
        }
        if (!(this.c.e() == null || (crVar = this.a) == null || crVar.c().isEmpty())) {
            arrayList.add(IronSource.AD_UNIT.NATIVE_AD);
        }
        return arrayList;
    }

    private g4 a(JSONObject jSONObject, Boolean bool) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        JSONObject jSONObject2 = jSONObject;
        boolean optBoolean = jSONObject2.optBoolean("sendEventsToggle", false);
        boolean optBoolean2 = jSONObject2.optBoolean("eventsCompression", false);
        int optInt = jSONObject2.optInt("eventsCompressionLevel", -1);
        String optString = jSONObject2.optString("serverEventsURL", "");
        String optString2 = jSONObject2.optString("serverEventsType", "");
        int optInt2 = jSONObject2.optInt("backupThreshold", -1);
        int optInt3 = jSONObject2.optInt("maxNumberOfEvents", -1);
        int optInt4 = jSONObject2.optInt("maxEventsPerBatch", 5000);
        JSONArray optJSONArray = jSONObject2.optJSONArray("optOut");
        if (optJSONArray != null) {
            int[] iArr5 = new int[optJSONArray.length()];
            for (int i3 = 0; i3 < optJSONArray.length(); i3++) {
                iArr5[i3] = optJSONArray.optInt(i3);
            }
            iArr = iArr5;
        } else {
            iArr = null;
        }
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("optIn");
        if (optJSONArray2 != null) {
            int[] iArr6 = new int[optJSONArray2.length()];
            for (int i4 = 0; i4 < optJSONArray2.length(); i4++) {
                iArr6[i4] = optJSONArray2.optInt(i4);
            }
            iArr2 = iArr6;
        } else {
            iArr2 = null;
        }
        JSONArray optJSONArray3 = jSONObject2.optJSONArray("triggerEvents");
        if (optJSONArray3 != null) {
            int[] iArr7 = new int[optJSONArray3.length()];
            for (int i5 = 0; i5 < optJSONArray3.length(); i5++) {
                iArr7[i5] = optJSONArray3.optInt(i5);
            }
            iArr3 = iArr7;
        } else {
            iArr3 = null;
        }
        JSONArray optJSONArray4 = jSONObject2.optJSONArray("nonConnectivityEvents");
        if (optJSONArray4 != null) {
            int[] iArr8 = new int[optJSONArray4.length()];
            for (int i6 = 0; i6 < optJSONArray4.length(); i6++) {
                iArr8[i6] = optJSONArray4.optInt(i6);
            }
            iArr4 = iArr8;
        } else {
            iArr4 = null;
        }
        return new g4(bool.booleanValue(), optBoolean, optBoolean2, optInt, optString, optString2, optInt2, optInt3, optInt4, iArr, iArr2, iArr3, iArr4);
    }

    private JSONArray b(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        if (!this.j) {
            return jSONObject.optJSONArray(str);
        }
        JSONObject c3 = c(jSONObject, str);
        String a3 = a(str);
        if (c3 == null || a3 == null) {
            return null;
        }
        return c3.optJSONArray(a3);
    }

    @Nullable
    private JSONObject c(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(str);
        }
        return null;
    }

    @NotNull
    private JSONObject d(JSONObject jSONObject, String str) {
        JSONObject c3 = c(jSONObject, str);
        return c3 != null ? c3 : new JSONObject();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0042, code lost:
        if (r7.toString().equals(r6) != false) goto L_0x0036;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.ironsource.nq a(org.json.JSONObject r10) {
        /*
            r9 = this;
            r0 = 0
            if (r10 != 0) goto L_0x0004
            return r0
        L_0x0004:
            com.ironsource.nq$b r1 = new com.ironsource.nq$b
            r1.<init>()
            java.lang.String r2 = "delivery"
            r3 = 1
            boolean r2 = r10.optBoolean(r2, r3)
            r1.a(r2)
            java.lang.String r2 = "capping"
            org.json.JSONObject r2 = r10.optJSONObject(r2)
            java.lang.String r4 = "enabled"
            r5 = 0
            if (r2 == 0) goto L_0x0059
            java.lang.String r6 = "unit"
            java.lang.String r6 = r2.optString(r6)
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            if (r7 != 0) goto L_0x0045
            com.ironsource.rq r7 = com.ironsource.rq.PER_DAY
            java.lang.String r8 = r7.toString()
            boolean r8 = r8.equals(r6)
            if (r8 == 0) goto L_0x0038
        L_0x0036:
            r0 = r7
            goto L_0x0045
        L_0x0038:
            com.ironsource.rq r7 = com.ironsource.rq.PER_HOUR
            java.lang.String r8 = r7.toString()
            boolean r6 = r8.equals(r6)
            if (r6 == 0) goto L_0x0045
            goto L_0x0036
        L_0x0045:
            java.lang.String r6 = "maxImpressions"
            int r6 = r2.optInt(r6, r5)
            boolean r2 = r2.optBoolean(r4, r5)
            if (r2 == 0) goto L_0x0055
            if (r6 <= 0) goto L_0x0055
            r2 = r3
            goto L_0x0056
        L_0x0055:
            r2 = r5
        L_0x0056:
            r1.a(r2, r0, r6)
        L_0x0059:
            java.lang.String r0 = "pacing"
            org.json.JSONObject r10 = r10.optJSONObject(r0)
            if (r10 == 0) goto L_0x0074
            java.lang.String r0 = "numOfSeconds"
            int r0 = r10.optInt(r0, r5)
            boolean r10 = r10.optBoolean(r4, r5)
            if (r10 == 0) goto L_0x0070
            if (r0 <= 0) goto L_0x0070
            goto L_0x0071
        L_0x0070:
            r3 = r5
        L_0x0071:
            r1.a(r3, r0)
        L_0x0074:
            com.ironsource.nq r10 = r1.a()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.qt.a(org.json.JSONObject):com.ironsource.nq");
    }

    private void b(@NotNull JSONObject jSONObject) {
        this.k = new nc(jSONObject.optJSONObject(xs.d));
    }

    public static a a(qt qtVar) {
        return qtVar != null ? qtVar.h() : a.NOT_SET;
    }

    private boolean b(String str) {
        return this.f5089b.a("Mediation") && StringUtils.toLowerCase("IronSource").equals(StringUtils.toLowerCase(str));
    }

    private String a(String str) {
        try {
            JSONObject c3 = c(c(c(c(this.f, "configurations"), "adFormats"), str), w2.c);
            if (c3 == null) {
                return null;
            }
            Iterator<String> keys = c3.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject c4 = c(c3, next);
                if (c4 != null && c4.optBoolean(h1)) {
                    return next;
                }
            }
            return null;
        } catch (Exception e3) {
            q9.d().a((Throwable) e3);
            IronLog.INTERNAL.error(e3.toString());
            return null;
        }
    }

    private void a() {
        this.f = new JSONObject();
        this.d = "";
        this.e = "";
        this.a = new cr();
        this.f5089b = er.c();
        this.c = new u8.a().a();
        this.i = on.O().m();
        b(this.f);
    }

    public void a(a aVar) {
        this.h = aVar;
    }

    private boolean a(JSONObject jSONObject, JSONObject jSONObject2, String str, boolean z2) {
        if (jSONObject.has(str)) {
            return jSONObject.optBoolean(str, z2);
        }
        return jSONObject2.has(str) ? jSONObject2.optBoolean(str, z2) : z2;
    }

    private int[] a(JSONObject jSONObject, String str) {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray == null) {
            return null;
        }
        int[] iArr = new int[optJSONArray.length()];
        for (int i3 = 0; i3 < optJSONArray.length(); i3++) {
            iArr[i3] = optJSONArray.optInt(i3);
        }
        return iArr;
    }
}
