package com.facebook.appevents.gps.pa;

import android.adservices.customaudience.CustomAudienceManager;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.facebook.FacebookSdk;
import com.facebook.appevents.gps.GpsDebugLogger;
import com.facebook.appevents.internal.Constants;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PACustomAudienceClient {
    @NotNull
    private static final String BUYER = "facebook.com";
    @NotNull
    private static final String DELIMITER = "@";
    @NotNull
    private static final String EVENT_NAME_CONFIG_VERSION = "1";
    @NotNull
    private static final String GPS_PREFIX = "gps";
    @NotNull
    public static final PACustomAudienceClient INSTANCE = new Object();
    @NotNull
    private static final String REPLACEMENT_STRING = "_removed_";
    @NotNull
    private static final String TAG = "Fledge: PACustomAudienceClient";
    private static String baseUri;
    @Nullable
    private static CustomAudienceManager customAudienceManager;
    private static boolean enabled;
    private static GpsDebugLogger gpsDebugLogger;
    private static boolean isInitialized;

    public static final /* synthetic */ GpsDebugLogger access$getGpsDebugLogger$p() {
        Class<PACustomAudienceClient> cls = PACustomAudienceClient.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return gpsDebugLogger;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final /* synthetic */ String access$getTAG$p() {
        Class<PACustomAudienceClient> cls = PACustomAudienceClient.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return TAG;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final void enable() {
        String str;
        Class<PACustomAudienceClient> cls = PACustomAudienceClient.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                isInitialized = true;
                Context applicationContext = FacebookSdk.getApplicationContext();
                gpsDebugLogger = new GpsDebugLogger(applicationContext);
                baseUri = "https://www." + FacebookSdk.getFacebookDomain() + "/privacy_sandbox/pa/logic";
                CustomAudienceManager OooO0Oo = CustomAudienceManager.get(applicationContext);
                customAudienceManager = OooO0Oo;
                if (OooO0Oo != null) {
                    enabled = true;
                }
                str = null;
            } catch (Exception e) {
                str = e.toString();
                Log.w(TAG, "Failed to get CustomAudienceManager: " + e);
            } catch (Error e2) {
                str = e2.toString();
                Log.w(TAG, "Failed to get CustomAudienceManager: " + e2);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
                return;
            }
            if (!enabled) {
                GpsDebugLogger gpsDebugLogger2 = gpsDebugLogger;
                if (gpsDebugLogger2 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString(Constants.GPS_PA_FAILED_REASON, str);
                    Unit unit = Unit.INSTANCE;
                    gpsDebugLogger2.log(Constants.GPS_PA_FAILED, bundle);
                    return;
                }
                C8255OooO0o0.Ooooo00("gpsDebugLogger");
                throw null;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r11v0, types: [java.lang.Object, android.os.OutcomeReceiver] */
    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(java.lang.String r16, java.lang.String r17) {
        /*
            r15 = this;
            java.lang.String r0 = "?bidding"
            java.lang.String r1 = "?trusted_bidding"
            java.lang.String r2 = "/ad"
            java.lang.String r3 = "gps_pa_failed_reason"
            java.lang.String r4 = "gps_pa_failed"
            java.lang.String r5 = "gpsDebugLogger"
            java.lang.String r6 = "Builder()\n              …\n                .build()"
            java.lang.String r7 = "Uri.parse(this)"
            java.lang.String r8 = "Failed to join Custom Audience: "
            boolean r9 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r15)
            if (r9 == 0) goto L_0x0019
            return
        L_0x0019:
            java.lang.String r9 = r15.Wja3o2vx62(r16, r17)     // Catch:{ all -> 0x0102 }
            if (r9 != 0) goto L_0x0020
            return
        L_0x0020:
            r10 = 0
            com.facebook.appevents.gps.pa.PACustomAudienceClient$joinCustomAudienceImpl$callback$1 r11 = new com.facebook.appevents.gps.pa.PACustomAudienceClient$joinCustomAudienceImpl$callback$1     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            r11.<init>()     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            oOOO0O0O.o0O0ooO0.C3953HISPj7KHQ7.OooOO0()     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.common.AdData$Builder r12 = oOOO0O0O.o0O0ooO0.C3953HISPj7KHQ7.Wja3o2vx62()     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            java.lang.String r13 = baseUri     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            java.lang.String r14 = "baseUri"
            if (r13 == 0) goto L_0x0114
            java.lang.String r2 = r13.concat(r2)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.net.Uri r2 = android.net.Uri.parse(r2)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO(r2, r7)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.common.AdData$Builder r2 = r12.setRenderUri(r2)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.common.AdData$Builder r2 = r2.setMetadata("{'isRealAd': false}")     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.common.AdData r2 = r2.build()     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r6)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            oOOO0O0O.o0O0ooO0.C3953HISPj7KHQ7.OooOOOo()     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.customaudience.TrustedBiddingData$Builder r12 = oOOO0O0O.o0O0ooO0.C3953HISPj7KHQ7.OooO0Oo()     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            java.lang.String r13 = baseUri     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            if (r13 == 0) goto L_0x0110
            java.lang.String r1 = r13.concat(r1)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.net.Uri r1 = android.net.Uri.parse(r1)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO(r1, r7)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.customaudience.TrustedBiddingData$Builder r1 = r12.setTrustedBiddingUri(r1)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            java.lang.String r12 = ""
            java.util.List r12 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo0o0(r12)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.customaudience.TrustedBiddingData$Builder r1 = r1.setTrustedBiddingKeys(r12)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.customaudience.TrustedBiddingData r1 = r1.build()     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r6)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            oOOO0O0O.o0O0ooO0.C3953HISPj7KHQ7.OooOOo()     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.customaudience.CustomAudience$Builder r6 = oOOO0O0O.o0O0ooO0.C3953HISPj7KHQ7.DxDJysLV5r()     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.customaudience.CustomAudience$Builder r6 = r6.setName(r9)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.common.AdTechIdentifier r9 = android.adservices.common.AdTechIdentifier.fromString(com.facebook.FacebookSdk.FACEBOOK_COM)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.customaudience.CustomAudience$Builder r6 = r6.setBuyer(r9)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            r9.<init>()     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            java.lang.String r12 = baseUri     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            if (r12 == 0) goto L_0x010c
            r9.append(r12)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            java.lang.String r12 = "?daily&app_id="
            r9.append(r12)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            r12 = r16
            r9.append(r12)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            java.lang.String r9 = r9.toString()     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.net.Uri r9 = android.net.Uri.parse(r9)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO(r9, r7)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.customaudience.CustomAudience$Builder r6 = r6.setDailyUpdateUri(r9)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            java.lang.String r9 = baseUri     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            if (r9 == 0) goto L_0x0108
            java.lang.String r0 = r9.concat(r0)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO(r0, r7)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.customaudience.CustomAudience$Builder r0 = r6.setBiddingLogicUri(r0)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.customaudience.CustomAudience$Builder r0 = r0.setTrustedBiddingData(r1)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.common.AdSelectionSignals r1 = android.adservices.common.AdSelectionSignals.fromString(com.applovin.impl.sdk.utils.JsonUtils.EMPTY_JSON)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.customaudience.CustomAudience$Builder r0 = r0.setUserBiddingSignals(r1)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            java.util.List r1 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo0o0(r2)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.customaudience.CustomAudience$Builder r0 = r0.setAds(r1)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.customaudience.CustomAudience r0 = r0.build()     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            java.lang.String r1 = "Builder()\n              …(listOf(dummyAd)).build()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            oOOO0O0O.o0O0ooO0.C3953HISPj7KHQ7.OooOOoo()     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.customaudience.JoinCustomAudienceRequest$Builder r1 = oOOO0O0O.o0O0ooO0.C3953HISPj7KHQ7.OooO00o()     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.customaudience.JoinCustomAudienceRequest$Builder r0 = r1.setCustomAudience(r0)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.customaudience.JoinCustomAudienceRequest r0 = r0.build()     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            java.lang.String r1 = "Builder().setCustomAudience(ca).build()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            android.adservices.customaudience.CustomAudienceManager r1 = customAudienceManager     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            if (r1 == 0) goto L_0x0169
            java.util.concurrent.ExecutorService r2 = java.util.concurrent.Executors.newSingleThreadExecutor()     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            r1.joinCustomAudience(r0, r2, r11)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            goto L_0x0169
        L_0x0100:
            r1 = r15
            goto L_0x016e
        L_0x0102:
            r0 = move-exception
            goto L_0x0100
        L_0x0104:
            r0 = move-exception
            goto L_0x0118
        L_0x0106:
            r0 = move-exception
            goto L_0x0143
        L_0x0108:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r14)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            throw r10     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
        L_0x010c:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r14)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            throw r10     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
        L_0x0110:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r14)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            throw r10     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
        L_0x0114:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r14)     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
            throw r10     // Catch:{ Exception -> 0x0106, Error -> 0x0104 }
        L_0x0118:
            java.lang.String r1 = TAG     // Catch:{ all -> 0x0102 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0102 }
            r2.<init>(r8)     // Catch:{ all -> 0x0102 }
            r2.append(r0)     // Catch:{ all -> 0x0102 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0102 }
            android.util.Log.w(r1, r2)     // Catch:{ all -> 0x0102 }
            com.facebook.appevents.gps.GpsDebugLogger r1 = gpsDebugLogger     // Catch:{ all -> 0x0102 }
            if (r1 == 0) goto L_0x013f
            android.os.Bundle r2 = new android.os.Bundle     // Catch:{ all -> 0x0102 }
            r2.<init>()     // Catch:{ all -> 0x0102 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0102 }
            r2.putString(r3, r0)     // Catch:{ all -> 0x0102 }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0102 }
            r1.log(r4, r2)     // Catch:{ all -> 0x0102 }
            goto L_0x0169
        L_0x013f:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r5)     // Catch:{ all -> 0x0102 }
            throw r10     // Catch:{ all -> 0x0102 }
        L_0x0143:
            java.lang.String r1 = TAG     // Catch:{ all -> 0x0102 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0102 }
            r2.<init>(r8)     // Catch:{ all -> 0x0102 }
            r2.append(r0)     // Catch:{ all -> 0x0102 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0102 }
            android.util.Log.w(r1, r2)     // Catch:{ all -> 0x0102 }
            com.facebook.appevents.gps.GpsDebugLogger r1 = gpsDebugLogger     // Catch:{ all -> 0x0102 }
            if (r1 == 0) goto L_0x016a
            android.os.Bundle r2 = new android.os.Bundle     // Catch:{ all -> 0x0102 }
            r2.<init>()     // Catch:{ all -> 0x0102 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0102 }
            r2.putString(r3, r0)     // Catch:{ all -> 0x0102 }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0102 }
            r1.log(r4, r2)     // Catch:{ all -> 0x0102 }
        L_0x0169:
            return
        L_0x016a:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r5)     // Catch:{ all -> 0x0102 }
            throw r10     // Catch:{ all -> 0x0102 }
        L_0x016e:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r0, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.gps.pa.PACustomAudienceClient.HISPj7KHQ7(java.lang.String, java.lang.String):void");
    }

    public final String Wja3o2vx62(String str, String str2) {
        if (!(CrashShieldHandler.isObjectCrashing(this) || str == null || str2 == null)) {
            try {
                if (!str2.equals(REPLACEMENT_STRING)) {
                    if (!OooOO0.o0Oo0oo(str2, GPS_PREFIX, false)) {
                        return str + '@' + str2 + '@' + (System.currentTimeMillis() / ((long) 1000)) + "@1";
                    }
                }
                return null;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
        return null;
    }

    public final void joinCustomAudience(@Nullable String str, @Nullable String str2) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                if (!isInitialized) {
                    enable();
                }
                if (enabled) {
                    HISPj7KHQ7(str, str2);
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:18|19) */
    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        android.util.Log.w(TAG, "Failed to get event name from event.");
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:18:0x0026 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void joinCustomAudience(@org.jetbrains.annotations.Nullable java.lang.String r3, @org.jetbrains.annotations.Nullable com.facebook.appevents.AppEvent r4) {
        /*
            r2 = this;
            boolean r0 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r2)
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            boolean r0 = isInitialized     // Catch:{ all -> 0x000f }
            if (r0 != 0) goto L_0x0011
            enable()     // Catch:{ all -> 0x000f }
            goto L_0x0011
        L_0x000f:
            r3 = move-exception
            goto L_0x0031
        L_0x0011:
            boolean r0 = enabled     // Catch:{ all -> 0x000f }
            if (r0 != 0) goto L_0x0016
            return
        L_0x0016:
            r0 = 0
            if (r4 == 0) goto L_0x002d
            org.json.JSONObject r4 = r4.getJSONObject()     // Catch:{ JSONException -> 0x0026 }
            if (r4 == 0) goto L_0x002d
            java.lang.String r1 = "_eventName"
            java.lang.String r0 = r4.getString(r1)     // Catch:{ JSONException -> 0x0026 }
            goto L_0x002d
        L_0x0026:
            java.lang.String r4 = TAG     // Catch:{ all -> 0x000f }
            java.lang.String r1 = "Failed to get event name from event."
            android.util.Log.w(r4, r1)     // Catch:{ all -> 0x000f }
        L_0x002d:
            r2.HISPj7KHQ7(r3, r0)     // Catch:{ all -> 0x000f }
            return
        L_0x0031:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.gps.pa.PACustomAudienceClient.joinCustomAudience(java.lang.String, com.facebook.appevents.AppEvent):void");
    }
}
