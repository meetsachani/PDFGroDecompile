package com.grow.common.utilities.debug.auto;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Keep;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.grow.common.utilities.debug.AdDebugReporter;
import com.grow.common.utilities.debug.SessionTracker;
import com.grow.common.utilities.debug.collector.InternetConnectivityTracker;
import com.grow.common.utilities.debug.model.AdDebugInfo;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0OooOO.C8023BsUTWEAMAI;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class AdAutoLogger implements Application.ActivityLifecycleCallbacks {
    @NotNull
    public static final AdAutoLogger INSTANCE = new AdAutoLogger();
    @NotNull
    private static final String TAG = "AdAutoLogger";
    @NotNull
    private static final Map<String, List<String>> activityPlacements = new LinkedHashMap();
    private static boolean isInitialized;
    private static long lastBackgroundTime;
    @NotNull
    private static final AtomicInteger placementCounter = new AtomicInteger(0);
    private static long screenStartTime;
    private static long totalBackgroundTime;
    private static long totalScreenTime;

    private AdAutoLogger() {
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0047, code lost:
        if (r1.equals(r5) == false) goto L_0x007a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0050, code lost:
        if (r1.equals("ADAPTIVE_BANNER") == false) goto L_0x007a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0059, code lost:
        if (r1.equals("REWARDED") == false) goto L_0x007a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0062, code lost:
        if (r1.equals("SQUARE_BANNER") == false) goto L_0x007a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x006b, code lost:
        if (r1.equals("INTERSTITIAL") == false) goto L_0x007a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x006e, code lost:
        r1 = "FULLSCREEN";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0070, code lost:
        r5 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x007a, code lost:
        r5 = "INLINE";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0084, code lost:
        if (r7 < 0) goto L_0x008a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0086, code lost:
        if (r7 >= 4) goto L_0x008a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0088, code lost:
        r8 = "TOP";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x008a, code lost:
        r8 = "BOTTOM";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x008e, code lost:
        if (r7 <= 20) goto L_0x0091;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0093, code lost:
        if (4 > r7) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0097, code lost:
        if (r7 >= 21) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0099, code lost:
        r8 = "MIDDLE";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00a2, code lost:
        if (oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r6, "banner", true) == false) goto L_0x00ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00aa, code lost:
        if (oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r4, com.ironsource.d9.h.Z, true) == false) goto L_0x00ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00b1, code lost:
        if (oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r6, "banner", true) == false) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00b4, code lost:
        r15 = calculatePriority(r6, r7, r4);
        com.grow.common.utilities.debug.AdDebugReporter.registerPlacement$default(com.grow.common.utilities.debug.AdDebugReporter.INSTANCE, r17, generatePlacementName(r4, r6, r7), r18, r5, r19, r20, r8, (java.util.Map) null, r15, 128, (java.lang.Object) null);
        r14.add(r13);
        oOOO0O0O.o00O00O.HISPj7KHQ7.DxDJysLV5r("Auto-registered placement: " + r13 + " (priority: " + r15 + ")");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0040, code lost:
        if (r1.equals("APP_OPEN") == false) goto L_0x007a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void autoRegisterPlacement(java.lang.String r17, java.lang.String r18, java.lang.String r19, int r20) {
        /*
            r16 = this;
            r0 = r16
            r13 = r17
            r4 = r18
            r6 = r19
            r7 = r20
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r1 = activityPlacements
            java.lang.Object r2 = r1.get(r4)
            if (r2 != 0) goto L_0x001a
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.put(r4, r2)
        L_0x001a:
            r14 = r2
            java.util.List r14 = (java.util.List) r14
            boolean r1 = r14.contains(r13)
            if (r1 != 0) goto L_0x00ef
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r1 = r6.toUpperCase(r1)
            java.lang.String r2 = "toUpperCase(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            int r2 = r1.hashCode()
            java.lang.String r3 = "INLINE"
            java.lang.String r5 = "BANNER"
            switch(r2) {
                case -1999289321: goto L_0x0072;
                case -1372958932: goto L_0x0065;
                case -844457842: goto L_0x005c;
                case 543046670: goto L_0x0053;
                case 786077973: goto L_0x004a;
                case 1951953708: goto L_0x0043;
                case 1979871688: goto L_0x003a;
                default: goto L_0x0039;
            }
        L_0x0039:
            goto L_0x007a
        L_0x003a:
            java.lang.String r2 = "APP_OPEN"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x006e
            goto L_0x007a
        L_0x0043:
            boolean r1 = r1.equals(r5)
            if (r1 != 0) goto L_0x0081
            goto L_0x007a
        L_0x004a:
            java.lang.String r2 = "ADAPTIVE_BANNER"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0081
            goto L_0x007a
        L_0x0053:
            java.lang.String r2 = "REWARDED"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x006e
            goto L_0x007a
        L_0x005c:
            java.lang.String r2 = "SQUARE_BANNER"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0081
            goto L_0x007a
        L_0x0065:
            java.lang.String r2 = "INTERSTITIAL"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x006e
            goto L_0x007a
        L_0x006e:
            java.lang.String r1 = "FULLSCREEN"
        L_0x0070:
            r5 = r1
            goto L_0x0081
        L_0x0072:
            java.lang.String r2 = "NATIVE"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x007c
        L_0x007a:
            r5 = r3
            goto L_0x0081
        L_0x007c:
            if (r7 < 0) goto L_0x007a
            java.lang.String r1 = "LIST"
            goto L_0x0070
        L_0x0081:
            java.lang.String r1 = "TOP"
            r2 = 4
            if (r7 < 0) goto L_0x008a
            if (r7 >= r2) goto L_0x008a
        L_0x0088:
            r8 = r1
            goto L_0x00b4
        L_0x008a:
            r3 = 20
            java.lang.String r8 = "BOTTOM"
            if (r7 <= r3) goto L_0x0091
            goto L_0x00b4
        L_0x0091:
            java.lang.String r3 = "MIDDLE"
            if (r2 > r7) goto L_0x009b
            r2 = 21
            if (r7 >= r2) goto L_0x009b
        L_0x0099:
            r8 = r3
            goto L_0x00b4
        L_0x009b:
            java.lang.String r2 = "banner"
            r9 = 1
            boolean r10 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r6, r2, r9)
            if (r10 == 0) goto L_0x00ad
            java.lang.String r10 = "main"
            boolean r10 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r4, r10, r9)
            if (r10 == 0) goto L_0x00ad
            goto L_0x00b4
        L_0x00ad:
            boolean r2 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r6, r2, r9)
            if (r2 == 0) goto L_0x0099
            goto L_0x0088
        L_0x00b4:
            int r15 = r0.calculatePriority(r6, r7, r4)
            com.grow.common.utilities.debug.AdDebugReporter r1 = com.grow.common.utilities.debug.AdDebugReporter.INSTANCE
            java.lang.String r3 = r0.generatePlacementName(r4, r6, r7)
            r12 = 0
            r9 = 0
            r11 = 128(0x80, float:1.794E-43)
            r2 = r17
            r4 = r18
            r6 = r19
            r7 = r20
            r10 = r15
            com.grow.common.utilities.debug.AdDebugReporter.registerPlacement$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r14.add(r13)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Auto-registered placement: "
            r1.<init>(r2)
            r1.append(r13)
            java.lang.String r2 = " (priority: "
            r1.append(r2)
            r1.append(r15)
            java.lang.String r2 = ")"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            oOOO0O0O.o00O00O.HISPj7KHQ7.DxDJysLV5r(r1)
        L_0x00ef:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.debug.auto.AdAutoLogger.autoRegisterPlacement(java.lang.String, java.lang.String, java.lang.String, int):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003b, code lost:
        if (r6.equals("INTERSTITIAL") == false) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006c, code lost:
        if (r7.equals("mainactivity") == false) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0075, code lost:
        if (r7.equals("splashactivity") == false) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x008a, code lost:
        if (r7.equals("homeactivity") == false) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x008d, code lost:
        r3 = r3 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0096, code lost:
        if (r7.equals("loadingactivity") == false) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0099, code lost:
        r3 = r3 + 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x001d, code lost:
        if (r6.equals("APP_OPEN") == false) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0020, code lost:
        r3 = 9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final int calculatePriority(java.lang.String r6, int r7, java.lang.String r8) {
        /*
            r5 = this;
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r6 = r6.toUpperCase(r0)
            java.lang.String r1 = "toUpperCase(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r1)
            int r1 = r6.hashCode()
            r2 = 6
            r3 = 5
            r4 = 9
            switch(r1) {
                case -1999289321: goto L_0x003e;
                case -1372958932: goto L_0x0035;
                case 543046670: goto L_0x0029;
                case 1951953708: goto L_0x0022;
                case 1979871688: goto L_0x0017;
                default: goto L_0x0016;
            }
        L_0x0016:
            goto L_0x0048
        L_0x0017:
            java.lang.String r1 = "APP_OPEN"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L_0x0020
            goto L_0x0048
        L_0x0020:
            r3 = r4
            goto L_0x0048
        L_0x0022:
            java.lang.String r1 = "BANNER"
            boolean r6 = r6.equals(r1)
            goto L_0x0048
        L_0x0029:
            java.lang.String r1 = "REWARDED"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L_0x0032
            goto L_0x0048
        L_0x0032:
            r3 = 8
            goto L_0x0048
        L_0x0035:
            java.lang.String r1 = "INTERSTITIAL"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L_0x0020
            goto L_0x0048
        L_0x003e:
            java.lang.String r1 = "NATIVE"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L_0x0047
            goto L_0x0048
        L_0x0047:
            r3 = r2
        L_0x0048:
            r6 = 1
            if (r6 > r7) goto L_0x004f
            if (r7 >= r2) goto L_0x004f
            int r3 = r3 + 1
        L_0x004f:
            r1 = 30
            if (r7 <= r1) goto L_0x0055
            int r3 = r3 + -1
        L_0x0055:
            java.lang.String r7 = r8.toLowerCase(r0)
            java.lang.String r8 = "toLowerCase(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r8)
            int r8 = r7.hashCode()
            switch(r8) {
                case -2030708661: goto L_0x0090;
                case -823813906: goto L_0x0084;
                case -676471758: goto L_0x0078;
                case 262456950: goto L_0x006f;
                case 907947976: goto L_0x0066;
                default: goto L_0x0065;
            }
        L_0x0065:
            goto L_0x009b
        L_0x0066:
            java.lang.String r8 = "mainactivity"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x008d
            goto L_0x009b
        L_0x006f:
            java.lang.String r8 = "splashactivity"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x0099
            goto L_0x009b
        L_0x0078:
            java.lang.String r8 = "settingsactivity"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x0081
            goto L_0x009b
        L_0x0081:
            int r3 = r3 + -1
            goto L_0x009b
        L_0x0084:
            java.lang.String r8 = "homeactivity"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x008d
            goto L_0x009b
        L_0x008d:
            int r3 = r3 + 1
            goto L_0x009b
        L_0x0090:
            java.lang.String r8 = "loadingactivity"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x0099
            goto L_0x009b
        L_0x0099:
            int r3 = r3 + 2
        L_0x009b:
            r7 = 10
            int r6 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooO00(r3, r6, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.debug.auto.AdAutoLogger.calculatePriority(java.lang.String, int, java.lang.String):int");
    }

    private final String generatePlacementId(String str, String str2, int i) {
        if (i >= 0) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
            return str + "_" + lowerCase + "_pos_" + i;
        }
        String lowerCase2 = str2.toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase2, "toLowerCase(...)");
        int incrementAndGet = placementCounter.incrementAndGet();
        return str + "_" + lowerCase2 + "_" + incrementAndGet;
    }

    private final String generatePlacementName(String str, String str2, int i) {
        if (i < 0) {
            return C3038OoooO.OooO0o(str, " - ", str2, " Ad");
        }
        return str + " - " + str2 + " Ad (Position " + i + ")";
    }

    private final String getActivityName(Context context) {
        return context instanceof Activity ? context.getClass().getSimpleName() : C8337OooOOo0.o00oO0o(context.getClass().getSimpleName(), "Context", "Activity", false);
    }

    public static /* synthetic */ void logAdEventAuto$default(AdAutoLogger adAutoLogger, String str, String str2, String str3, String str4, Context context, int i, long j, String str5, int i2, Object obj) {
        int i3 = i2;
        adAutoLogger.logAdEventAuto(str, str2, str3, str4, context, (i3 & 32) != 0 ? -1 : i, (i3 & 64) != 0 ? 0 : j, (i3 & 128) != 0 ? null : str5);
    }

    public static /* synthetic */ void logAdLoadFailure$default(AdAutoLogger adAutoLogger, Context context, String str, String str2, String str3, long j, String str4, String str5, int i, Object obj) {
        adAutoLogger.logAdLoadFailure(context, str, str2, str3, (i & 16) != 0 ? 0 : j, (i & 32) != 0 ? null : str4, str5);
    }

    public static /* synthetic */ void logAdLoadStart$default(AdAutoLogger adAutoLogger, Context context, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            i = -1;
        }
        adAutoLogger.logAdLoadStart(context, str, str2, str3, i);
    }

    public static /* synthetic */ void logAdLoadSuccess$default(AdAutoLogger adAutoLogger, Context context, String str, String str2, String str3, long j, int i, Object obj) {
        if ((i & 16) != 0) {
            j = 0;
        }
        adAutoLogger.logAdLoadSuccess(context, str, str2, str3, j);
    }

    public static /* synthetic */ void logAdShowFailure$default(AdAutoLogger adAutoLogger, Context context, String str, String str2, String str3, long j, String str4, String str5, int i, Object obj) {
        adAutoLogger.logAdShowFailure(context, str, str2, str3, (i & 16) != 0 ? 0 : j, (i & 32) != 0 ? null : str4, str5);
    }

    private final void setupChatActivityPlacements(String str) {
        for (Number intValue : OooOO0O.o00Ooo(5, 12, 20)) {
            int intValue2 = intValue.intValue();
            INSTANCE.autoRegisterPlacement(OooOOO0.OyIbF7L6XB(str, "_native_pos_", intValue2), str, AdDebugInfo.TYPE_NATIVE, intValue2);
        }
    }

    private final void setupCommonPlacements(Activity activity) {
        String simpleName = activity.getClass().getSimpleName();
        if (OooOO0.o0Oo0oo(simpleName, "Main", true)) {
            setupMainActivityPlacements(simpleName);
        } else if (OooOO0.o0Oo0oo(simpleName, "Chat", true) || OooOO0.o0Oo0oo(simpleName, "Message", true)) {
            setupChatActivityPlacements(simpleName);
        } else if (OooOO0.o0Oo0oo(simpleName, "Settings", true)) {
            setupSettingsActivityPlacements(simpleName);
        } else if (OooOO0.o0Oo0oo(simpleName, C8023BsUTWEAMAI.o0000OO, true)) {
            setupListActivityPlacements(simpleName);
        } else {
            setupGenericActivityPlacements(simpleName);
        }
    }

    private final void setupGenericActivityPlacements(String str) {
        autoRegisterPlacement(C2371HISPj7KHQ7.OyIbF7L6XB(str, "_banner"), str, "Banner", -1);
        autoRegisterPlacement(C2371HISPj7KHQ7.OyIbF7L6XB(str, "_native"), str, AdDebugInfo.TYPE_NATIVE, 5);
    }

    private final void setupListActivityPlacements(String str) {
        for (Number intValue : OooOO0O.o00Ooo(4, 10, 18, 28)) {
            int intValue2 = intValue.intValue();
            INSTANCE.autoRegisterPlacement(OooOOO0.OyIbF7L6XB(str, "_native_pos_", intValue2), str, AdDebugInfo.TYPE_NATIVE, intValue2);
        }
    }

    private final void setupMainActivityPlacements(String str) {
        for (Number intValue : OooOO0O.o00Ooo(3, 8, 15, 25)) {
            int intValue2 = intValue.intValue();
            INSTANCE.autoRegisterPlacement(OooOOO0.OyIbF7L6XB(str, "_native_pos_", intValue2), str, AdDebugInfo.TYPE_NATIVE, intValue2);
        }
        autoRegisterPlacement(C2371HISPj7KHQ7.OyIbF7L6XB(str, "_banner_bottom"), str, "Banner", -1);
        autoRegisterPlacement(C2371HISPj7KHQ7.OyIbF7L6XB(str, "_interstitial_action"), str, "Interstitial", -1);
    }

    private final void setupSettingsActivityPlacements(String str) {
        autoRegisterPlacement(C2371HISPj7KHQ7.OyIbF7L6XB(str, "_banner_top"), str, "Banner", -1);
        autoRegisterPlacement(C2371HISPj7KHQ7.OyIbF7L6XB(str, "_native_settings"), str, AdDebugInfo.TYPE_NATIVE, 4);
    }

    public final long getTotalBackgroundTime() {
        if (!isInitialized) {
            return 0;
        }
        return totalBackgroundTime;
    }

    public final long getTotalScreenTime() {
        if (!isInitialized) {
            return 0;
        }
        return totalScreenTime;
    }

    public final void initialize(@NotNull Application application, long j) {
        C8255OooO0o0.OooOOO0(application, "application");
        if (!isInitialized) {
            Log.e(TAG, "AdAutoLogger initialized - automatic ad logging enabled");
            application.registerActivityLifecycleCallbacks(this);
            AdDebugReporter.INSTANCE.initialize(application, j);
            InternetConnectivityTracker.INSTANCE.initialize(application);
            isInitialized = true;
            Log.e(TAG, "AdAutoLogger initialized - automatic ad logging enabled");
        }
    }

    public final void logAdClick(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        String str4 = str;
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str4, "adType");
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        C8255OooO0o0.OooOOO0(str3, "adUnitName");
        if (isInitialized) {
            String activityName = getActivityName(context);
            AdDebugReporter.logAdEvent$default(AdDebugReporter.INSTANCE, str, str2, str3, AdDebugInfo.STATUS_CLICKED, 0, activityName, (String) null, (String) null, Sdk$SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, (Object) null);
            HISPj7KHQ7.DxDJysLV5r("Ad clicked: " + str4 + " in " + activityName);
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0074, code lost:
        if (r1.equals(com.ironsource.mediationsdk.l.a) == false) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x007d, code lost:
        if (r1.equals("ADAPTIVE_BANNER") == false) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x00a4, code lost:
        if (r1.equals("SQUARE_BANNER") == false) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x00a7, code lost:
        r22 = r12;
        com.grow.common.utilities.debug.AdDebugReporter.logAdEvent$default(com.grow.common.utilities.debug.AdDebugReporter.INSTANCE, r18, r19, r20, r21, r24, r12, r26, (java.lang.String) null, 128, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00ee, code lost:
        com.grow.common.utilities.debug.AdDebugReporter.logAdEvent$default(com.grow.common.utilities.debug.AdDebugReporter.INSTANCE, r18, r19, r20, r21, r24, r22, r26, (java.lang.String) null, 128, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x011d, code lost:
        if (r15 < 0) goto L_0x0126;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x011f, code lost:
        r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.cWbN6pumKk(r15, " at position ");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0126, code lost:
        r1 = "";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0128, code lost:
        r2 = oOOO0O0O.o000ooo0.OooOOO0.OooO0oo("Auto-logged: ", r13, " - ", r14, " in ");
        r2.append(r22);
        r2.append(r1);
        oOOO0O0O.o00O00O.HISPj7KHQ7.DxDJysLV5r(r2.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0141, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0049, code lost:
        r22 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x006a, code lost:
        r22 = r12;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void logAdEventAuto(@org.jetbrains.annotations.NotNull java.lang.String r18, @org.jetbrains.annotations.NotNull java.lang.String r19, @org.jetbrains.annotations.NotNull java.lang.String r20, @org.jetbrains.annotations.NotNull java.lang.String r21, @org.jetbrains.annotations.NotNull android.content.Context r22, int r23, long r24, @org.jetbrains.annotations.Nullable java.lang.String r26) {
        /*
            r17 = this;
            r0 = r17
            r13 = r18
            r14 = r21
            r1 = r22
            r15 = r23
            java.lang.String r2 = "adType"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r2)
            java.lang.String r2 = "adUnitId"
            r3 = r19
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r2)
            java.lang.String r2 = "adUnitName"
            r4 = r20
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r2)
            java.lang.String r2 = "status"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r2)
            java.lang.String r2 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
            boolean r2 = isInitialized
            if (r2 != 0) goto L_0x002c
            return
        L_0x002c:
            java.lang.String r12 = r0.getActivityName(r1)
            java.lang.String r1 = r0.generatePlacementId(r12, r13, r15)
            r0.autoRegisterPlacement(r1, r12, r13, r15)
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r1 = r13.toUpperCase(r1)
            java.lang.String r2 = "toUpperCase(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            int r2 = r1.hashCode()
            switch(r2) {
                case -1999289321: goto L_0x00e4;
                case -1372958932: goto L_0x00c3;
                case -844457842: goto L_0x009e;
                case 543046670: goto L_0x0080;
                case 786077973: goto L_0x0077;
                case 1951953708: goto L_0x006e;
                case 1979871688: goto L_0x004d;
                default: goto L_0x0049;
            }
        L_0x0049:
            r22 = r12
            goto L_0x00ee
        L_0x004d:
            java.lang.String r2 = "APP_OPEN"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0056
            goto L_0x0049
        L_0x0056:
            com.grow.common.utilities.debug.AdDebugReporter r1 = com.grow.common.utilities.debug.AdDebugReporter.INSTANCE
            r11 = 0
            r9 = 0
            r10 = 64
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r12
            r6 = r24
            r8 = r26
            com.grow.common.utilities.debug.AdDebugReporter.logAppOpenAd$default(r1, r2, r3, r4, r5, r6, r8, r9, r10, r11)
        L_0x006a:
            r22 = r12
            goto L_0x011d
        L_0x006e:
            java.lang.String r2 = "BANNER"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x00a7
            goto L_0x0049
        L_0x0077:
            java.lang.String r2 = "ADAPTIVE_BANNER"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x00a7
            goto L_0x0049
        L_0x0080:
            java.lang.String r2 = "REWARDED"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0089
            goto L_0x0049
        L_0x0089:
            com.grow.common.utilities.debug.AdDebugReporter r1 = com.grow.common.utilities.debug.AdDebugReporter.INSTANCE
            r11 = 0
            r9 = 0
            r10 = 64
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r12
            r6 = r24
            r8 = r26
            com.grow.common.utilities.debug.AdDebugReporter.logRewardedAd$default(r1, r2, r3, r4, r5, r6, r8, r9, r10, r11)
            goto L_0x006a
        L_0x009e:
            java.lang.String r2 = "SQUARE_BANNER"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x00a7
            goto L_0x0049
        L_0x00a7:
            com.grow.common.utilities.debug.AdDebugReporter r1 = com.grow.common.utilities.debug.AdDebugReporter.INSTANCE
            r16 = 0
            r10 = 0
            r11 = 128(0x80, float:1.794E-43)
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r24
            r8 = r12
            r9 = r26
            r22 = r12
            r12 = r16
            com.grow.common.utilities.debug.AdDebugReporter.logAdEvent$default(r1, r2, r3, r4, r5, r6, r8, r9, r10, r11, r12)
            goto L_0x011d
        L_0x00c3:
            r22 = r12
            java.lang.String r2 = "INTERSTITIAL"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x00ce
            goto L_0x00ee
        L_0x00ce:
            com.grow.common.utilities.debug.AdDebugReporter r1 = com.grow.common.utilities.debug.AdDebugReporter.INSTANCE
            r11 = 0
            r9 = 0
            r10 = 64
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            r6 = r24
            r8 = r26
            com.grow.common.utilities.debug.AdDebugReporter.logInterstitialAd$default(r1, r2, r3, r4, r5, r6, r8, r9, r10, r11)
            goto L_0x011d
        L_0x00e4:
            r22 = r12
            java.lang.String r2 = "NATIVE"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0106
        L_0x00ee:
            com.grow.common.utilities.debug.AdDebugReporter r1 = com.grow.common.utilities.debug.AdDebugReporter.INSTANCE
            r12 = 0
            r10 = 0
            r11 = 128(0x80, float:1.794E-43)
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r24
            r8 = r22
            r9 = r26
            com.grow.common.utilities.debug.AdDebugReporter.logAdEvent$default(r1, r2, r3, r4, r5, r6, r8, r9, r10, r11, r12)
            goto L_0x011d
        L_0x0106:
            com.grow.common.utilities.debug.AdDebugReporter r1 = com.grow.common.utilities.debug.AdDebugReporter.INSTANCE
            r12 = 0
            r10 = 0
            r11 = 128(0x80, float:1.794E-43)
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            r6 = r23
            r7 = r24
            r9 = r26
            com.grow.common.utilities.debug.AdDebugReporter.logNativeAd$default(r1, r2, r3, r4, r5, r6, r7, r9, r10, r11, r12)
        L_0x011d:
            if (r15 < 0) goto L_0x0126
            java.lang.String r1 = " at position "
            java.lang.String r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.cWbN6pumKk(r15, r1)
            goto L_0x0128
        L_0x0126:
            java.lang.String r1 = ""
        L_0x0128:
            java.lang.String r2 = "Auto-logged: "
            java.lang.String r3 = " - "
            java.lang.String r4 = " in "
            java.lang.StringBuilder r2 = oOOO0O0O.o000ooo0.OooOOO0.OooO0oo(r2, r13, r3, r14, r4)
            r3 = r22
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            oOOO0O0O.o00O00O.HISPj7KHQ7.DxDJysLV5r(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.debug.auto.AdAutoLogger.logAdEventAuto(java.lang.String, java.lang.String, java.lang.String, java.lang.String, android.content.Context, int, long, java.lang.String):void");
    }

    public final void logAdLoadFailure(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull String str3, long j, @Nullable String str4, @NotNull String str5) {
        String str6 = str;
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "adType");
        String str7 = str2;
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        C8255OooO0o0.OooOOO0(str3, "adUnitName");
        C8255OooO0o0.OooOOO0(str5, IronSourceConstants.EVENTS_ERROR_CODE);
        if (isInitialized) {
            String activityName = getActivityName(context);
            AdDebugReporter.INSTANCE.logAdEvent(str, str2, str3, "Denied", j, activityName, str4, str5);
            StringBuilder OooO0oo = OooOOO0.OooO0oo("Ad load failed: ", str, " in ", activityName, " - ");
            OooO0oo.append(str4);
            HISPj7KHQ7.BsUTWEAMAI(OooO0oo.toString());
        }
    }

    public final void logAdLoadStart(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull String str3, int i) {
        String str4 = str;
        int i2 = i;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str4, "adType");
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        C8255OooO0o0.OooOOO0(str3, "adUnitName");
        if (isInitialized) {
            String activityName = getActivityName(context);
            autoRegisterPlacement(generatePlacementId(activityName, str4, i2), activityName, str4, i2);
            AdDebugReporter.logAdEvent$default(AdDebugReporter.INSTANCE, str, str2, str3, "Loading", 0, activityName, (String) null, (String) null, PsExtractor.AUDIO_STREAM, (Object) null);
            HISPj7KHQ7.DxDJysLV5r("Ad load started: " + str4 + " in " + activityName);
        }
    }

    public final void logAdLoadSuccess(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull String str3, long j) {
        String str4 = str;
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str4, "adType");
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        C8255OooO0o0.OooOOO0(str3, "adUnitName");
        if (isInitialized) {
            String activityName = getActivityName(context);
            AdDebugReporter.logAdEvent$default(AdDebugReporter.INSTANCE, str, str2, str3, AdDebugInfo.STATUS_LOADED, j, activityName, (String) null, (String) null, PsExtractor.AUDIO_STREAM, (Object) null);
            StringBuilder OooO0oo = OooOOO0.OooO0oo("Ad loaded successfully: ", str4, " in ", activityName, " (");
            OooO0oo.append(j);
            OooO0oo.append("ms)");
            HISPj7KHQ7.DxDJysLV5r(OooO0oo.toString());
        }
    }

    public final void logAdShow(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        String str4 = str;
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str4, "adType");
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        C8255OooO0o0.OooOOO0(str3, "adUnitName");
        if (isInitialized) {
            String activityName = getActivityName(context);
            AdDebugReporter.logAdEvent$default(AdDebugReporter.INSTANCE, str, str2, str3, AdDebugInfo.STATUS_SHOWN, 0, activityName, (String) null, (String) null, Sdk$SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, (Object) null);
            HISPj7KHQ7.DxDJysLV5r("Ad shown: " + str4 + " in " + activityName);
        }
    }

    public final void logAdShowFailure(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull String str3, long j, @Nullable String str4, @NotNull String str5) {
        String str6 = str;
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "adType");
        String str7 = str2;
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        C8255OooO0o0.OooOOO0(str3, "adUnitName");
        C8255OooO0o0.OooOOO0(str5, IronSourceConstants.EVENTS_ERROR_CODE);
        if (isInitialized) {
            String activityName = getActivityName(context);
            AdDebugReporter.INSTANCE.logAdEvent(str, str2, str3, "Failed", j, activityName, str4, str5);
            StringBuilder OooO0oo = OooOOO0.OooO0oo("Ad show failed: ", str, " in ", activityName, " - ");
            OooO0oo.append(str4);
            HISPj7KHQ7.BsUTWEAMAI(OooO0oo.toString());
        }
    }

    public final void logAdSkipped(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        String str4 = str;
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str4, "adType");
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        C8255OooO0o0.OooOOO0(str3, "adUnitName");
        if (isInitialized) {
            String activityName = getActivityName(context);
            AdDebugReporter.logAdEvent$default(AdDebugReporter.INSTANCE, str, str2, str3, "Skipped", 0, activityName, (String) null, (String) null, Sdk$SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, (Object) null);
            HISPj7KHQ7.BsUTWEAMAI("Ad Skipped: " + str4 + " in " + activityName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
    }

    public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        if (isInitialized) {
            setupCommonPlacements(activity);
        }
    }

    public void onActivityDestroyed(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        if (isInitialized && activity.getClass().getSimpleName().equals("HomeActivity")) {
            SessionTracker.INSTANCE.end();
        }
    }

    public void onActivityPaused(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        if (isInitialized) {
            totalScreenTime = (System.currentTimeMillis() - screenStartTime) + totalScreenTime;
        }
    }

    public void onActivityResumed(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        if (isInitialized) {
            if (lastBackgroundTime > 0) {
                totalBackgroundTime = (System.currentTimeMillis() - lastBackgroundTime) + totalBackgroundTime;
                lastBackgroundTime = 0;
            }
            screenStartTime = System.currentTimeMillis();
        }
    }

    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(bundle, "outState");
    }

    public void onActivityStarted(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public void onActivityStopped(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        if (isInitialized) {
            lastBackgroundTime = System.currentTimeMillis();
        }
    }
}
