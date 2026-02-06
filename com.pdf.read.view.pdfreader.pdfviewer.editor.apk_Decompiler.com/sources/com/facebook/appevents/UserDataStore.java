package com.facebook.appevents;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.util.Patterns;
import com.facebook.FacebookSdk;
import com.facebook.appevents.aam.MetadataRule;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.text.Regex;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class UserDataStore {
    @NotNull
    public static final String CITY = "ct";
    @NotNull
    public static final String COUNTRY = "country";
    @NotNull
    private static final String DATA_SEPARATOR = ",";
    @NotNull
    public static final String DATE_OF_BIRTH = "db";
    @NotNull
    public static final String EMAIL = "em";
    @NotNull
    public static final String FIRST_NAME = "fn";
    @NotNull
    public static final String GENDER = "ge";
    @NotNull
    public static final UserDataStore INSTANCE = new Object();
    @NotNull
    private static final String INTERNAL_USER_DATA_KEY = "com.facebook.appevents.UserDataStore.internalUserData";
    @NotNull
    public static final String LAST_NAME = "ln";
    private static final int MAX_NUM = 5;
    @NotNull
    public static final String PHONE = "ph";
    @NotNull
    public static final String STATE = "st";
    private static final String TAG = "UserDataStore";
    @NotNull
    private static final String USER_DATA_KEY = "com.facebook.appevents.UserDataStore.userData";
    @NotNull
    public static final String ZIP = "zp";
    @NotNull
    private static final ConcurrentHashMap<String, String> externalHashedUserData = new ConcurrentHashMap<>();
    @NotNull
    private static final AtomicBoolean initialized = new AtomicBoolean(false);
    @NotNull
    private static final ConcurrentHashMap<String, String> internalHashedUserData = new ConcurrentHashMap<>();
    private static SharedPreferences sharedPreferences;

    public static void HISPj7KHQ7(Bundle bundle) {
        Class<UserDataStore> cls = UserDataStore.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                if (!initialized.get()) {
                    Log.w(TAG, "initStore should have been called before calling setUserData");
                    INSTANCE.BsUTWEAMAI();
                }
                UserDataStore userDataStore = INSTANCE;
                userDataStore.cWbN6pumKk(bundle);
                userDataStore.SJowARcXwM(USER_DATA_KEY, Utility.mapToJsonStr(externalHashedUserData));
                userDataStore.SJowARcXwM(INTERNAL_USER_DATA_KEY, Utility.mapToJsonStr(internalHashedUserData));
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static void Wja3o2vx62(String str, String str2) {
        Class<UserDataStore> cls = UserDataStore.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(str2, "$value");
                if (!initialized.get()) {
                    INSTANCE.BsUTWEAMAI();
                }
                SharedPreferences sharedPreferences2 = sharedPreferences;
                if (sharedPreferences2 != null) {
                    sharedPreferences2.edit().putString(str, str2).apply();
                } else {
                    C8255OooO0o0.Ooooo00("sharedPreferences");
                    throw null;
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void clear() {
        Class<UserDataStore> cls = UserDataStore.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                InternalAppEventsLogger.Companion.getAnalyticsExecutor().execute(new Wja3o2vx62(4));
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static void eyd3OXAZgV() {
        Class<UserDataStore> cls = UserDataStore.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                if (!initialized.get()) {
                    Log.w(TAG, "initStore should have been called before calling setUserData");
                    INSTANCE.BsUTWEAMAI();
                }
                externalHashedUserData.clear();
                SharedPreferences sharedPreferences2 = sharedPreferences;
                if (sharedPreferences2 != null) {
                    sharedPreferences2.edit().putString(USER_DATA_KEY, (String) null).apply();
                } else {
                    C8255OooO0o0.Ooooo00("sharedPreferences");
                    throw null;
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    @NotNull
    public static final String getAllHashedUserData() {
        Class<UserDataStore> cls = UserDataStore.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            if (!initialized.get()) {
                INSTANCE.BsUTWEAMAI();
            }
            HashMap hashMap = new HashMap();
            hashMap.putAll(externalHashedUserData);
            hashMap.putAll(INSTANCE.DxDJysLV5r());
            return Utility.mapToJsonStr(hashMap);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @NotNull
    public static final String getHashedUserData$facebook_core_release() {
        Class<UserDataStore> cls = UserDataStore.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            if (!initialized.get()) {
                Log.w(TAG, "initStore should have been called before calling setUserID");
                INSTANCE.BsUTWEAMAI();
            }
            return Utility.mapToJsonStr(externalHashedUserData);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final void initStore() {
        Class<UserDataStore> cls = UserDataStore.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                if (!initialized.get()) {
                    INSTANCE.BsUTWEAMAI();
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00a8, code lost:
        if (r7 != null) goto L_0x00ac;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void setInternalUd(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.String> r12) {
        /*
            java.lang.Class<com.facebook.appevents.UserDataStore> r0 = com.facebook.appevents.UserDataStore.class
            boolean r1 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r0)
            if (r1 == 0) goto L_0x0009
            return
        L_0x0009:
            java.lang.String r1 = "ud"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r1)     // Catch:{ all -> 0x001c }
            java.util.concurrent.atomic.AtomicBoolean r1 = initialized     // Catch:{ all -> 0x001c }
            boolean r1 = r1.get()     // Catch:{ all -> 0x001c }
            if (r1 != 0) goto L_0x001f
            com.facebook.appevents.UserDataStore r1 = INSTANCE     // Catch:{ all -> 0x001c }
            r1.BsUTWEAMAI()     // Catch:{ all -> 0x001c }
            goto L_0x001f
        L_0x001c:
            r12 = move-exception
            goto L_0x0109
        L_0x001f:
            java.util.Set r12 = r12.entrySet()     // Catch:{ all -> 0x001c }
            java.util.Iterator r12 = r12.iterator()     // Catch:{ all -> 0x001c }
        L_0x0027:
            boolean r1 = r12.hasNext()     // Catch:{ all -> 0x001c }
            if (r1 == 0) goto L_0x00fb
            java.lang.Object r1 = r12.next()     // Catch:{ all -> 0x001c }
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch:{ all -> 0x001c }
            java.lang.Object r2 = r1.getKey()     // Catch:{ all -> 0x001c }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x001c }
            java.lang.Object r1 = r1.getValue()     // Catch:{ all -> 0x001c }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x001c }
            com.facebook.appevents.UserDataStore r3 = INSTANCE     // Catch:{ all -> 0x001c }
            int r4 = r1.length()     // Catch:{ all -> 0x001c }
            r5 = 1
            int r4 = r4 - r5
            r6 = 0
            r7 = r6
            r8 = r7
        L_0x004a:
            if (r7 > r4) goto L_0x006f
            if (r8 != 0) goto L_0x0050
            r9 = r7
            goto L_0x0051
        L_0x0050:
            r9 = r4
        L_0x0051:
            char r9 = r1.charAt(r9)     // Catch:{ all -> 0x001c }
            r10 = 32
            int r9 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r9, r10)     // Catch:{ all -> 0x001c }
            if (r9 > 0) goto L_0x005f
            r9 = r5
            goto L_0x0060
        L_0x005f:
            r9 = r6
        L_0x0060:
            if (r8 != 0) goto L_0x0069
            if (r9 != 0) goto L_0x0066
            r8 = r5
            goto L_0x004a
        L_0x0066:
            int r7 = r7 + 1
            goto L_0x004a
        L_0x0069:
            if (r9 != 0) goto L_0x006c
            goto L_0x006f
        L_0x006c:
            int r4 = r4 + -1
            goto L_0x004a
        L_0x006f:
            int r4 = r4 + 1
            java.lang.CharSequence r1 = r1.subSequence(r7, r4)     // Catch:{ all -> 0x001c }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x001c }
            java.lang.String r1 = r3.R7N8DF4OVS(r2, r1)     // Catch:{ all -> 0x001c }
            java.lang.String r1 = com.facebook.internal.Utility.sha256hash((java.lang.String) r1)     // Catch:{ all -> 0x001c }
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r3 = internalHashedUserData     // Catch:{ all -> 0x001c }
            boolean r4 = r3.containsKey(r2)     // Catch:{ all -> 0x001c }
            if (r4 == 0) goto L_0x00f6
            java.lang.Object r3 = r3.get(r2)     // Catch:{ all -> 0x001c }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x001c }
            java.lang.String r4 = ","
            if (r3 == 0) goto L_0x00aa
            kotlin.text.Regex r7 = new kotlin.text.Regex     // Catch:{ all -> 0x001c }
            r7.<init>((java.lang.String) r4)     // Catch:{ all -> 0x001c }
            java.util.List r7 = r7.split(r3, r6)     // Catch:{ all -> 0x001c }
            if (r7 == 0) goto L_0x00aa
            java.util.Collection r7 = (java.util.Collection) r7     // Catch:{ all -> 0x001c }
            java.lang.String[] r8 = new java.lang.String[r6]     // Catch:{ all -> 0x001c }
            java.lang.Object[] r7 = r7.toArray(r8)     // Catch:{ all -> 0x001c }
            java.lang.String[] r7 = (java.lang.String[]) r7     // Catch:{ all -> 0x001c }
            if (r7 != 0) goto L_0x00ac
        L_0x00aa:
            java.lang.String[] r7 = new java.lang.String[r6]     // Catch:{ all -> 0x001c }
        L_0x00ac:
            int r8 = r7.length     // Catch:{ all -> 0x001c }
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r7, r8)     // Catch:{ all -> 0x001c }
            java.util.Set r8 = oOOO0O0O.oO0oO0.C8194OooOooO.OooooOO(r8)     // Catch:{ all -> 0x001c }
            boolean r9 = r8.contains(r1)     // Catch:{ all -> 0x001c }
            if (r9 == 0) goto L_0x00bc
            return
        L_0x00bc:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x001c }
            r9.<init>()     // Catch:{ all -> 0x001c }
            int r10 = r7.length     // Catch:{ all -> 0x001c }
            if (r10 != 0) goto L_0x00c8
            r9.append(r1)     // Catch:{ all -> 0x001c }
            goto L_0x00eb
        L_0x00c8:
            int r10 = r7.length     // Catch:{ all -> 0x001c }
            r11 = 5
            if (r10 >= r11) goto L_0x00d6
            r9.append(r3)     // Catch:{ all -> 0x001c }
            r9.append(r4)     // Catch:{ all -> 0x001c }
            r9.append(r1)     // Catch:{ all -> 0x001c }
            goto L_0x00eb
        L_0x00d6:
            if (r5 >= r11) goto L_0x00e3
            r3 = r7[r5]     // Catch:{ all -> 0x001c }
            r9.append(r3)     // Catch:{ all -> 0x001c }
            r9.append(r4)     // Catch:{ all -> 0x001c }
            int r5 = r5 + 1
            goto L_0x00d6
        L_0x00e3:
            r9.append(r1)     // Catch:{ all -> 0x001c }
            r1 = r7[r6]     // Catch:{ all -> 0x001c }
            r8.remove(r1)     // Catch:{ all -> 0x001c }
        L_0x00eb:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r1 = internalHashedUserData     // Catch:{ all -> 0x001c }
            java.lang.String r3 = r9.toString()     // Catch:{ all -> 0x001c }
            r1.put(r2, r3)     // Catch:{ all -> 0x001c }
            goto L_0x0027
        L_0x00f6:
            r3.put(r2, r1)     // Catch:{ all -> 0x001c }
            goto L_0x0027
        L_0x00fb:
            com.facebook.appevents.UserDataStore r12 = INSTANCE     // Catch:{ all -> 0x001c }
            java.lang.String r1 = "com.facebook.appevents.UserDataStore.internalUserData"
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r2 = internalHashedUserData     // Catch:{ all -> 0x001c }
            java.lang.String r2 = com.facebook.internal.Utility.mapToJsonStr(r2)     // Catch:{ all -> 0x001c }
            r12.SJowARcXwM(r1, r2)     // Catch:{ all -> 0x001c }
            return
        L_0x0109:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r12, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.UserDataStore.setInternalUd(java.util.Map):void");
    }

    public static final void setUserDataAndHash(@Nullable Bundle bundle) {
        Class<UserDataStore> cls = UserDataStore.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                InternalAppEventsLogger.Companion.getAnalyticsExecutor().execute(new DxDJysLV5r(bundle, 1));
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public final synchronized void BsUTWEAMAI() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                AtomicBoolean atomicBoolean = initialized;
                if (!atomicBoolean.get()) {
                    SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(FacebookSdk.getApplicationContext());
                    C8255OooO0o0.OooOO0o(defaultSharedPreferences, "getDefaultSharedPreferen….getApplicationContext())");
                    sharedPreferences = defaultSharedPreferences;
                    String string = defaultSharedPreferences.getString(USER_DATA_KEY, "");
                    if (string == null) {
                        string = "";
                    }
                    SharedPreferences sharedPreferences2 = sharedPreferences;
                    if (sharedPreferences2 != null) {
                        String string2 = sharedPreferences2.getString(INTERNAL_USER_DATA_KEY, "");
                        if (string2 == null) {
                            string2 = "";
                        }
                        externalHashedUserData.putAll(Utility.jsonStrToMap(string));
                        internalHashedUserData.putAll(Utility.jsonStrToMap(string2));
                        atomicBoolean.set(true);
                        return;
                    }
                    C8255OooO0o0.Ooooo00("sharedPreferences");
                    throw null;
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final HashMap DxDJysLV5r() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            HashMap hashMap = new HashMap();
            Set<String> enabledRuleNames = MetadataRule.Companion.getEnabledRuleNames();
            for (String next : internalHashedUserData.keySet()) {
                if (enabledRuleNames.contains(next)) {
                    hashMap.put(next, internalHashedUserData.get(next));
                }
            }
            return hashMap;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public final String R7N8DF4OVS(String str, String str2) {
        String str3;
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            int length = str2.length() - 1;
            int i = 0;
            boolean z = false;
            while (true) {
                if (i > length) {
                    break;
                }
                boolean z2 = C8255OooO0o0.OooOOo(str2.charAt(!z ? i : length), 32) <= 0;
                if (!z) {
                    if (!z2) {
                        z = true;
                    } else {
                        i++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            String lowerCase = str2.subSequence(i, length + 1).toString().toLowerCase();
            C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase()");
            if (EMAIL.equals(str)) {
                if (Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                    return lowerCase;
                }
                Log.e(TAG, "Setting email failure: this is not a valid email address");
                return "";
            } else if (PHONE.equals(str)) {
                return new Regex("[^0-9]").replace((CharSequence) lowerCase, "");
            } else {
                if (!GENDER.equals(str)) {
                    return lowerCase;
                }
                if (lowerCase.length() > 0) {
                    str3 = lowerCase.substring(0, 1);
                    C8255OooO0o0.OooOO0o(str3, "this as java.lang.String…ing(startIndex, endIndex)");
                } else {
                    str3 = "";
                }
                if (!"f".equals(str3)) {
                    if (!"m".equals(str3)) {
                        Log.e(TAG, "Setting gender failure: the supported value for gender is f or m");
                        return "";
                    }
                }
                return str3;
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public final void SJowARcXwM(String str, String str2) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                FacebookSdk.getExecutor().execute(new BsUTWEAMAI(str, str2, 0));
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void cWbN6pumKk(Bundle bundle) {
        if (!CrashShieldHandler.isObjectCrashing(this) && bundle != null) {
            try {
                for (String next : bundle.keySet()) {
                    Object obj = bundle.get(next);
                    if (obj != null) {
                        String obj2 = obj.toString();
                        boolean z = false;
                        if (!CrashShieldHandler.isObjectCrashing(this)) {
                            z = new Regex("[A-Fa-f0-9]{64}").matches(obj2);
                        }
                        if (z) {
                            ConcurrentHashMap<String, String> concurrentHashMap = externalHashedUserData;
                            String lowerCase = obj2.toLowerCase();
                            C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase()");
                            concurrentHashMap.put(next, lowerCase);
                        } else {
                            C8255OooO0o0.OooOO0o(next, "key");
                            String sha256hash = Utility.sha256hash(R7N8DF4OVS(next, obj2));
                            if (sha256hash != null) {
                                externalHashedUserData.put(next, sha256hash);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public static final void setUserDataAndHash(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) {
        Class<UserDataStore> cls = UserDataStore.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                Bundle bundle = new Bundle();
                if (str != null) {
                    bundle.putString(EMAIL, str);
                }
                if (str2 != null) {
                    bundle.putString(FIRST_NAME, str2);
                }
                if (str3 != null) {
                    bundle.putString("ln", str3);
                }
                if (str4 != null) {
                    bundle.putString(PHONE, str4);
                }
                if (str5 != null) {
                    bundle.putString(DATE_OF_BIRTH, str5);
                }
                if (str6 != null) {
                    bundle.putString(GENDER, str6);
                }
                if (str7 != null) {
                    bundle.putString(CITY, str7);
                }
                if (str8 != null) {
                    bundle.putString(STATE, str8);
                }
                if (str9 != null) {
                    bundle.putString(ZIP, str9);
                }
                if (str10 != null) {
                    bundle.putString("country", str10);
                }
                setUserDataAndHash(bundle);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }
}
