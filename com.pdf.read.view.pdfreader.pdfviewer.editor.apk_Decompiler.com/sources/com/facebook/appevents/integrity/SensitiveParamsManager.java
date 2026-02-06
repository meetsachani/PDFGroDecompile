package com.facebook.appevents.integrity;

import com.facebook.FacebookSdk;
import com.facebook.internal.FetchedAppSettings;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

public final class SensitiveParamsManager {
    @NotNull
    private static final String DEFAULT_SENSITIVE_PARAMS_KEY = "_MTSDK_Default_";
    @NotNull
    public static final SensitiveParamsManager INSTANCE = new Object();
    @NotNull
    private static final String SENSITIVE_PARAMS_KEY = "_filteredKey";
    @NotNull
    private static HashSet<String> defaultSensitiveParameters = new HashSet<>();
    private static boolean enabled;
    @NotNull
    private static Map<String, HashSet<String>> sensitiveParameters = new HashMap();

    public static final void disable() {
        Class<SensitiveParamsManager> cls = SensitiveParamsManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                enabled = false;
                sensitiveParameters = new HashMap();
                defaultSensitiveParameters = new HashSet<>();
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void enable() {
        Class<SensitiveParamsManager> cls = SensitiveParamsManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                INSTANCE.HISPj7KHQ7();
                if (!defaultSensitiveParameters.isEmpty() || !sensitiveParameters.isEmpty()) {
                    enabled = true;
                } else {
                    enabled = false;
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:16|17|18|(4:21|(1:43)(6:23|24|(1:(1:44)(2:27|(2:29|45)(2:30|(1:46))))|33|34|47)|42|19)|36|37|(2:39|49)(1:52)) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:36:0x0088 */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x008e A[Catch:{ all -> 0x0027 }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void processFilterSensitiveParams(@org.jetbrains.annotations.Nullable android.os.Bundle r6, @org.jetbrains.annotations.NotNull java.lang.String r7) {
        /*
            java.lang.Class<com.facebook.appevents.integrity.SensitiveParamsManager> r0 = com.facebook.appevents.integrity.SensitiveParamsManager.class
            boolean r1 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r0)
            if (r1 == 0) goto L_0x0009
            return
        L_0x0009:
            java.lang.String r1 = "eventName"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r1)     // Catch:{ all -> 0x0027 }
            boolean r1 = enabled     // Catch:{ all -> 0x0027 }
            if (r1 == 0) goto L_0x0097
            if (r6 != 0) goto L_0x0016
            goto L_0x0097
        L_0x0016:
            java.util.HashSet<java.lang.String> r1 = defaultSensitiveParameters     // Catch:{ all -> 0x0027 }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x0027 }
            if (r1 == 0) goto L_0x002a
            java.util.Map<java.lang.String, java.util.HashSet<java.lang.String>> r1 = sensitiveParameters     // Catch:{ all -> 0x0027 }
            boolean r1 = r1.containsKey(r7)     // Catch:{ all -> 0x0027 }
            if (r1 != 0) goto L_0x002a
            return
        L_0x0027:
            r6 = move-exception
            goto L_0x0098
        L_0x002a:
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch:{ all -> 0x0027 }
            r1.<init>()     // Catch:{ all -> 0x0027 }
            java.util.Map<java.lang.String, java.util.HashSet<java.lang.String>> r2 = sensitiveParameters     // Catch:{ Exception -> 0x0088 }
            java.lang.Object r7 = r2.get(r7)     // Catch:{ Exception -> 0x0088 }
            java.util.HashSet r7 = (java.util.HashSet) r7     // Catch:{ Exception -> 0x0088 }
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ Exception -> 0x0088 }
            java.util.Set r3 = r6.keySet()     // Catch:{ Exception -> 0x0088 }
            java.util.Collection r3 = (java.util.Collection) r3     // Catch:{ Exception -> 0x0088 }
            r2.<init>(r3)     // Catch:{ Exception -> 0x0088 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ Exception -> 0x0088 }
        L_0x0046:
            boolean r3 = r2.hasNext()     // Catch:{ Exception -> 0x0088 }
            if (r3 == 0) goto L_0x0088
            java.lang.Object r3 = r2.next()     // Catch:{ Exception -> 0x0088 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x0088 }
            com.facebook.appevents.integrity.SensitiveParamsManager r4 = INSTANCE     // Catch:{ Exception -> 0x0088 }
            java.lang.String r5 = "key"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r5)     // Catch:{ Exception -> 0x0088 }
            r4.getClass()     // Catch:{ Exception -> 0x0088 }
            boolean r5 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r4)     // Catch:{ Exception -> 0x0088 }
            if (r5 == 0) goto L_0x0063
            goto L_0x0046
        L_0x0063:
            java.util.HashSet<java.lang.String> r5 = defaultSensitiveParameters     // Catch:{ all -> 0x007b }
            boolean r5 = r5.contains(r3)     // Catch:{ all -> 0x007b }
            if (r5 != 0) goto L_0x007d
            if (r7 == 0) goto L_0x0046
            boolean r5 = r7.isEmpty()     // Catch:{ all -> 0x007b }
            if (r5 == 0) goto L_0x0074
            goto L_0x0046
        L_0x0074:
            boolean r4 = r7.contains(r3)     // Catch:{ all -> 0x007b }
            if (r4 == 0) goto L_0x0046
            goto L_0x007d
        L_0x007b:
            r3 = move-exception
            goto L_0x0084
        L_0x007d:
            r6.remove(r3)     // Catch:{ Exception -> 0x0088 }
            r1.put(r3)     // Catch:{ Exception -> 0x0088 }
            goto L_0x0046
        L_0x0084:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r3, r4)     // Catch:{ Exception -> 0x0088 }
            goto L_0x0046
        L_0x0088:
            int r7 = r1.length()     // Catch:{ all -> 0x0027 }
            if (r7 <= 0) goto L_0x0097
            java.lang.String r7 = "_filteredKey"
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0027 }
            r6.putString(r7, r1)     // Catch:{ all -> 0x0027 }
        L_0x0097:
            return
        L_0x0098:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.integrity.SensitiveParamsManager.processFilterSensitiveParams(android.os.Bundle, java.lang.String):void");
    }

    public final void HISPj7KHQ7() {
        HashSet<String> convertJSONArrayToHashSet;
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                FetchedAppSettings queryAppSettings = FetchedAppSettingsManager.queryAppSettings(FacebookSdk.getApplicationId(), false);
                if (queryAppSettings != null) {
                    try {
                        defaultSensitiveParameters = new HashSet<>();
                        sensitiveParameters = new HashMap();
                        JSONArray sensitiveParams = queryAppSettings.getSensitiveParams();
                        if (sensitiveParams != null && sensitiveParams.length() != 0) {
                            int length = sensitiveParams.length();
                            for (int i = 0; i < length; i++) {
                                JSONObject jSONObject = sensitiveParams.getJSONObject(i);
                                boolean has = jSONObject.has("key");
                                boolean has2 = jSONObject.has("value");
                                if (has && has2) {
                                    String string = jSONObject.getString("key");
                                    JSONArray jSONArray = jSONObject.getJSONArray("value");
                                    if (!(jSONArray == null || (convertJSONArrayToHashSet = Utility.convertJSONArrayToHashSet(jSONArray)) == null)) {
                                        if (string.equals(DEFAULT_SENSITIVE_PARAMS_KEY)) {
                                            defaultSensitiveParameters = convertJSONArrayToHashSet;
                                        } else {
                                            sensitiveParameters.put(string, convertJSONArrayToHashSet);
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }
}
