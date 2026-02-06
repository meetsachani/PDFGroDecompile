package com.moloco.sdk.internal.publisher.nativead;

import android.content.Context;
import com.moloco.sdk.acm.SJowARcXwM;
import com.moloco.sdk.internal.C6860OooO0oo;
import com.moloco.sdk.internal.client_metrics_data.c;
import com.moloco.sdk.internal.client_metrics_data.d;
import com.moloco.sdk.internal.ortb.model.C6877OooOo0o;
import com.moloco.sdk.internal.publisher.C6893OooOo0;
import com.moloco.sdk.internal.publisher.HISPj7KHQ7;
import com.moloco.sdk.internal.publisher.OooOOO;
import com.moloco.sdk.internal.services.C6901OooO0oo;
import com.moloco.sdk.internal.services.OooO0o;
import com.moloco.sdk.publisher.AdFormatType;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class DxDJysLV5r {
    public final HISPj7KHQ7 BsUTWEAMAI;
    public final com.moloco.sdk.acm.db.HISPj7KHQ7 DxDJysLV5r;
    public final Context HISPj7KHQ7;
    public final com.moloco.sdk.acm.db.HISPj7KHQ7 OooO00o = new com.moloco.sdk.acm.db.HISPj7KHQ7(5);
    public final SJowARcXwM OyIbF7L6XB;
    public final OooO0o R7N8DF4OVS;
    public final AdFormatType SJowARcXwM;
    public final String Wja3o2vx62;
    public final C6901OooO0oo cWbN6pumKk;
    public final OooOOO eyd3OXAZgV;

    public DxDJysLV5r(Context context, String str, OooOOO oooOOO, com.moloco.sdk.acm.db.HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72, OooO0o oooO0o, C6901OooO0oo oooO0oo) {
        com.moloco.sdk.acm.HISPj7KHQ7 hISPj7KHQ73 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(oooO0o, "timeProvider");
        C8255OooO0o0.OooOOO0(oooO0oo, "webViewChecker");
        this.HISPj7KHQ7 = context;
        this.Wja3o2vx62 = str;
        this.eyd3OXAZgV = oooOOO;
        this.DxDJysLV5r = hISPj7KHQ7;
        this.BsUTWEAMAI = hISPj7KHQ72;
        this.R7N8DF4OVS = oooO0o;
        this.cWbN6pumKk = oooO0oo;
        AdFormatType adFormatType = AdFormatType.NATIVE;
        this.SJowARcXwM = adFormatType;
        SJowARcXwM OooO = com.moloco.sdk.acm.HISPj7KHQ7.OooO(d.CreateToLoad.b());
        String b2 = c.AdType.b();
        String lowerCase = adFormatType.name().toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        OooO.R7N8DF4OVS(b2, lowerCase);
        this.OyIbF7L6XB = OooO;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object DxDJysLV5r(com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r r16, java.lang.String r17, com.moloco.sdk.internal.ortb.model.C6877OooOo0o r18, com.moloco.sdk.internal.publisher.C6893OooOo0 r19, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r20) {
        /*
            r1 = r16
            r0 = r17
            r2 = r20
            r16.getClass()
            boolean r3 = r2 instanceof com.moloco.sdk.internal.publisher.nativead.c$h
            if (r3 == 0) goto L_0x001c
            r3 = r2
            com.moloco.sdk.internal.publisher.nativead.c$h r3 = (com.moloco.sdk.internal.publisher.nativead.c$h) r3
            int r4 = r3.e
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x001c
            int r4 = r4 - r5
            r3.e = r4
            goto L_0x0021
        L_0x001c:
            com.moloco.sdk.internal.publisher.nativead.c$h r3 = new com.moloco.sdk.internal.publisher.nativead.c$h
            r3.<init>(r1, r2)
        L_0x0021:
            java.lang.Object r2 = r3.c
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r3.e
            r6 = 1
            if (r5 == 0) goto L_0x003c
            if (r5 != r6) goto L_0x0034
            java.lang.Object r0 = r3.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
        L_0x0031:
            r4 = r0
            goto L_0x012e
        L_0x0034:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003c:
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            com.moloco.sdk.acm.db.HISPj7KHQ7 r2 = r1.DxDJysLV5r
            r2.getClass()
            java.lang.String r2 = "privacy"
            java.lang.String r5 = "ver"
            java.lang.String r7 = "nativeOrtbString"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r7)
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ Exception -> 0x0068 }
            r7.<init>(r0)     // Catch:{ Exception -> 0x0068 }
            java.lang.String r0 = "native"
            org.json.JSONObject r0 = r7.optJSONObject(r0)     // Catch:{ Exception -> 0x0068 }
            if (r0 != 0) goto L_0x005b
            goto L_0x005c
        L_0x005b:
            r7 = r0
        L_0x005c:
            com.moloco.sdk.internal.publisher.nativead.model.SJowARcXwM r0 = new com.moloco.sdk.internal.publisher.nativead.model.SJowARcXwM     // Catch:{ Exception -> 0x0068 }
            boolean r8 = r7.has(r5)     // Catch:{ Exception -> 0x0068 }
            if (r8 == 0) goto L_0x006b
            r7.getString(r5)     // Catch:{ Exception -> 0x0068 }
            goto L_0x006b
        L_0x0068:
            r0 = move-exception
            goto L_0x00f9
        L_0x006b:
            java.lang.String r5 = "assets"
            org.json.JSONArray r5 = r7.optJSONArray(r5)     // Catch:{ Exception -> 0x0068 }
            java.util.List r5 = com.moloco.sdk.acm.db.HISPj7KHQ7.cWbN6pumKk(r5)     // Catch:{ Exception -> 0x0068 }
            java.lang.String r8 = "link"
            org.json.JSONObject r8 = r7.optJSONObject(r8)     // Catch:{ Exception -> 0x0068 }
            r9 = 0
            if (r8 != 0) goto L_0x0080
            r8 = 0
            goto L_0x00bd
        L_0x0080:
            java.lang.String r10 = "url"
            java.lang.String r11 = r8.getString(r10)     // Catch:{ Exception -> 0x0068 }
            java.lang.String r12 = "fallback"
            boolean r13 = r8.has(r12)     // Catch:{ Exception -> 0x0068 }
            if (r13 == 0) goto L_0x0091
            r8.getString(r12)     // Catch:{ Exception -> 0x0068 }
        L_0x0091:
            java.lang.String r12 = "clicktrackers"
            org.json.JSONArray r8 = r8.optJSONArray(r12)     // Catch:{ Exception -> 0x0068 }
            if (r8 != 0) goto L_0x009c
            kotlin.collections.EmptyList r8 = kotlin.collections.EmptyList.INSTANCE     // Catch:{ Exception -> 0x0068 }
            goto L_0x00b3
        L_0x009c:
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch:{ Exception -> 0x0068 }
            r12.<init>()     // Catch:{ Exception -> 0x0068 }
            int r13 = r8.length()     // Catch:{ Exception -> 0x0068 }
            r14 = r9
        L_0x00a6:
            if (r14 >= r13) goto L_0x00b2
            java.lang.String r15 = r8.getString(r14)     // Catch:{ Exception -> 0x0068 }
            r12.add(r15)     // Catch:{ Exception -> 0x0068 }
            int r14 = r14 + 1
            goto L_0x00a6
        L_0x00b2:
            r8 = r12
        L_0x00b3:
            com.moloco.sdk.internal.publisher.nativead.model.cWbN6pumKk r12 = new com.moloco.sdk.internal.publisher.nativead.model.cWbN6pumKk     // Catch:{ Exception -> 0x0068 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r10)     // Catch:{ Exception -> 0x0068 }
            r10 = 0
            r12.<init>(r11, r8, r10)     // Catch:{ Exception -> 0x0068 }
            r8 = r12
        L_0x00bd:
            java.lang.String r10 = "imptrackers"
            org.json.JSONArray r10 = r7.optJSONArray(r10)     // Catch:{ Exception -> 0x0068 }
            if (r10 != 0) goto L_0x00c8
            kotlin.collections.EmptyList r9 = kotlin.collections.EmptyList.INSTANCE     // Catch:{ Exception -> 0x0068 }
            goto L_0x00de
        L_0x00c8:
            java.util.ArrayList r11 = new java.util.ArrayList     // Catch:{ Exception -> 0x0068 }
            r11.<init>()     // Catch:{ Exception -> 0x0068 }
            int r12 = r10.length()     // Catch:{ Exception -> 0x0068 }
        L_0x00d1:
            if (r9 >= r12) goto L_0x00dd
            java.lang.String r13 = r10.getString(r9)     // Catch:{ Exception -> 0x0068 }
            r11.add(r13)     // Catch:{ Exception -> 0x0068 }
            int r9 = r9 + 1
            goto L_0x00d1
        L_0x00dd:
            r9 = r11
        L_0x00de:
            java.lang.String r10 = "eventtrackers"
            org.json.JSONArray r10 = r7.optJSONArray(r10)     // Catch:{ Exception -> 0x0068 }
            java.util.List r10 = com.moloco.sdk.acm.db.HISPj7KHQ7.OooO0O0(r10)     // Catch:{ Exception -> 0x0068 }
            boolean r11 = r7.has(r2)     // Catch:{ Exception -> 0x0068 }
            if (r11 == 0) goto L_0x00f1
            r7.getString(r2)     // Catch:{ Exception -> 0x0068 }
        L_0x00f1:
            r0.<init>(r5, r8, r9, r10)     // Catch:{ Exception -> 0x0068 }
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)     // Catch:{ Exception -> 0x0068 }
            goto L_0x0101
        L_0x00f9:
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r0)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
        L_0x0101:
            java.lang.Throwable r10 = kotlin.Result.m4394exceptionOrNullimpl(r0)
            if (r10 == 0) goto L_0x0031
            com.moloco.sdk.internal.MolocoLogger r7 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r12 = 8
            r13 = 0
            java.lang.String r8 = "NativeAdLoader"
            java.lang.String r9 = "handleOrtbParsing"
            r11 = 0
            com.moloco.sdk.internal.MolocoLogger.error$default(r7, r8, r9, r10, r11, r12, r13)
            com.moloco.sdk.publisher.MolocoAdError$ErrorType r2 = com.moloco.sdk.publisher.MolocoAdError.ErrorType.AD_LOAD_FAILED
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f r5 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f.NATIVE_AD_ORTB_RESPONSE_NULL_ERROR
            java.lang.String r7 = r1.Wja3o2vx62
            com.moloco.sdk.internal.OooO0oo r2 = com.moloco.sdk.internal.OooO.HISPj7KHQ7(r7, r2, r5)
            r3.a = r0
            r3.f6329b = r0
            r3.e = r6
            r5 = r18
            r6 = r19
            java.lang.Object r1 = r1.BsUTWEAMAI(r6, r2, r5, r3)
            if (r1 != r4) goto L_0x0031
        L_0x012e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r.DxDJysLV5r(com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r, java.lang.String, com.moloco.sdk.internal.ortb.model.OooOo0o, com.moloco.sdk.internal.publisher.OooOo0, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v16, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v2, resolved type: com.moloco.sdk.internal.publisher.OooOo0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v17, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v8, resolved type: com.moloco.sdk.acm.SJowARcXwM} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x010a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object Wja3o2vx62(com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r r10, com.moloco.sdk.acm.SJowARcXwM r11, java.lang.String r12, com.moloco.sdk.internal.publisher.C6893OooOo0 r13, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r14) {
        /*
            r10.getClass()
            boolean r0 = r14 instanceof com.moloco.sdk.internal.publisher.nativead.c$g
            if (r0 == 0) goto L_0x0016
            r0 = r14
            com.moloco.sdk.internal.publisher.nativead.c$g r0 = (com.moloco.sdk.internal.publisher.nativead.c$g) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.f = r1
            goto L_0x001b
        L_0x0016:
            com.moloco.sdk.internal.publisher.nativead.c$g r0 = new com.moloco.sdk.internal.publisher.nativead.c$g
            r0.<init>(r10, r14)
        L_0x001b:
            java.lang.Object r14 = r0.d
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x004c
            if (r2 == r4) goto L_0x003a
            if (r2 != r3) goto L_0x0032
            java.lang.Object r10 = r0.a
            com.moloco.sdk.internal.OooOOO0 r10 = (com.moloco.sdk.internal.OooOOO0) r10
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x00f1
        L_0x0032:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x003a:
            java.lang.Object r10 = r0.c
            r13 = r10
            com.moloco.sdk.internal.publisher.OooOo0 r13 = (com.moloco.sdk.internal.publisher.C6893OooOo0) r13
            java.lang.Object r10 = r0.f6328b
            r11 = r10
            com.moloco.sdk.acm.SJowARcXwM r11 = (com.moloco.sdk.acm.SJowARcXwM) r11
            java.lang.Object r10 = r0.a
            com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r r10 = (com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r) r10
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x0063
        L_0x004c:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            r0.a = r10
            r0.f6328b = r11
            r0.c = r13
            r0.f = r4
            com.moloco.sdk.internal.publisher.OooOOO r14 = r10.eyd3OXAZgV
            java.lang.String r2 = r10.Wja3o2vx62
            java.lang.Object r14 = r14.HISPj7KHQ7(r2, r12, r0)
            if (r14 != r1) goto L_0x0063
            goto L_0x0117
        L_0x0063:
            r12 = r14
            com.moloco.sdk.internal.OooOOO0 r12 = (com.moloco.sdk.internal.OooOOO0) r12
            boolean r14 = r12 instanceof com.moloco.sdk.internal.OooOO0O
            if (r14 == 0) goto L_0x010a
            r10.getClass()
            com.moloco.sdk.acm.HISPj7KHQ7 r14 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.internal.client_metrics_data.c r14 = com.moloco.sdk.internal.client_metrics_data.c.Result
            java.lang.String r14 = r14.b()
            java.lang.String r2 = "failure"
            r11.R7N8DF4OVS(r14, r2)
            com.moloco.sdk.internal.client_metrics_data.c r14 = com.moloco.sdk.internal.client_metrics_data.c.Reason
            java.lang.String r2 = r14.b()
            com.moloco.sdk.publisher.MolocoAdError$ErrorType r4 = com.moloco.sdk.publisher.MolocoAdError.ErrorType.AD_BID_PARSE_ERROR
            int r5 = r4.getErrorCode()
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r11.R7N8DF4OVS(r2, r5)
            com.moloco.sdk.internal.client_metrics_data.c r2 = com.moloco.sdk.internal.client_metrics_data.c.AdType
            java.lang.String r5 = r2.b()
            com.moloco.sdk.publisher.AdFormatType r6 = r10.SJowARcXwM
            java.lang.String r7 = r6.name()
            java.util.Locale r8 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toLowerCase(r8)
            java.lang.String r9 = "this as java.lang.String).toLowerCase(Locale.ROOT)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r9)
            r11.R7N8DF4OVS(r5, r7)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(r11)
            com.moloco.sdk.acm.DxDJysLV5r r11 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r5 = com.moloco.sdk.internal.client_metrics_data.a.LoadAdFailed
            java.lang.String r5 = r5.b()
            r11.<init>(r5)
            java.lang.String r14 = r14.b()
            int r4 = r4.getErrorCode()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r11.BsUTWEAMAI(r14, r4)
            java.lang.String r14 = r2.b()
            java.lang.String r2 = r6.name()
            java.lang.String r2 = r2.toLowerCase(r8)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r9)
            r11.BsUTWEAMAI(r14, r2)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r11)
            r11 = r12
            com.moloco.sdk.internal.OooOO0O r11 = (com.moloco.sdk.internal.OooOO0O) r11
            java.lang.Object r11 = r11.HISPj7KHQ7
            com.moloco.sdk.internal.OooO0oo r11 = (com.moloco.sdk.internal.C6860OooO0oo) r11
            r0.a = r12
            r14 = 0
            r0.f6328b = r14
            r0.c = r14
            r0.f = r3
            java.lang.Object r10 = r10.BsUTWEAMAI(r13, r11, r14, r0)
            if (r10 != r1) goto L_0x00f0
            goto L_0x0117
        L_0x00f0:
            r10 = r12
        L_0x00f1:
            java.lang.Exception r11 = new java.lang.Exception
            com.moloco.sdk.internal.OooOO0O r10 = (com.moloco.sdk.internal.OooOO0O) r10
            java.lang.Object r10 = r10.HISPj7KHQ7
            com.moloco.sdk.internal.OooO0oo r10 = (com.moloco.sdk.internal.C6860OooO0oo) r10
            java.lang.String r10 = r10.toString()
            r11.<init>(r10)
            kotlin.Result$Failure r10 = kotlin.Wja3o2vx62.HISPj7KHQ7(r11)
            java.lang.Object r10 = kotlin.Result.m4391constructorimpl(r10)
        L_0x0108:
            r1 = r10
            goto L_0x0117
        L_0x010a:
            boolean r10 = r12 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r10 == 0) goto L_0x0118
            com.moloco.sdk.internal.OooOO0o r12 = (com.moloco.sdk.internal.C6861OooOO0o) r12
            java.lang.Object r10 = r12.HISPj7KHQ7
            java.lang.Object r10 = kotlin.Result.m4391constructorimpl(r10)
            goto L_0x0108
        L_0x0117:
            return r1
        L_0x0118:
            kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException
            r10.<init>()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r.Wja3o2vx62(com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r, com.moloco.sdk.acm.SJowARcXwM, java.lang.String, com.moloco.sdk.internal.publisher.OooOo0, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x018f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object eyd3OXAZgV(com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r r16, com.moloco.sdk.internal.publisher.nativead.model.SJowARcXwM r17, long r18, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r20) {
        /*
            r0 = r16
            r1 = r17
            r2 = r20
            r16.getClass()
            boolean r3 = r2 instanceof com.moloco.sdk.internal.publisher.nativead.c$c
            if (r3 == 0) goto L_0x001c
            r3 = r2
            com.moloco.sdk.internal.publisher.nativead.c$c r3 = (com.moloco.sdk.internal.publisher.nativead.c$c) r3
            int r4 = r3.f
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x001c
            int r4 = r4 - r5
            r3.f = r4
            goto L_0x0021
        L_0x001c:
            com.moloco.sdk.internal.publisher.nativead.c$c r3 = new com.moloco.sdk.internal.publisher.nativead.c$c
            r3.<init>(r0, r2)
        L_0x0021:
            java.lang.Object r2 = r3.d
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r3.f
            r6 = 1
            java.lang.String r7 = "this as java.lang.String).toLowerCase(Locale.ROOT)"
            if (r5 == 0) goto L_0x0049
            if (r5 != r6) goto L_0x0041
            java.lang.Object r0 = r3.c
            com.moloco.sdk.acm.SJowARcXwM r0 = (com.moloco.sdk.acm.SJowARcXwM) r0
            java.lang.Object r1 = r3.f6324b
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r3 = r3.a
            com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r r3 = (com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r5 = r0
            r0 = r3
            goto L_0x00d6
        L_0x0041:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0049:
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            com.moloco.sdk.internal.services.OooO0o r2 = r0.R7N8DF4OVS
            r2.getClass()
            long r8 = java.lang.System.currentTimeMillis()
            long r10 = java.lang.System.currentTimeMillis()
            long r10 = r10 - r8
            long r8 = oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7.R7N8DF4OVS(r18)
            long r8 = r8 - r10
            r10 = 0
            int r2 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r2 >= 0) goto L_0x0066
            r8 = r10
        L_0x0066:
            kotlin.time.DurationUnit r2 = kotlin.time.DurationUnit.MILLISECONDS
            long r8 = oOOO0O0O.oO0oOo0.C8328eyd3OXAZgV.SJowARcXwM(r8, r2)
            java.util.List r2 = r1.HISPj7KHQ7
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x0077:
            boolean r10 = r2.hasNext()
            if (r10 == 0) goto L_0x0089
            java.lang.Object r10 = r2.next()
            boolean r11 = r10 instanceof com.moloco.sdk.internal.publisher.nativead.model.DxDJysLV5r
            if (r11 == 0) goto L_0x0077
            r5.add(r10)
            goto L_0x0077
        L_0x0089:
            boolean r2 = r5.isEmpty()
            r2 = r2 ^ r6
            if (r2 == 0) goto L_0x0093
            java.lang.String r2 = "video"
            goto L_0x0095
        L_0x0093:
            java.lang.String r2 = "image"
        L_0x0095:
            com.moloco.sdk.acm.HISPj7KHQ7 r5 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.internal.client_metrics_data.d r5 = com.moloco.sdk.internal.client_metrics_data.d.NativePrepareAd
            java.lang.String r5 = r5.b()
            com.moloco.sdk.acm.SJowARcXwM r5 = com.moloco.sdk.acm.HISPj7KHQ7.OooO(r5)
            com.moloco.sdk.acm.DxDJysLV5r r10 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r11 = com.moloco.sdk.internal.client_metrics_data.a.NativeAdLoadAdAttempted
            java.lang.String r11 = r11.b()
            r10.<init>(r11)
            com.moloco.sdk.internal.client_metrics_data.c r11 = com.moloco.sdk.internal.client_metrics_data.c.AdType
            java.lang.String r11 = r11.b()
            java.util.Locale r12 = java.util.Locale.ROOT
            java.lang.String r12 = r2.toLowerCase(r12)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r12, r7)
            r10.BsUTWEAMAI(r11, r12)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r10)
            r3.a = r0
            r3.f6324b = r2
            r3.c = r5
            r3.f = r6
            java.util.List r1 = r1.HISPj7KHQ7
            java.lang.Object r1 = r0.R7N8DF4OVS(r1, r8, r3)
            if (r1 != r4) goto L_0x00d3
            goto L_0x01f3
        L_0x00d3:
            r15 = r2
            r2 = r1
            r1 = r15
        L_0x00d6:
            com.moloco.sdk.internal.OooOOO0 r2 = (com.moloco.sdk.internal.OooOOO0) r2
            boolean r3 = r2 instanceof com.moloco.sdk.internal.OooOO0O
            if (r3 == 0) goto L_0x018f
            com.moloco.sdk.internal.MolocoLogger r8 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "NativeAd load failed: "
            r3.<init>(r4)
            com.moloco.sdk.internal.OooOO0O r2 = (com.moloco.sdk.internal.OooOO0O) r2
            java.lang.Object r4 = r2.HISPj7KHQ7
            com.moloco.sdk.internal.publisher.nativead.parser.b r4 = (com.moloco.sdk.internal.publisher.nativead.parser.b) r4
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7 r4 = r4.b()
            r3.append(r4)
            java.lang.String r10 = r3.toString()
            r13 = 12
            r14 = 0
            java.lang.String r9 = "NativeAdLoader"
            r11 = 0
            r12 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r8, r9, r10, r11, r12, r13, r14)
            r0.getClass()
            com.moloco.sdk.acm.HISPj7KHQ7 r0 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.acm.DxDJysLV5r r0 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r3 = com.moloco.sdk.internal.client_metrics_data.a.NativeLoadAd
            java.lang.String r3 = r3.b()
            r0.<init>(r3)
            com.moloco.sdk.internal.client_metrics_data.c r3 = com.moloco.sdk.internal.client_metrics_data.c.Result
            java.lang.String r4 = r3.b()
            java.lang.String r6 = "failure"
            r0.BsUTWEAMAI(r4, r6)
            com.moloco.sdk.internal.client_metrics_data.c r4 = com.moloco.sdk.internal.client_metrics_data.c.AdType
            java.lang.String r8 = r4.b()
            java.util.Locale r9 = java.util.Locale.ROOT
            java.lang.String r10 = r1.toLowerCase(r9)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r7)
            r0.BsUTWEAMAI(r8, r10)
            com.moloco.sdk.internal.client_metrics_data.c r8 = com.moloco.sdk.internal.client_metrics_data.c.Reason
            java.lang.String r10 = r8.b()
            java.lang.Object r2 = r2.HISPj7KHQ7
            com.moloco.sdk.internal.publisher.nativead.parser.b r2 = (com.moloco.sdk.internal.publisher.nativead.parser.b) r2
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7 r11 = r2.b()
            java.lang.String r11 = r11.a()
            r0.BsUTWEAMAI(r10, r11)
            int r10 = r2.a()
            java.lang.String r10 = java.lang.String.valueOf(r10)
            java.lang.String r11 = "asset_id"
            r0.BsUTWEAMAI(r11, r10)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r0)
            java.lang.String r0 = r3.b()
            r5.R7N8DF4OVS(r0, r6)
            java.lang.String r0 = r4.b()
            java.lang.String r1 = r1.toLowerCase(r9)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r7)
            r5.R7N8DF4OVS(r0, r1)
            java.lang.String r0 = r8.b()
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7 r1 = r2.b()
            java.lang.String r1 = r1.a()
            r5.R7N8DF4OVS(r0, r1)
            int r0 = r2.a()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r5.R7N8DF4OVS(r11, r0)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(r5)
            com.moloco.sdk.internal.OooOO0O r0 = new com.moloco.sdk.internal.OooOO0O
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7 r1 = r2.b()
            r0.<init>(r1)
        L_0x018d:
            r4 = r0
            goto L_0x01f3
        L_0x018f:
            boolean r3 = r2 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r3 == 0) goto L_0x01f4
            com.moloco.sdk.internal.MolocoLogger r8 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r13 = 12
            r14 = 0
            java.lang.String r9 = "NativeAdLoader"
            java.lang.String r10 = "NativeAd load successfully parsed and loaded all assets"
            r11 = 0
            r12 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r8, r9, r10, r11, r12, r13, r14)
            r0.getClass()
            com.moloco.sdk.acm.HISPj7KHQ7 r0 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7
            com.moloco.sdk.acm.DxDJysLV5r r0 = new com.moloco.sdk.acm.DxDJysLV5r
            com.moloco.sdk.internal.client_metrics_data.a r3 = com.moloco.sdk.internal.client_metrics_data.a.NativeLoadAd
            java.lang.String r3 = r3.b()
            r0.<init>(r3)
            com.moloco.sdk.internal.client_metrics_data.c r3 = com.moloco.sdk.internal.client_metrics_data.c.Result
            java.lang.String r4 = r3.b()
            java.lang.String r6 = "success"
            r0.BsUTWEAMAI(r4, r6)
            com.moloco.sdk.internal.client_metrics_data.c r4 = com.moloco.sdk.internal.client_metrics_data.c.AdType
            java.lang.String r8 = r4.b()
            java.util.Locale r9 = java.util.Locale.ROOT
            java.lang.String r10 = r1.toLowerCase(r9)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r7)
            r0.BsUTWEAMAI(r8, r10)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(r0)
            java.lang.String r0 = r3.b()
            r5.R7N8DF4OVS(r0, r6)
            java.lang.String r0 = r4.b()
            java.lang.String r1 = r1.toLowerCase(r9)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r7)
            r5.R7N8DF4OVS(r0, r1)
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(r5)
            com.moloco.sdk.internal.OooOO0o r0 = new com.moloco.sdk.internal.OooOO0o
            com.moloco.sdk.internal.OooOO0o r2 = (com.moloco.sdk.internal.C6861OooOO0o) r2
            java.lang.Object r1 = r2.HISPj7KHQ7
            r0.<init>(r1)
            goto L_0x018d
        L_0x01f3:
            return r4
        L_0x01f4:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r.eyd3OXAZgV(com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r, com.moloco.sdk.internal.publisher.nativead.model.SJowARcXwM, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final Object BsUTWEAMAI(C6893OooOo0 oooOo0, C6860OooO0oo oooO0oo, C6877OooOo0o oooOo0o, ContinuationImpl continuationImpl) {
        this.OooO00o.getClass();
        int i = C8374OooOooO.HISPj7KHQ7;
        Object OooO0Oo = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(C8562OooO0oo.HISPj7KHQ7, new c$d(oooOo0, oooO0oo, oooOo0o, (C9872eyd3OXAZgV<? super c$d>) null), continuationImpl);
        return OooO0Oo == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO0Oo : Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7(com.moloco.sdk.internal.ortb.model.C6877OooOo0o r21, com.moloco.sdk.internal.publisher.nativead.model.SJowARcXwM r22, com.moloco.sdk.internal.publisher.C6893OooOo0 r23, long r24, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r26) {
        /*
            r20 = this;
            r6 = r20
            r0 = r24
            r2 = r26
            boolean r3 = r2 instanceof com.moloco.sdk.internal.publisher.nativead.c$e
            if (r3 == 0) goto L_0x001a
            r3 = r2
            com.moloco.sdk.internal.publisher.nativead.c$e r3 = (com.moloco.sdk.internal.publisher.nativead.c$e) r3
            int r4 = r3.f
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r4 & r5
            if (r7 == 0) goto L_0x001a
            int r4 = r4 - r5
            r3.f = r4
        L_0x0018:
            r7 = r3
            goto L_0x0020
        L_0x001a:
            com.moloco.sdk.internal.publisher.nativead.c$e r3 = new com.moloco.sdk.internal.publisher.nativead.c$e
            r3.<init>(r6, r2)
            goto L_0x0018
        L_0x0020:
            java.lang.Object r2 = r7.d
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r7.f
            r9 = 3
            r10 = 2
            r11 = 1
            if (r3 == 0) goto L_0x0060
            if (r3 == r11) goto L_0x004b
            if (r3 == r10) goto L_0x0042
            if (r3 != r9) goto L_0x003a
            java.lang.Object r0 = r7.a
            com.moloco.sdk.internal.OooO0oo r0 = (com.moloco.sdk.internal.C6860OooO0oo) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            goto L_0x011c
        L_0x003a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0042:
            java.lang.Object r0 = r7.a
            com.moloco.sdk.internal.OooO0oo r0 = (com.moloco.sdk.internal.C6860OooO0oo) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            goto L_0x00e8
        L_0x004b:
            java.lang.Object r0 = r7.c
            com.moloco.sdk.internal.publisher.OooOo0 r0 = (com.moloco.sdk.internal.publisher.C6893OooOo0) r0
            java.lang.Object r1 = r7.f6326b
            com.moloco.sdk.internal.ortb.model.OooOo0o r1 = (com.moloco.sdk.internal.ortb.model.C6877OooOo0o) r1
            java.lang.Object r3 = r7.a
            com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r r3 = (com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r19 = r1
            r1 = r0
            r0 = r19
            goto L_0x009f
        L_0x0060:
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            com.moloco.sdk.internal.MolocoLogger r12 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.String r2 = "nativeAd load has "
            java.lang.String r3 = " to load the ad"
            java.lang.String r14 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0oO(r2, r3, r0)
            r15 = 0
            r16 = 0
            java.lang.String r13 = "NativeAdLoader"
            r17 = 12
            r18 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r12, r13, r14, r15, r16, r17, r18)
            com.moloco.sdk.internal.publisher.HISPj7KHQ7 r2 = r6.BsUTWEAMAI
            long r12 = r2.HISPj7KHQ7(r0)
            com.moloco.sdk.internal.publisher.nativead.c$f r14 = new com.moloco.sdk.internal.publisher.nativead.c$f
            r5 = 0
            r0 = r14
            r1 = r20
            r2 = r22
            r3 = r12
            r0.<init>(r1, r2, r3, r5)
            r7.a = r6
            r0 = r21
            r7.f6326b = r0
            r1 = r23
            r7.c = r1
            r7.f = r11
            java.lang.Object r2 = kotlinx.coroutines.HISPj7KHQ7.OooO0oO(r12, r14, r7)
            if (r2 != r8) goto L_0x009e
            return r8
        L_0x009e:
            r3 = r6
        L_0x009f:
            com.moloco.sdk.internal.OooOOO0 r2 = (com.moloco.sdk.internal.OooOOO0) r2
            com.moloco.sdk.internal.MolocoLogger r4 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r11 = "Handling native ad load result: "
            r5.<init>(r11)
            r5.append(r2)
            java.lang.String r13 = r5.toString()
            r14 = 0
            r15 = 0
            java.lang.String r12 = "NativeAdLoader"
            r16 = 12
            r17 = 0
            r11 = r4
            com.moloco.sdk.internal.MolocoLogger.info$default(r11, r12, r13, r14, r15, r16, r17)
            r5 = 0
            if (r2 != 0) goto L_0x00fa
            r14 = 0
            r15 = 0
            java.lang.String r12 = "NativeAdLoader"
            java.lang.String r13 = "Native ad load timeout"
            r16 = 12
            r17 = 0
            r11 = r4
            com.moloco.sdk.internal.MolocoLogger.warn$default(r11, r12, r13, r14, r15, r16, r17)
            java.lang.String r2 = r3.Wja3o2vx62
            com.moloco.sdk.publisher.MolocoAdError$ErrorType r4 = com.moloco.sdk.publisher.MolocoAdError.ErrorType.AD_LOAD_TIMEOUT_ERROR
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.NATIVE_AD_LOAD_INTERNAL_TIMEOUT_ERROR
            com.moloco.sdk.internal.OooO0oo r2 = com.moloco.sdk.internal.OooO.HISPj7KHQ7(r2, r4, r9)
            r7.a = r2
            r7.f6326b = r5
            r7.c = r5
            r7.f = r10
            java.lang.Object r0 = r3.BsUTWEAMAI(r1, r2, r0, r7)
            if (r0 != r8) goto L_0x00e7
            return r8
        L_0x00e7:
            r0 = r2
        L_0x00e8:
            java.lang.Exception r1 = new java.lang.Exception
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r1)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
            goto L_0x013a
        L_0x00fa:
            boolean r4 = r2 instanceof com.moloco.sdk.internal.OooOO0O
            if (r4 == 0) goto L_0x012e
            java.lang.String r4 = r3.Wja3o2vx62
            com.moloco.sdk.publisher.MolocoAdError$ErrorType r10 = com.moloco.sdk.publisher.MolocoAdError.ErrorType.AD_LOAD_FAILED
            com.moloco.sdk.internal.OooOO0O r2 = (com.moloco.sdk.internal.OooOO0O) r2
            java.lang.Object r2 = r2.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7 r2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7) r2
            com.moloco.sdk.internal.OooO0oo r2 = com.moloco.sdk.internal.OooO.HISPj7KHQ7(r4, r10, r2)
            r7.a = r2
            r7.f6326b = r5
            r7.c = r5
            r7.f = r9
            java.lang.Object r0 = r3.BsUTWEAMAI(r1, r2, r0, r7)
            if (r0 != r8) goto L_0x011b
            return r8
        L_0x011b:
            r0 = r2
        L_0x011c:
            java.lang.Exception r1 = new java.lang.Exception
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r1)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
            goto L_0x013a
        L_0x012e:
            boolean r0 = r2 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r0 == 0) goto L_0x013b
            com.moloco.sdk.internal.OooOO0o r2 = (com.moloco.sdk.internal.C6861OooOO0o) r2
            java.lang.Object r0 = r2.HISPj7KHQ7
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
        L_0x013a:
            return r0
        L_0x013b:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r.HISPj7KHQ7(com.moloco.sdk.internal.ortb.model.OooOo0o, com.moloco.sdk.internal.publisher.nativead.model.SJowARcXwM, com.moloco.sdk.internal.publisher.OooOo0, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object R7N8DF4OVS(java.util.List r8, long r9, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.moloco.sdk.internal.publisher.nativead.c$k
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.moloco.sdk.internal.publisher.nativead.c$k r0 = (com.moloco.sdk.internal.publisher.nativead.c$k) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.c = r1
            goto L_0x0018
        L_0x0013:
            com.moloco.sdk.internal.publisher.nativead.c$k r0 = new com.moloco.sdk.internal.publisher.nativead.c$k
            r0.<init>(r7, r11)
        L_0x0018:
            java.lang.Object r11 = r0.a
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.c
            r3 = 1
            if (r2 == 0) goto L_0x002f
            if (r2 != r3) goto L_0x0027
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x003d
        L_0x0027:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x002f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            r0.c = r3
            android.content.Context r11 = r7.HISPj7KHQ7
            java.lang.Object r11 = oOOO0O0O.o0OoooOo.C5505OooOOO0.OooOoO0(r11, r8, r9, r0)
            if (r11 != r1) goto L_0x003d
            return r1
        L_0x003d:
            com.moloco.sdk.internal.OooOOO0 r11 = (com.moloco.sdk.internal.OooOOO0) r11
            boolean r8 = r11 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r8 == 0) goto L_0x004d
            com.moloco.sdk.internal.OooOO0o r8 = new com.moloco.sdk.internal.OooOO0o
            com.moloco.sdk.internal.OooOO0o r11 = (com.moloco.sdk.internal.C6861OooOO0o) r11
            java.lang.Object r9 = r11.HISPj7KHQ7
            r8.<init>(r9)
            goto L_0x006c
        L_0x004d:
            boolean r8 = r11 instanceof com.moloco.sdk.internal.OooOO0O
            if (r8 == 0) goto L_0x006d
            com.moloco.sdk.internal.MolocoLogger r0 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            com.moloco.sdk.internal.OooOO0O r11 = (com.moloco.sdk.internal.OooOO0O) r11
            java.lang.Object r8 = r11.HISPj7KHQ7
            r3 = r8
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            r5 = 8
            r6 = 0
            java.lang.String r1 = "NativeAdLoader"
            java.lang.String r2 = "NativeAd prepareAssets failed"
            r4 = 0
            com.moloco.sdk.internal.MolocoLogger.error$default(r0, r1, r2, r3, r4, r5, r6)
            com.moloco.sdk.internal.OooOO0O r8 = new com.moloco.sdk.internal.OooOO0O
            java.lang.Object r9 = r11.HISPj7KHQ7
            r8.<init>(r9)
        L_0x006c:
            return r8
        L_0x006d:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r.R7N8DF4OVS(java.util.List, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object cWbN6pumKk(java.lang.String r11, com.moloco.sdk.acm.SJowARcXwM r12, com.moloco.sdk.internal.publisher.OooO0O0 r13, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.moloco.sdk.internal.publisher.nativead.c$i
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.moloco.sdk.internal.publisher.nativead.c$i r0 = (com.moloco.sdk.internal.publisher.nativead.c$i) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.c = r1
            goto L_0x0018
        L_0x0013:
            com.moloco.sdk.internal.publisher.nativead.c$i r0 = new com.moloco.sdk.internal.publisher.nativead.c$i
            r0.<init>(r10, r14)
        L_0x0018:
            java.lang.Object r14 = r0.a
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.c
            r3 = 1
            if (r2 == 0) goto L_0x002f
            if (r2 != r3) goto L_0x0027
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x004f
        L_0x0027:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x002f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            com.moloco.sdk.acm.db.HISPj7KHQ7 r14 = r10.OooO00o
            r14.getClass()
            kotlinx.coroutines.eyd3OXAZgV r14 = oOOO0O0O.oO0oOoO0.C8374OooOooO.HISPj7KHQ7()
            com.moloco.sdk.internal.publisher.nativead.c$j r2 = new com.moloco.sdk.internal.publisher.nativead.c$j
            r9 = 0
            r4 = r2
            r5 = r10
            r6 = r12
            r7 = r11
            r8 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            r0.c = r3
            java.lang.Object r14 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r14, r2, r0)
            if (r14 != r1) goto L_0x004f
            return r1
        L_0x004f:
            kotlin.Result r14 = (kotlin.Result) r14
            java.lang.Object r11 = r14.m4400unboximpl()
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.nativead.DxDJysLV5r.cWbN6pumKk(java.lang.String, com.moloco.sdk.acm.SJowARcXwM, com.moloco.sdk.internal.publisher.OooO0O0, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
