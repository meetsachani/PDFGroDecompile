package com.facebook.appevents.integrity;

import android.os.Build;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.facebook.FacebookSdk;
import com.facebook.internal.FetchedAppSettings;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

public final class MACARuleMatchingManager {
    @NotNull
    public static final MACARuleMatchingManager INSTANCE = new Object();
    @Nullable
    private static JSONArray MACARules;
    private static boolean enabled;
    @NotNull
    private static String[] keys = {NotificationCompat.CATEGORY_EVENT, "_locale", "_appVersion", "_deviceOS", "_platform", "_deviceModel", "_nativeAppID", "_nativeAppShortVersion", "_timezone", "_carrier", "_deviceOSTypeName", "_deviceOSVersion", "_remainingDiskGB"};

    public static final void enable() {
        MACARuleMatchingManager mACARuleMatchingManager;
        Class<MACARuleMatchingManager> cls = MACARuleMatchingManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                mACARuleMatchingManager = INSTANCE;
                mACARuleMatchingManager.getClass();
                if (!CrashShieldHandler.isObjectCrashing(mACARuleMatchingManager)) {
                    FetchedAppSettings queryAppSettings = FetchedAppSettingsManager.queryAppSettings(FacebookSdk.getApplicationId(), false);
                    if (queryAppSettings != null) {
                        MACARules = queryAppSettings.getMACARuleMatchingSetting();
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
                return;
            }
            if (MACARules != null) {
                enabled = true;
            }
        }
    }

