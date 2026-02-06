package com.facebook.appevents.integrity;

import android.os.Bundle;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.util.HashSet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BannedParamManager {
    @NotNull
    public static final BannedParamManager INSTANCE = new Object();
    @NotNull
    private static HashSet<String> bannedParamsConfig = new HashSet<>();
    private static boolean enabled;

    public static final void disable() {
        Class<BannedParamManager> cls = BannedParamManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                enabled = false;
                bannedParamsConfig = new HashSet<>();
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:23|24) */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r2 = new java.util.HashSet<>();
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0042 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void enable() {
        /*
            java.lang.Class<com.facebook.appevents.integrity.BannedParamManager> r0 = com.facebook.appevents.integrity.BannedParamManager.class
            boolean r1 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r0)
            if (r1 == 0) goto L_0x0009
            return
        L_0x0009:
            boolean r1 = enabled     // Catch:{ all -> 0x005d }
            if (r1 == 0) goto L_0x000e
            return
        L_0x000e:
            com.facebook.appevents.integrity.BannedParamManager r1 = INSTANCE     // Catch:{ all -> 0x005d }
            r1.getClass()     // Catch:{ all -> 0x005d }
            boolean r2 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r1)     // Catch:{ all -> 0x005d }
            r3 = 0
            if (r2 == 0) goto L_0x001b
            goto L_0x0052
        L_0x001b:
            java.lang.String r2 = com.facebook.FacebookSdk.getApplicationId()     // Catch:{ all -> 0x004e }
            com.facebook.internal.FetchedAppSettings r2 = com.facebook.internal.FetchedAppSettingsManager.queryAppSettings(r2, r3)     // Catch:{ all -> 0x004e }
            if (r2 != 0) goto L_0x0026
            goto L_0x0052
        L_0x0026:
            org.json.JSONArray r2 = r2.getBannedParams()     // Catch:{ all -> 0x004e }
            boolean r3 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r1)     // Catch:{ all -> 0x004e }
            r4 = 0
            if (r3 == 0) goto L_0x0032
            goto L_0x004b
        L_0x0032:
            java.util.HashSet r2 = com.facebook.internal.Utility.convertJSONArrayToHashSet(r2)     // Catch:{ Exception -> 0x0042 }
            if (r2 != 0) goto L_0x0040
            java.util.HashSet r2 = new java.util.HashSet     // Catch:{ Exception -> 0x0042 }
            r2.<init>()     // Catch:{ Exception -> 0x0042 }
            goto L_0x0040
        L_0x003e:
            r2 = move-exception
            goto L_0x0048
        L_0x0040:
            r4 = r2
            goto L_0x004b
        L_0x0042:
            java.util.HashSet r2 = new java.util.HashSet     // Catch:{ all -> 0x003e }
            r2.<init>()     // Catch:{ all -> 0x003e }
            goto L_0x0040
        L_0x0048:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r2, r1)     // Catch:{ all -> 0x004e }
        L_0x004b:
            bannedParamsConfig = r4     // Catch:{ all -> 0x004e }
            goto L_0x0052
        L_0x004e:
            r2 = move-exception
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r2, r1)     // Catch:{ all -> 0x005d }
        L_0x0052:
            java.util.HashSet<java.lang.String> r1 = bannedParamsConfig     // Catch:{ all -> 0x005d }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x005d }
            r1 = r1 ^ 1
            enabled = r1     // Catch:{ all -> 0x005d }
            return
        L_0x005d:
            r1 = move-exception
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.integrity.BannedParamManager.enable():void");
    }

    public static final void processFilterBannedParams(@Nullable Bundle bundle) {
        Class<BannedParamManager> cls = BannedParamManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                if (!enabled) {
                    return;
                }
                if (bundle != null) {
                    for (String remove : bannedParamsConfig) {
                        bundle.remove(remove);
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }
}
