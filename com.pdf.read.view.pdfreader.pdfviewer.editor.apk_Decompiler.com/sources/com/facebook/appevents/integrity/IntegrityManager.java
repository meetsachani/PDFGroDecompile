package com.facebook.appevents.integrity;

import com.facebook.FacebookSdk;
import com.facebook.internal.FetchedAppGateKeepersManager;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.util.List;
import java.util.Map;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class IntegrityManager {
    @NotNull
    public static final IntegrityManager INSTANCE = new Object();
    @NotNull
    public static final String INTEGRITY_TYPE_ADDRESS = "address";
    @NotNull
    public static final String INTEGRITY_TYPE_HEALTH = "health";
    @NotNull
    public static final String INTEGRITY_TYPE_NONE = "none";
    @NotNull
    private static final String RESTRICTIVE_ON_DEVICE_PARAMS_KEY = "_onDeviceParams";
    private static boolean enabled;
    private static boolean isSampleEnabled;

    public static final void enable() {
        Class<IntegrityManager> cls = IntegrityManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                enabled = true;
                isSampleEnabled = FetchedAppGateKeepersManager.getGateKeeperForKey("FBSDKFeatureIntegritySample", FacebookSdk.getApplicationId(), false);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void processParameters(@NotNull Map<String, String> map) {
        Class<IntegrityManager> cls = IntegrityManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(map, "parameters");
                if (enabled && !map.isEmpty()) {
                    try {
                        List<String> o0000oo0 = OooOO0.o0000oo0(map.keySet());
                        JSONObject jSONObject = new JSONObject();
                        for (String str : o0000oo0) {
                            String str2 = map.get(str);
                            if (str2 != null) {
                                String str3 = str2;
                                IntegrityManager integrityManager = INSTANCE;
                                if (!integrityManager.HISPj7KHQ7(str)) {
                                    if (integrityManager.HISPj7KHQ7(str3)) {
                                    }
                                }
                                map.remove(str);
                                if (!isSampleEnabled) {
                                    str3 = "";
                                }
                                jSONObject.put(str, str3);
                            } else {
                                throw new IllegalStateException("Required value was null.".toString());
                            }
                        }
                        if (jSONObject.length() != 0) {
                            String jSONObject2 = jSONObject.toString();
                            C8255OooO0o0.OooOO0o(jSONObject2, "restrictiveParamJson.toString()");
                            map.put(RESTRICTIVE_ON_DEVICE_PARAMS_KEY, jSONObject2);
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0031, code lost:
        r8 = r8[0];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean HISPj7KHQ7(java.lang.String r8) {
        /*
            r7 = this;
            boolean r0 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r7)
            r1 = 0
            if (r0 == 0) goto L_0x0008
            return r1
        L_0x0008:
            boolean r0 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r7)     // Catch:{ all -> 0x0044 }
            java.lang.String r2 = "none"
            r3 = 0
            if (r0 == 0) goto L_0x0012
            goto L_0x003d
        L_0x0012:
            r0 = 30
            float[] r4 = new float[r0]     // Catch:{ all -> 0x001f }
            r5 = r1
        L_0x0017:
            if (r5 >= r0) goto L_0x0021
            r6 = 0
            r4[r5] = r6     // Catch:{ all -> 0x001f }
            int r5 = r5 + 1
            goto L_0x0017
        L_0x001f:
            r8 = move-exception
            goto L_0x003a
        L_0x0021:
            com.facebook.appevents.ml.ModelManager$Task r0 = com.facebook.appevents.ml.ModelManager.Task.MTML_INTEGRITY_DETECT     // Catch:{ all -> 0x001f }
            float[][] r4 = new float[][]{r4}     // Catch:{ all -> 0x001f }
            java.lang.String[] r8 = new java.lang.String[]{r8}     // Catch:{ all -> 0x001f }
            java.lang.String[] r8 = com.facebook.appevents.ml.ModelManager.predict(r0, r4, r8)     // Catch:{ all -> 0x001f }
            if (r8 == 0) goto L_0x0038
            r8 = r8[r1]     // Catch:{ all -> 0x001f }
            if (r8 != 0) goto L_0x0036
            goto L_0x0038
        L_0x0036:
            r3 = r8
            goto L_0x003d
        L_0x0038:
            r3 = r2
            goto L_0x003d
        L_0x003a:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r8, r7)     // Catch:{ all -> 0x0044 }
        L_0x003d:
            boolean r8 = r2.equals(r3)     // Catch:{ all -> 0x0044 }
            r8 = r8 ^ 1
            return r8
        L_0x0044:
            r8 = move-exception
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r8, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.integrity.IntegrityManager.HISPj7KHQ7(java.lang.String):boolean");
    }
}
