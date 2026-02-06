package com.inmobi.unifiedId;

import android.content.Context;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.commons.core.configs.SignalsConfig;
import com.inmobi.media.C5770ca;
import com.inmobi.media.C5781d6;
import com.inmobi.media.C5796e6;
import com.inmobi.media.C5862ic;
import com.inmobi.media.C5922mc;
import com.inmobi.media.C6030u5;
import com.inmobi.media.C6085y4;
import com.inmobi.media.J2;
import com.inmobi.media.Jc;
import com.inmobi.media.K2;
import com.inmobi.media.Kb;
import com.inmobi.media.Nc;
import com.inmobi.media.Pc;
import com.inmobi.media.V4;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import oOOO0O0O.o0oo0OOO.C6520OooO00o;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class InMobiUnifiedIdService {
    @NotNull
    public static final InMobiUnifiedIdService INSTANCE = new InMobiUnifiedIdService();
    public static final AtomicBoolean a = new AtomicBoolean();

    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0082, code lost:
        if (r4.length() != 0) goto L_0x0085;
     */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(com.inmobi.unifiedId.InMobiUnifiedIdInterface r14) {
        /*
            org.json.JSONObject r0 = com.inmobi.media.C6030u5.b()
            r1 = 0
            r2 = 1
            r3 = 0
            java.lang.String r4 = "ufids"
            if (r0 != 0) goto L_0x000d
            goto L_0x006b
        L_0x000d:
            boolean r5 = r0.has(r4)     // Catch:{ JSONException -> 0x006b }
            if (r5 == 0) goto L_0x0018
            org.json.JSONArray r5 = r0.getJSONArray(r4)     // Catch:{ JSONException -> 0x006b }
            goto L_0x0019
        L_0x0018:
            r5 = r3
        L_0x0019:
            if (r5 == 0) goto L_0x006b
            int r5 = r5.length()
            if (r5 != 0) goto L_0x0022
            goto L_0x006b
        L_0x0022:
            boolean r5 = r0.has(r4)     // Catch:{ JSONException -> 0x004e }
            if (r5 == 0) goto L_0x004c
            org.json.JSONArray r5 = r0.getJSONArray(r4)     // Catch:{ JSONException -> 0x004e }
            int r6 = r5.length()     // Catch:{ JSONException -> 0x004e }
            r7 = r1
            r8 = r2
        L_0x0032:
            if (r7 >= r6) goto L_0x0052
            org.json.JSONObject r9 = r5.getJSONObject(r7)     // Catch:{ JSONException -> 0x004f }
            long r10 = java.lang.System.currentTimeMillis()     // Catch:{ JSONException -> 0x004f }
            java.lang.String r12 = "expiry"
            long r12 = r9.getLong(r12)     // Catch:{ JSONException -> 0x004f }
            int r9 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r9 > 0) goto L_0x0048
            r9 = r2
            goto L_0x0049
        L_0x0048:
            r9 = r1
        L_0x0049:
            r8 = r8 & r9
            int r7 = r7 + r2
            goto L_0x0032
        L_0x004c:
            r8 = r2
            goto L_0x0052
        L_0x004e:
            r8 = r2
        L_0x004f:
            java.util.Objects.toString(r0)
        L_0x0052:
            if (r8 != 0) goto L_0x006b
            org.json.JSONObject r0 = com.inmobi.media.Nc.a
            if (r14 == 0) goto L_0x005d
            java.util.LinkedHashSet r0 = com.inmobi.media.Nc.f4393b
            r0.add(r14)
        L_0x005d:
            boolean r0 = com.inmobi.media.Nc.b()
            if (r0 == 0) goto L_0x0067
            java.util.Objects.toString(r14)
            goto L_0x00b0
        L_0x0067:
            com.inmobi.media.Nc.d()
            goto L_0x00b0
        L_0x006b:
            if (r14 == 0) goto L_0x00b0
            if (r0 != 0) goto L_0x0070
            goto L_0x0084
        L_0x0070:
            boolean r5 = r0.has(r4)     // Catch:{ JSONException -> 0x0084 }
            if (r5 == 0) goto L_0x007b
            org.json.JSONArray r4 = r0.getJSONArray(r4)     // Catch:{ JSONException -> 0x0084 }
            goto L_0x007c
        L_0x007b:
            r4 = r3
        L_0x007c:
            if (r4 == 0) goto L_0x0084
            int r4 = r4.length()
            if (r4 != 0) goto L_0x0085
        L_0x0084:
            r1 = r2
        L_0x0085:
            if (r1 == 0) goto L_0x00ad
            java.util.concurrent.atomic.AtomicBoolean r0 = a
            boolean r0 = r0.get()
            if (r0 == 0) goto L_0x00a2
            java.util.LinkedHashSet r0 = com.inmobi.media.Nc.f4393b
            r0.add(r14)
            boolean r0 = com.inmobi.media.Nc.b()
            if (r0 == 0) goto L_0x009e
            java.util.Objects.toString(r14)
            goto L_0x00b0
        L_0x009e:
            com.inmobi.media.Nc.d()
            goto L_0x00b0
        L_0x00a2:
            java.lang.Error r0 = new java.lang.Error
            java.lang.String r1 = "Push api needs to called prior to fetch"
            r0.<init>(r1)
            com.inmobi.media.Pc.a(r14, r3, r0)
            goto L_0x00b0
        L_0x00ad:
            com.inmobi.media.Pc.a(r14, r0, r3)
        L_0x00b0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.unifiedId.InMobiUnifiedIdService.a(com.inmobi.unifiedId.InMobiUnifiedIdInterface):void");
    }

    public static final void b(InMobiUnifiedIdInterface inMobiUnifiedIdInterface) {
        fetchUnifiedIdsInternal$media_release(inMobiUnifiedIdInterface);
    }

    public static final void fetchUnifiedIds(@Nullable InMobiUnifiedIdInterface inMobiUnifiedIdInterface) {
        if (Kb.q()) {
            Kb.a((Runnable) new C6573cWbN6pumKk(inMobiUnifiedIdInterface, 18));
            return;
        }
        throw new SdkNotInitializedException("InMobiUnifiedIdService");
    }

    public static final void fetchUnifiedIdsInternal$media_release(@Nullable InMobiUnifiedIdInterface inMobiUnifiedIdInterface) {
        boolean z;
        HashMap hashMap = new HashMap();
        C5862ic icVar = C5862ic.a;
        C5862ic.b("FetchApiInvoked", hashMap, C5922mc.SDK);
        LinkedHashMap linkedHashMap = K2.a;
        boolean isEnabled = ((SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", (J2) null)).getUnifiedIdServiceConfig().isEnabled();
        if (!isEnabled) {
            reset();
        }
        if (!isEnabled) {
            Pc.a(inMobiUnifiedIdInterface, (JSONObject) null, new Error(InMobiUnifiedIdInterface.UNIFIED_SERVICE_IS_NOT_ENABLED));
            return;
        }
        Boolean c = Jc.a.c();
        boolean booleanValue = c != null ? c.booleanValue() : true;
        if (booleanValue) {
            reset();
        }
        if (booleanValue) {
            Pc.a(inMobiUnifiedIdInterface, (JSONObject) null, new Error(InMobiUnifiedIdInterface.USER_HAS_OPTED_OUT));
            return;
        }
        Boolean bool = C5770ca.f4474b;
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            Context d = Kb.d();
            if (d != null) {
                ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
                C5770ca.f4474b = Boolean.valueOf(C5781d6.a(d, "user_info_store").a.getBoolean("user_age_restricted", false));
            }
            Boolean bool2 = C5770ca.f4474b;
            z = bool2 != null ? bool2.booleanValue() : false;
        }
        if (z) {
            Pc.a(inMobiUnifiedIdInterface, (JSONObject) null, new Error(InMobiUnifiedIdInterface.USER_HAS_AGE_RESTRICTION));
            return;
        }
        synchronized (Nc.class) {
            try {
                if (Nc.b()) {
                    if (inMobiUnifiedIdInterface != null) {
                        Nc.f4393b.add(inMobiUnifiedIdInterface);
                    }
                    if (Nc.b()) {
                        Objects.toString(inMobiUnifiedIdInterface);
                    } else {
                        Nc.d();
                    }
                } else {
                    a(inMobiUnifiedIdInterface);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void isPushCalled$annotations() {
    }

    public static final void push(@Nullable InMobiUserDataModel inMobiUserDataModel) {
        Objects.toString(inMobiUserDataModel);
        if (Kb.q()) {
            Kb.a((Runnable) new C6573cWbN6pumKk(inMobiUserDataModel, 17));
            return;
        }
        throw new SdkNotInitializedException("InMobiUnifiedIdService");
    }

    public static final void reset() {
        if (Kb.q()) {
            Kb.a((Runnable) new C6520OooO00o(6));
            return;
        }
        throw new SdkNotInitializedException("InMobiUnifiedIdService");
    }

    @NotNull
    public final AtomicBoolean isPushCalled() {
        return a;
    }

    public static final void a(InMobiUserDataModel inMobiUserDataModel) {
        boolean z;
        InMobiUserDataModel inMobiUserDataModel2;
        Objects.toString(inMobiUserDataModel);
        LinkedHashMap linkedHashMap = K2.a;
        boolean isEnabled = ((SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", (J2) null)).getUnifiedIdServiceConfig().isEnabled();
        if (!isEnabled) {
            reset();
        }
        if (isEnabled) {
            Boolean c = Jc.a.c();
            boolean booleanValue = c != null ? c.booleanValue() : true;
            if (booleanValue) {
                reset();
            }
            if (!booleanValue) {
                Boolean bool = C5770ca.f4474b;
                boolean z2 = false;
                if (bool != null) {
                    z = bool.booleanValue();
                } else {
                    Context d = Kb.d();
                    if (d != null) {
                        ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
                        C5770ca.f4474b = Boolean.valueOf(C5781d6.a(d, "user_info_store").a.getBoolean("user_age_restricted", false));
                    }
                    Boolean bool2 = C5770ca.f4474b;
                    z = bool2 != null ? bool2.booleanValue() : false;
                }
                if (!z) {
                    if (inMobiUserDataModel == null && C6085y4.a == null) {
                        z2 = true;
                    } else if (!(inMobiUserDataModel == null || (inMobiUserDataModel2 = C6085y4.a) == null)) {
                        z2 = inMobiUserDataModel.equals(inMobiUserDataModel2);
                    }
                    if (!z2 || !a.get()) {
                        synchronized (C6085y4.class) {
                            Objects.toString(C6085y4.a);
                            Objects.toString(inMobiUserDataModel);
                            C6085y4.a = inMobiUserDataModel;
                        }
                        a.set(true);
                        Nc.c();
                    }
                }
            }
        }
    }

    public static final void a() {
        a.set(false);
        synchronized (C6085y4.class) {
            Objects.toString(C6085y4.a);
            C6085y4.a = null;
        }
        Nc.e();
        C6030u5.b((JSONObject) null);
        C6030u5.a((JSONObject) null);
        C6030u5.d = false;
        C6030u5.c = false;
    }
}