    public static final void generateInfo(@NotNull Bundle bundle, @NotNull String str) {
        Class<MACARuleMatchingManager> cls = MACARuleMatchingManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(bundle, "params");
                C8255OooO0o0.OooOOO0(str, NotificationCompat.CATEGORY_EVENT);
                bundle.putString(NotificationCompat.CATEGORY_EVENT, str);
                StringBuilder sb = new StringBuilder();
                Utility utility = Utility.INSTANCE;
                Locale locale = utility.getLocale();
                String str2 = null;
                String language = locale != null ? locale.getLanguage() : null;
                String str3 = "";
                if (language == null) {
                    language = str3;
                }
                sb.append(language);
                sb.append('_');
                Locale locale2 = utility.getLocale();
                if (locale2 != null) {
                    str2 = locale2.getCountry();
                }
                if (str2 == null) {
                    str2 = str3;
                }
                sb.append(str2);
                bundle.putString("_locale", sb.toString());
                String versionName = utility.getVersionName();
                if (versionName == null) {
                    versionName = str3;
                }
                bundle.putString("_appVersion", versionName);
                bundle.putString("_deviceOS", "ANDROID");
                bundle.putString("_platform", "mobile");
                String str4 = Build.MODEL;
                if (str4 == null) {
                    str4 = str3;
                }
                bundle.putString("_deviceModel", str4);
                bundle.putString("_nativeAppID", FacebookSdk.getApplicationId());
                String versionName2 = utility.getVersionName();
                if (versionName2 != null) {
                    str3 = versionName2;
                }
                bundle.putString("_nativeAppShortVersion", str3);
                bundle.putString("_timezone", utility.getDeviceTimeZoneName());
                bundle.putString("_carrier", utility.getCarrierName());
                bundle.putString("_deviceOSTypeName", "ANDROID");
                bundle.putString("_deviceOSVersion", Build.VERSION.RELEASE);
                bundle.putLong("_remainingDiskGB", utility.getAvailableExternalStorageGB());
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    @Nullable
    public static final String getKey(@NotNull JSONObject jSONObject) {
        Class<MACARuleMatchingManager> cls = MACARuleMatchingManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(jSONObject, "logic");
            Iterator<String> keys2 = jSONObject.keys();
            if (keys2.hasNext()) {
                return keys2.next();
            }
            return null;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @NotNull
    public static final String getMatchPropertyIDs(@Nullable Bundle bundle) {
        Class<MACARuleMatchingManager> cls = MACARuleMatchingManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            JSONArray jSONArray = MACARules;
            if (jSONArray == null) {
                return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
            }
            if (jSONArray != null && jSONArray.length() == 0) {
                return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
            }
            JSONArray jSONArray2 = MACARules;
            C8255OooO0o0.OooOO0O(jSONArray2, "null cannot be cast to non-null type org.json.JSONArray");
            ArrayList arrayList = new ArrayList();
            int length = jSONArray2.length();
            for (int i = 0; i < length; i++) {
                String optString = jSONArray2.optString(i);
                if (optString != null) {
                    JSONObject jSONObject = new JSONObject(optString);
                    long optLong = jSONObject.optLong("id");
                    if (optLong != 0) {
                        String optString2 = jSONObject.optString("rule");
                        if (optString2 != null) {
                            if (isMatchCCRule(optString2, bundle)) {
                                arrayList.add(Long.valueOf(optLong));
                            }
                        }
                    }
                }
            }
            String jSONArray3 = new JSONArray(arrayList).toString();
            C8255OooO0o0.OooOO0o(jSONArray3, "JSONArray(res).toString()");
            return jSONArray3;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @Nullable
    public static final ArrayList<String> getStringArrayList(@Nullable JSONArray jSONArray) {
        Class<MACARuleMatchingManager> cls = MACARuleMatchingManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls) || jSONArray == null) {
            return null;
        }
        try {
            ArrayList<String> arrayList = new ArrayList<>();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArray.get(i).toString());
            }
            return arrayList;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final boolean isMatchCCRule(@Nullable String str, @Nullable Bundle bundle) {
        Class<MACARuleMatchingManager> cls = MACARuleMatchingManager.class;
        if (!(CrashShieldHandler.isObjectCrashing(cls) || str == null || bundle == null)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String key = getKey(jSONObject);
                if (key == null) {
                    return false;
                }
                Object obj = jSONObject.get(key);
                int hashCode = key.hashCode();
                if (hashCode != 3555) {
                    if (hashCode != 96727) {
                        if (hashCode == 109267) {
                            if (key.equals("not")) {
                                return !isMatchCCRule(obj.toString(), bundle);
                            }
                        }
                    } else if (key.equals("and")) {
                        JSONArray jSONArray = (JSONArray) obj;
                        if (jSONArray == null) {
                            return false;
                        }
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            if (!isMatchCCRule(jSONArray.get(i).toString(), bundle)) {
                                return false;
                            }
                        }
                        return true;
                    }
                } else if (key.equals("or")) {
                    JSONArray jSONArray2 = (JSONArray) obj;
                    if (jSONArray2 == null) {
                        return false;
                    }
                    int length2 = jSONArray2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        if (isMatchCCRule(jSONArray2.get(i2).toString(), bundle)) {
                            return true;
                        }
                    }
                    return false;
                }
                JSONObject jSONObject2 = (JSONObject) obj;
                if (jSONObject2 == null) {
                    return false;
                }
                return stringComparison(key, jSONObject2, bundle);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
        return false;
    }

