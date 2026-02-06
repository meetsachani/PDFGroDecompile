package com.facebook.appevents.integrity;

import android.os.Bundle;
import com.facebook.FacebookSdk;
import com.facebook.internal.FetchedAppSettings;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.text.Regex;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class StdParamsEnforcementManager {
    @NotNull
    public static final StdParamsEnforcementManager INSTANCE = new Object();
    private static boolean enabled;
    @NotNull
    private static Map<String, HashSet<String>> enumRestrictionsConfig = new HashMap();
    @NotNull
    private static Map<String, HashSet<String>> regexRestrictionsConfig = new HashMap();

    public static final void disable() {
        Class<StdParamsEnforcementManager> cls = StdParamsEnforcementManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                enabled = false;
                regexRestrictionsConfig = new HashMap();
                enumRestrictionsConfig = new HashMap();
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void enable() {
        StdParamsEnforcementManager stdParamsEnforcementManager;
        Class<StdParamsEnforcementManager> cls = StdParamsEnforcementManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                if (!enabled) {
                    stdParamsEnforcementManager = INSTANCE;
                    stdParamsEnforcementManager.getClass();
                    boolean z = false;
                    if (!CrashShieldHandler.isObjectCrashing(stdParamsEnforcementManager)) {
                        FetchedAppSettings queryAppSettings = FetchedAppSettingsManager.queryAppSettings(FacebookSdk.getApplicationId(), false);
                        if (queryAppSettings != null) {
                            stdParamsEnforcementManager.HISPj7KHQ7(queryAppSettings.getSchemaRestrictions());
                        }
                    }
                    if (regexRestrictionsConfig.isEmpty()) {
                        if (!enumRestrictionsConfig.isEmpty()) {
                        }
                        enabled = z;
                    }
                    z = true;
                    enabled = z;
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void processFilterParamSchemaBlocking(@Nullable Bundle bundle) {
        StdParamsEnforcementManager stdParamsEnforcementManager;
        Class<StdParamsEnforcementManager> cls = StdParamsEnforcementManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                if (!enabled) {
                    return;
                }
                if (bundle != null) {
                    ArrayList<String> arrayList = new ArrayList<>();
                    for (String next : bundle.keySet()) {
                        String valueOf = String.valueOf(bundle.get(next));
                        boolean z = false;
                        boolean z2 = regexRestrictionsConfig.get(next) != null;
                        boolean z3 = enumRestrictionsConfig.get(next) != null;
                        if (z2 || z3) {
                            stdParamsEnforcementManager = INSTANCE;
                            Set set = regexRestrictionsConfig.get(next);
                            stdParamsEnforcementManager.getClass();
                            if (!CrashShieldHandler.isObjectCrashing(stdParamsEnforcementManager) && set != null) {
                                Iterable iterable = set;
                                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                                    Iterator it2 = iterable.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (new Regex((String) it2.next()).matches(valueOf)) {
                                                z = true;
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                }
                            }
                            boolean Wja3o2vx62 = INSTANCE.Wja3o2vx62(valueOf, enumRestrictionsConfig.get(next));
                            if (!z && !Wja3o2vx62) {
                                C8255OooO0o0.OooOO0o(next, "key");
                                arrayList.add(next);
                            }
                        }
                    }
                    for (String remove : arrayList) {
                        bundle.remove(remove);
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:27|28) */
    /* JADX WARNING: Can't wrap try/catch for region: R(2:43|44) */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0060, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        r9 = new java.util.HashSet<>();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r9, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:?, code lost:
        enumRestrictionsConfig.remove(r5);
        regexRestrictionsConfig.remove(r5);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0064 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x00a2 */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0019 A[Catch:{ all -> 0x0083 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00b0 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(org.json.JSONArray r13) {
        /*
            r12 = this;
            java.lang.String r0 = "key"
            boolean r1 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r12)
            if (r1 == 0) goto L_0x0009
            return
        L_0x0009:
            if (r13 == 0) goto L_0x00b4
            boolean r1 = enabled     // Catch:{ all -> 0x0083 }
            if (r1 == 0) goto L_0x0011
            goto L_0x00b4
        L_0x0011:
            int r1 = r13.length()     // Catch:{ all -> 0x0083 }
            r2 = 0
            r3 = r2
        L_0x0017:
            if (r3 >= r1) goto L_0x00b0
            org.json.JSONObject r4 = r13.getJSONObject(r3)     // Catch:{ all -> 0x0083 }
            java.lang.String r5 = r4.getString(r0)     // Catch:{ all -> 0x0083 }
            if (r5 == 0) goto L_0x00ac
            int r6 = r5.length()     // Catch:{ all -> 0x0083 }
            if (r6 != 0) goto L_0x002b
            goto L_0x00ac
        L_0x002b:
            java.lang.String r6 = "value"
            org.json.JSONArray r4 = r4.getJSONArray(r6)     // Catch:{ Exception -> 0x00a2 }
            int r6 = r4.length()     // Catch:{ Exception -> 0x00a2 }
            r7 = r2
        L_0x0036:
            if (r7 >= r6) goto L_0x00ac
            org.json.JSONObject r8 = r4.getJSONObject(r7)     // Catch:{ Exception -> 0x00a2 }
            java.lang.String r9 = "require_exact_match"
            boolean r8 = r8.getBoolean(r9)     // Catch:{ Exception -> 0x00a2 }
            org.json.JSONObject r9 = r4.getJSONObject(r7)     // Catch:{ Exception -> 0x00a2 }
            java.lang.String r10 = "potential_matches"
            org.json.JSONArray r9 = r9.getJSONArray(r10)     // Catch:{ Exception -> 0x00a2 }
            boolean r10 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r12)     // Catch:{ Exception -> 0x00a2 }
            r11 = 0
            if (r10 == 0) goto L_0x0054
            goto L_0x006d
        L_0x0054:
            java.util.HashSet r9 = com.facebook.internal.Utility.convertJSONArrayToHashSet(r9)     // Catch:{ Exception -> 0x0064 }
            if (r9 != 0) goto L_0x0062
            java.util.HashSet r9 = new java.util.HashSet     // Catch:{ Exception -> 0x0064 }
            r9.<init>()     // Catch:{ Exception -> 0x0064 }
            goto L_0x0062
        L_0x0060:
            r9 = move-exception
            goto L_0x006a
        L_0x0062:
            r11 = r9
            goto L_0x006d
        L_0x0064:
            java.util.HashSet r9 = new java.util.HashSet     // Catch:{ all -> 0x0060 }
            r9.<init>()     // Catch:{ all -> 0x0060 }
            goto L_0x0062
        L_0x006a:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r9, r12)     // Catch:{ Exception -> 0x00a2 }
        L_0x006d:
            if (r8 == 0) goto L_0x0089
            java.util.Map<java.lang.String, java.util.HashSet<java.lang.String>> r8 = enumRestrictionsConfig     // Catch:{ Exception -> 0x00a2 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r0)     // Catch:{ Exception -> 0x00a2 }
            java.util.Map<java.lang.String, java.util.HashSet<java.lang.String>> r9 = enumRestrictionsConfig     // Catch:{ Exception -> 0x00a2 }
            java.lang.Object r9 = r9.get(r5)     // Catch:{ Exception -> 0x00a2 }
            java.util.HashSet r9 = (java.util.HashSet) r9     // Catch:{ Exception -> 0x00a2 }
            if (r9 == 0) goto L_0x0085
            r9.addAll(r11)     // Catch:{ Exception -> 0x00a2 }
            r11 = r9
            goto L_0x0085
        L_0x0083:
            r13 = move-exception
            goto L_0x00b1
        L_0x0085:
            r8.put(r5, r11)     // Catch:{ Exception -> 0x00a2 }
            goto L_0x009f
        L_0x0089:
            java.util.Map<java.lang.String, java.util.HashSet<java.lang.String>> r8 = regexRestrictionsConfig     // Catch:{ Exception -> 0x00a2 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r0)     // Catch:{ Exception -> 0x00a2 }
            java.util.Map<java.lang.String, java.util.HashSet<java.lang.String>> r9 = regexRestrictionsConfig     // Catch:{ Exception -> 0x00a2 }
            java.lang.Object r9 = r9.get(r5)     // Catch:{ Exception -> 0x00a2 }
            java.util.HashSet r9 = (java.util.HashSet) r9     // Catch:{ Exception -> 0x00a2 }
            if (r9 == 0) goto L_0x009c
            r9.addAll(r11)     // Catch:{ Exception -> 0x00a2 }
            r11 = r9
        L_0x009c:
            r8.put(r5, r11)     // Catch:{ Exception -> 0x00a2 }
        L_0x009f:
            int r7 = r7 + 1
            goto L_0x0036
        L_0x00a2:
            java.util.Map<java.lang.String, java.util.HashSet<java.lang.String>> r4 = enumRestrictionsConfig     // Catch:{ all -> 0x0083 }
            r4.remove(r5)     // Catch:{ all -> 0x0083 }
            java.util.Map<java.lang.String, java.util.HashSet<java.lang.String>> r4 = regexRestrictionsConfig     // Catch:{ all -> 0x0083 }
            r4.remove(r5)     // Catch:{ all -> 0x0083 }
        L_0x00ac:
            int r3 = r3 + 1
            goto L_0x0017
        L_0x00b0:
            return
        L_0x00b1:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r13, r12)
        L_0x00b4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.integrity.StdParamsEnforcementManager.HISPj7KHQ7(org.json.JSONArray):void");
    }

    public final boolean Wja3o2vx62(String str, Set set) {
        if (CrashShieldHandler.isObjectCrashing(this) || set == null) {
            return false;
        }
        try {
            Iterable<String> iterable = set;
            if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                return false;
            }
            for (String lowerCase : iterable) {
                Locale locale = Locale.ROOT;
                String lowerCase2 = lowerCase.toLowerCase(locale);
                C8255OooO0o0.OooOO0o(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                String lowerCase3 = str.toLowerCase(locale);
                C8255OooO0o0.OooOO0o(lowerCase3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                if (lowerCase2.equals(lowerCase3)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return false;
        }
    }
}