    public static final void processParameters(@Nullable Bundle bundle, @NotNull String str) {
        Class<MACARuleMatchingManager> cls = MACARuleMatchingManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(str, NotificationCompat.CATEGORY_EVENT);
                if (enabled && bundle != null) {
                    try {
                        generateInfo(bundle, str);
                        bundle.putString("_audiencePropertyIds", getMatchPropertyIDs(bundle));
                        bundle.putString("cs_maca", "1");
                        removeGeneratedInfo(bundle);
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void removeGeneratedInfo(@NotNull Bundle bundle) {
        Class<MACARuleMatchingManager> cls = MACARuleMatchingManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(bundle, "params");
                for (String remove : keys) {
                    bundle.remove(remove);
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:102:0x01be, code lost:
        if (oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6.toString(), r3) != false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x01da, code lost:
        if (java.lang.Double.parseDouble(r6.toString()) <= java.lang.Double.parseDouble(r3)) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x020a, code lost:
        if (java.lang.Double.parseDouble(r6.toString()) >= java.lang.Double.parseDouble(r3)) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x0218, code lost:
        if (r8 != null) goto L_0x021b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x021a, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x021f, code lost:
        if (r8.isEmpty() == false) goto L_0x0223;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x0223, code lost:
        r7 = r8.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x022b, code lost:
        if (r7.hasNext() == false) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x022d, code lost:
        r9 = java.util.Locale.ROOT;
        r8 = ((java.lang.String) r7.next()).toLowerCase(r9);
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        r9 = r6.toString().toLowerCase(r9);
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r9, "this as java.lang.String).toLowerCase(Locale.ROOT)");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x024c, code lost:
        if ((!r8.equals(r9)) != false) goto L_0x0227;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x025a, code lost:
        if (r8 != null) goto L_0x025d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x025c, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x0261, code lost:
        if (r8.isEmpty() == false) goto L_0x0265;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x0265, code lost:
        r7 = r8.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x026d, code lost:
        if (r7.hasNext() == false) goto L_0x034e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x026f, code lost:
        r9 = java.util.Locale.ROOT;
        r8 = ((java.lang.String) r7.next()).toLowerCase(r9);
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        r9 = r6.toString().toLowerCase(r9);
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r9, "this as java.lang.String).toLowerCase(Locale.ROOT)");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x028d, code lost:
        if (r8.equals(r9) == false) goto L_0x0269;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x0308, code lost:
        if (r8 != null) goto L_0x030b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x030a, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:178:0x031d, code lost:
        if (r8 != null) goto L_0x0320;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x031f, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0057, code lost:
        if (r6 == null) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:200:?, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:218:?, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:221:?, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:223:?, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:225:?, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:227:?, code lost:
        return oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6.toString(), r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:229:?, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:231:?, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:233:?, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:244:?, code lost:
        return r8.contains(r6.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:246:?, code lost:
        return r8.contains(r6.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:?, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0182, code lost:
        if (java.lang.Double.parseDouble(r6.toString()) < java.lang.Double.parseDouble(r3)) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x01a8, code lost:
        if (java.lang.Double.parseDouble(r6.toString()) > java.lang.Double.parseDouble(r3)) goto L_?;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean stringComparison(@org.jetbrains.annotations.NotNull java.lang.String r7, @org.jetbrains.annotations.NotNull org.json.JSONObject r8, @org.jetbrains.annotations.Nullable android.os.Bundle r9) {
        /*
            java.lang.Class<com.facebook.appevents.integrity.MACARuleMatchingManager> r0 = com.facebook.appevents.integrity.MACARuleMatchingManager.class
            boolean r1 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r0)
            r2 = 0
            if (r1 == 0) goto L_0x000a
            return r2
        L_0x000a:
            java.lang.String r1 = "variable"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r1)     // Catch:{ all -> 0x0042 }
            java.lang.String r1 = "values"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r1)     // Catch:{ all -> 0x0042 }
            java.lang.String r1 = getKey(r8)     // Catch:{ all -> 0x0042 }
            if (r1 != 0) goto L_0x001b
            return r2
        L_0x001b:
            java.lang.Object r3 = r8.get(r1)     // Catch:{ all -> 0x0042 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x0042 }
            org.json.JSONArray r8 = r8.optJSONArray(r1)     // Catch:{ all -> 0x0042 }
            java.util.ArrayList r8 = getStringArrayList(r8)     // Catch:{ all -> 0x0042 }
            java.lang.String r4 = "exists"
            boolean r4 = r1.equals(r4)     // Catch:{ all -> 0x0042 }
            r5 = 1
            if (r4 == 0) goto L_0x0046
            if (r9 == 0) goto L_0x0045
            boolean r7 = r9.containsKey(r7)     // Catch:{ all -> 0x0042 }
            boolean r8 = java.lang.Boolean.parseBoolean(r3)     // Catch:{ all -> 0x0042 }
            if (r7 != r8) goto L_0x0045
            r2 = r5
            goto L_0x0045
        L_0x0042:
            r7 = move-exception
            goto L_0x034f
        L_0x0045:
            return r2
        L_0x0046:
            java.lang.String r4 = "this as java.lang.String).toLowerCase(Locale.ROOT)"
            if (r9 == 0) goto L_0x0059
            java.util.Locale r6 = java.util.Locale.ROOT     // Catch:{ all -> 0x0042 }
            java.lang.String r6 = r7.toLowerCase(r6)     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r4)     // Catch:{ all -> 0x0042 }
            java.lang.Object r6 = r9.get(r6)     // Catch:{ all -> 0x0042 }
            if (r6 != 0) goto L_0x0066
        L_0x0059:
            if (r9 == 0) goto L_0x0061
            java.lang.Object r7 = r9.get(r7)     // Catch:{ all -> 0x0042 }
        L_0x005f:
            r6 = r7
            goto L_0x0063
        L_0x0061:
            r7 = 0
            goto L_0x005f
        L_0x0063:
            if (r6 != 0) goto L_0x0066
            return r2
        L_0x0066:
            int r7 = r1.hashCode()     // Catch:{ all -> 0x0042 }
            switch(r7) {
                case -1729128927: goto L_0x0329;
                case -1179774633: goto L_0x0314;
                case -1039699439: goto L_0x02ff;
                case -969266188: goto L_0x02ed;
                case -966353971: goto L_0x02d5;
                case -665609109: goto L_0x02cb;
                case -567445985: goto L_0x02b7;
                case -327990090: goto L_0x0291;
                case -159812115: goto L_0x0250;
                case -92753547: goto L_0x020e;
                case 60: goto L_0x01f2;
                case 61: goto L_0x01de;
                case 62: goto L_0x01c2;
                case 1084: goto L_0x01ac;
                case 1921: goto L_0x0190;
                case 1952: goto L_0x0186;
                case 1983: goto L_0x016a;
                case 3244: goto L_0x0160;
                case 3294: goto L_0x0156;
                case 3309: goto L_0x014c;
                case 3365: goto L_0x0142;
                case 3449: goto L_0x0138;
                case 3464: goto L_0x012e;
                case 3511: goto L_0x0124;
                case 102680: goto L_0x011a;
                case 107485: goto L_0x0110;
                case 108954: goto L_0x0106;
                case 127966736: goto L_0x00e2;
                case 127966857: goto L_0x00d8;
                case 363990325: goto L_0x00b4;
                case 1091487233: goto L_0x00aa;
                case 1918401035: goto L_0x0093;
                case 1961112862: goto L_0x006f;
                default: goto L_0x006d;
            }     // Catch:{ all -> 0x0042 }
        L_0x006d:
            goto L_0x034e
        L_0x006f:
            java.lang.String r7 = "i_starts_with"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x0079
            goto L_0x034e
        L_0x0079:
            java.lang.String r7 = r6.toString()     // Catch:{ all -> 0x0042 }
            java.util.Locale r8 = java.util.Locale.ROOT     // Catch:{ all -> 0x0042 }
            java.lang.String r7 = r7.toLowerCase(r8)     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r4)     // Catch:{ all -> 0x0042 }
            java.lang.String r8 = r3.toLowerCase(r8)     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r4)     // Catch:{ all -> 0x0042 }
            boolean r2 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r7, r8, r2)     // Catch:{ all -> 0x0042 }
            goto L_0x034e
        L_0x0093:
            java.lang.String r7 = "not_contains"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x009d
            goto L_0x034e
        L_0x009d:
            java.lang.String r7 = r6.toString()     // Catch:{ all -> 0x0042 }
            boolean r7 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r7, r3, r2)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x034e
        L_0x00a7:
            r2 = r5
            goto L_0x034e
        L_0x00aa:
            java.lang.String r7 = "i_is_not_any"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x0218
            goto L_0x034e
        L_0x00b4:
            java.lang.String r7 = "i_contains"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x00be
            goto L_0x034e
        L_0x00be:
            java.lang.String r7 = r6.toString()     // Catch:{ all -> 0x0042 }
            java.util.Locale r8 = java.util.Locale.ROOT     // Catch:{ all -> 0x0042 }
            java.lang.String r7 = r7.toLowerCase(r8)     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r4)     // Catch:{ all -> 0x0042 }
            java.lang.String r8 = r3.toLowerCase(r8)     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r4)     // Catch:{ all -> 0x0042 }
            boolean r2 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r7, r8, r2)     // Catch:{ all -> 0x0042 }
            goto L_0x034e
        L_0x00d8:
            java.lang.String r7 = "i_str_in"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x025a
            goto L_0x034e
        L_0x00e2:
            java.lang.String r7 = "i_str_eq"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x00ec
            goto L_0x034e
        L_0x00ec:
            java.lang.String r7 = r6.toString()     // Catch:{ all -> 0x0042 }
            java.util.Locale r8 = java.util.Locale.ROOT     // Catch:{ all -> 0x0042 }
            java.lang.String r7 = r7.toLowerCase(r8)     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r4)     // Catch:{ all -> 0x0042 }
            java.lang.String r8 = r3.toLowerCase(r8)     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r4)     // Catch:{ all -> 0x0042 }
            boolean r2 = r7.equals(r8)     // Catch:{ all -> 0x0042 }
            goto L_0x034e
        L_0x0106:
            java.lang.String r7 = "neq"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x01b6
            goto L_0x034e
        L_0x0110:
            java.lang.String r7 = "lte"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x019a
            goto L_0x034e
        L_0x011a:
            java.lang.String r7 = "gte"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x0174
            goto L_0x034e
        L_0x0124:
            java.lang.String r7 = "ne"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x01b6
            goto L_0x034e
        L_0x012e:
            java.lang.String r7 = "lt"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x01fc
            goto L_0x034e
        L_0x0138:
            java.lang.String r7 = "le"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x019a
            goto L_0x034e
        L_0x0142:
            java.lang.String r7 = "in"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x031d
            goto L_0x034e
        L_0x014c:
            java.lang.String r7 = "gt"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x01cc
            goto L_0x034e
        L_0x0156:
            java.lang.String r7 = "ge"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x0174
            goto L_0x034e
        L_0x0160:
            java.lang.String r7 = "eq"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x01e8
            goto L_0x034e
        L_0x016a:
            java.lang.String r7 = ">="
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x0174
            goto L_0x034e
        L_0x0174:
            java.lang.String r7 = r6.toString()     // Catch:{ all -> 0x0042 }
            double r7 = java.lang.Double.parseDouble(r7)     // Catch:{ all -> 0x0042 }
            double r0 = java.lang.Double.parseDouble(r3)     // Catch:{ all -> 0x0042 }
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 < 0) goto L_0x034e
            goto L_0x00a7
        L_0x0186:
            java.lang.String r7 = "=="
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x01e8
            goto L_0x034e
        L_0x0190:
            java.lang.String r7 = "<="
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x019a
            goto L_0x034e
        L_0x019a:
            java.lang.String r7 = r6.toString()     // Catch:{ all -> 0x0042 }
            double r7 = java.lang.Double.parseDouble(r7)     // Catch:{ all -> 0x0042 }
            double r0 = java.lang.Double.parseDouble(r3)     // Catch:{ all -> 0x0042 }
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 > 0) goto L_0x034e
            goto L_0x00a7
        L_0x01ac:
            java.lang.String r7 = "!="
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x01b6
            goto L_0x034e
        L_0x01b6:
            java.lang.String r7 = r6.toString()     // Catch:{ all -> 0x0042 }
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r3)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x034e
            goto L_0x00a7
        L_0x01c2:
            java.lang.String r7 = ">"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x01cc
            goto L_0x034e
        L_0x01cc:
            java.lang.String r7 = r6.toString()     // Catch:{ all -> 0x0042 }
            double r7 = java.lang.Double.parseDouble(r7)     // Catch:{ all -> 0x0042 }
            double r0 = java.lang.Double.parseDouble(r3)     // Catch:{ all -> 0x0042 }
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 <= 0) goto L_0x034e
            goto L_0x00a7
        L_0x01de:
            java.lang.String r7 = "="
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x01e8
            goto L_0x034e
        L_0x01e8:
            java.lang.String r7 = r6.toString()     // Catch:{ all -> 0x0042 }
            boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r3)     // Catch:{ all -> 0x0042 }
            goto L_0x034e
        L_0x01f2:
            java.lang.String r7 = "<"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x01fc
            goto L_0x034e
        L_0x01fc:
            java.lang.String r7 = r6.toString()     // Catch:{ all -> 0x0042 }
            double r7 = java.lang.Double.parseDouble(r7)     // Catch:{ all -> 0x0042 }
            double r0 = java.lang.Double.parseDouble(r3)     // Catch:{ all -> 0x0042 }
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 >= 0) goto L_0x034e
            goto L_0x00a7
        L_0x020e:
            java.lang.String r7 = "i_str_not_in"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x0218
            goto L_0x034e
        L_0x0218:
            if (r8 != 0) goto L_0x021b
            return r2
        L_0x021b:
            boolean r7 = r8.isEmpty()     // Catch:{ all -> 0x0042 }
            if (r7 == 0) goto L_0x0223
            goto L_0x00a7
        L_0x0223:
            java.util.Iterator r7 = r8.iterator()     // Catch:{ all -> 0x0042 }
        L_0x0227:
            boolean r8 = r7.hasNext()     // Catch:{ all -> 0x0042 }
            if (r8 == 0) goto L_0x00a7
            java.lang.Object r8 = r7.next()     // Catch:{ all -> 0x0042 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0042 }
            java.util.Locale r9 = java.util.Locale.ROOT     // Catch:{ all -> 0x0042 }
            java.lang.String r8 = r8.toLowerCase(r9)     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r4)     // Catch:{ all -> 0x0042 }
            java.lang.String r1 = r6.toString()     // Catch:{ all -> 0x0042 }
            java.lang.String r9 = r1.toLowerCase(r9)     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r9, r4)     // Catch:{ all -> 0x0042 }
            boolean r8 = r8.equals(r9)     // Catch:{ all -> 0x0042 }
            r8 = r8 ^ r5
            if (r8 != 0) goto L_0x0227
            goto L_0x034e
        L_0x0250:
            java.lang.String r7 = "i_is_any"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x025a
            goto L_0x034e
        L_0x025a:
            if (r8 != 0) goto L_0x025d
            return r2
        L_0x025d:
            boolean r7 = r8.isEmpty()     // Catch:{ all -> 0x0042 }
            if (r7 == 0) goto L_0x0265
            goto L_0x034e
        L_0x0265:
            java.util.Iterator r7 = r8.iterator()     // Catch:{ all -> 0x0042 }
        L_0x0269:
            boolean r8 = r7.hasNext()     // Catch:{ all -> 0x0042 }
            if (r8 == 0) goto L_0x034e
            java.lang.Object r8 = r7.next()     // Catch:{ all -> 0x0042 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0042 }
            java.util.Locale r9 = java.util.Locale.ROOT     // Catch:{ all -> 0x0042 }
            java.lang.String r8 = r8.toLowerCase(r9)     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r4)     // Catch:{ all -> 0x0042 }
            java.lang.String r1 = r6.toString()     // Catch:{ all -> 0x0042 }
            java.lang.String r9 = r1.toLowerCase(r9)     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r9, r4)     // Catch:{ all -> 0x0042 }
            boolean r8 = r8.equals(r9)     // Catch:{ all -> 0x0042 }
            if (r8 == 0) goto L_0x0269
            goto L_0x00a7
        L_0x0291:
            java.lang.String r7 = "i_str_neq"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x029b
            goto L_0x034e
        L_0x029b:
            java.lang.String r7 = r6.toString()     // Catch:{ all -> 0x0042 }
            java.util.Locale r8 = java.util.Locale.ROOT     // Catch:{ all -> 0x0042 }
            java.lang.String r7 = r7.toLowerCase(r8)     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r4)     // Catch:{ all -> 0x0042 }
            java.lang.String r8 = r3.toLowerCase(r8)     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r4)     // Catch:{ all -> 0x0042 }
            boolean r7 = r7.equals(r8)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x034e
            goto L_0x00a7
        L_0x02b7:
            java.lang.String r7 = "contains"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x02c1
            goto L_0x034e
        L_0x02c1:
            java.lang.String r7 = r6.toString()     // Catch:{ all -> 0x0042 }
            boolean r2 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r7, r3, r2)     // Catch:{ all -> 0x0042 }
            goto L_0x034e
        L_0x02cb:
            java.lang.String r7 = "is_not_any"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x0308
            goto L_0x034e
        L_0x02d5:
            java.lang.String r7 = "regex_match"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x02df
            goto L_0x034e
        L_0x02df:
            kotlin.text.Regex r7 = new kotlin.text.Regex     // Catch:{ all -> 0x0042 }
            r7.<init>((java.lang.String) r3)     // Catch:{ all -> 0x0042 }
            java.lang.String r8 = r6.toString()     // Catch:{ all -> 0x0042 }
            boolean r2 = r7.matches(r8)     // Catch:{ all -> 0x0042 }
            goto L_0x034e
        L_0x02ed:
            java.lang.String r7 = "starts_with"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x02f6
            goto L_0x034e
        L_0x02f6:
            java.lang.String r7 = r6.toString()     // Catch:{ all -> 0x0042 }
            boolean r2 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r7, r3, r2)     // Catch:{ all -> 0x0042 }
            goto L_0x034e
        L_0x02ff:
            java.lang.String r7 = "not_in"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x0308
            goto L_0x034e
        L_0x0308:
            if (r8 != 0) goto L_0x030b
            return r2
        L_0x030b:
            java.lang.String r7 = r6.toString()     // Catch:{ all -> 0x0042 }
            boolean r2 = r8.contains(r7)     // Catch:{ all -> 0x0042 }
            goto L_0x034e
        L_0x0314:
            java.lang.String r7 = "is_any"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x031d
            goto L_0x034e
        L_0x031d:
            if (r8 != 0) goto L_0x0320
            return r2
        L_0x0320:
            java.lang.String r7 = r6.toString()     // Catch:{ all -> 0x0042 }
            boolean r2 = r8.contains(r7)     // Catch:{ all -> 0x0042 }
            goto L_0x034e
        L_0x0329:
            java.lang.String r7 = "i_not_contains"
            boolean r7 = r1.equals(r7)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x0332
            goto L_0x034e
        L_0x0332:
            java.lang.String r7 = r6.toString()     // Catch:{ all -> 0x0042 }
            java.util.Locale r8 = java.util.Locale.ROOT     // Catch:{ all -> 0x0042 }
            java.lang.String r7 = r7.toLowerCase(r8)     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r4)     // Catch:{ all -> 0x0042 }
            java.lang.String r8 = r3.toLowerCase(r8)     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r4)     // Catch:{ all -> 0x0042 }
            boolean r7 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r7, r8, r2)     // Catch:{ all -> 0x0042 }
            if (r7 != 0) goto L_0x034e
            goto L_0x00a7
        L_0x034e:
            return r2
        L_0x034f:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r7, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.integrity.MACARuleMatchingManager.stringComparison(java.lang.String, org.json.JSONObject, android.os.Bundle):boolean");
    }
}
