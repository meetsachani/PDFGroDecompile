package com.facebook.internal;

import com.facebook.FacebookRequestError;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

public final class FacebookRequestErrorClassification {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    public static final int EC_APP_NOT_INSTALLED = 412;
    public static final int EC_APP_TOO_MANY_CALLS = 4;
    public static final int EC_INVALID_SESSION = 102;
    public static final int EC_INVALID_TOKEN = 190;
    public static final int EC_RATE = 9;
    public static final int EC_SERVICE_UNAVAILABLE = 2;
    public static final int EC_TOO_MANY_USER_ACTION_CALLS = 341;
    public static final int EC_USER_TOO_MANY_CALLS = 17;
    public static final int ESC_APP_INACTIVE = 493;
    public static final int ESC_APP_NOT_INSTALLED = 458;
    @NotNull
    public static final String KEY_LOGIN_RECOVERABLE = "login_recoverable";
    @NotNull
    public static final String KEY_NAME = "name";
    @NotNull
    public static final String KEY_OTHER = "other";
    @NotNull
    public static final String KEY_RECOVERY_MESSAGE = "recovery_message";
    @NotNull
    public static final String KEY_TRANSIENT = "transient";
    /* access modifiers changed from: private */
    @Nullable
    public static FacebookRequestErrorClassification defaultInstance;
    @Nullable
    private final Map<Integer, Set<Integer>> loginRecoverableErrors;
    @Nullable
    private final String loginRecoverableRecoveryMessage;
    @Nullable
    private final Map<Integer, Set<Integer>> otherErrors;
    @Nullable
    private final String otherRecoveryMessage;
    @Nullable
    private final Map<Integer, Set<Integer>> transientErrors;
    @Nullable
    private final String transientRecoveryMessage;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public static FacebookRequestErrorClassification HISPj7KHQ7() {
            return new FacebookRequestErrorClassification((Map<Integer, ? extends Set<Integer>>) null, HISPj7KHQ7.cWbN6pumKk(new Pair(2, null), new Pair(4, null), new Pair(9, null), new Pair(17, null), new Pair(Integer.valueOf(FacebookRequestErrorClassification.EC_TOO_MANY_USER_ACTION_CALLS), null)), HISPj7KHQ7.cWbN6pumKk(new Pair(102, null), new Pair(Integer.valueOf(FacebookRequestErrorClassification.EC_INVALID_TOKEN), null), new Pair(412, null)), (String) null, (String) null, (String) null);
        }

        public static HashMap Wja3o2vx62(JSONObject jSONObject) {
            int optInt;
            HashSet hashSet;
            JSONArray optJSONArray = jSONObject.optJSONArray(FirebaseAnalytics.Param.ITEMS);
            if (optJSONArray == null || optJSONArray.length() == 0) {
                return null;
            }
            HashMap hashMap = new HashMap();
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (!(optJSONObject == null || (optInt = optJSONObject.optInt("code")) == 0)) {
                    JSONArray optJSONArray2 = optJSONObject.optJSONArray("subcodes");
                    if (optJSONArray2 == null || optJSONArray2.length() <= 0) {
                        hashSet = null;
                    } else {
                        hashSet = new HashSet();
                        int length2 = optJSONArray2.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            int optInt2 = optJSONArray2.optInt(i2);
                            if (optInt2 != 0) {
                                hashSet.add(Integer.valueOf(optInt2));
                            }
                        }
                    }
                    hashMap.put(Integer.valueOf(optInt), hashSet);
                }
            }
            return hashMap;
        }

        public static /* synthetic */ void getDefaultErrorClassification$annotations() {
        }

        @Nullable
        public final FacebookRequestErrorClassification createFromJSON(@Nullable JSONArray jSONArray) {
            String optString;
            if (jSONArray == null) {
                return null;
            }
            int length = jSONArray.length();
            HashMap hashMap = null;
            HashMap hashMap2 = null;
            HashMap hashMap3 = null;
            String str = null;
            String str2 = null;
            String str3 = null;
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (!(optJSONObject == null || (optString = optJSONObject.optString("name")) == null)) {
                    if (optString.equalsIgnoreCase("other")) {
                        str = optJSONObject.optString(FacebookRequestErrorClassification.KEY_RECOVERY_MESSAGE, (String) null);
                        hashMap = Wja3o2vx62(optJSONObject);
                    } else if (optString.equalsIgnoreCase(FacebookRequestErrorClassification.KEY_TRANSIENT)) {
                        str2 = optJSONObject.optString(FacebookRequestErrorClassification.KEY_RECOVERY_MESSAGE, (String) null);
                        hashMap2 = Wja3o2vx62(optJSONObject);
                    } else if (optString.equalsIgnoreCase(FacebookRequestErrorClassification.KEY_LOGIN_RECOVERABLE)) {
                        str3 = optJSONObject.optString(FacebookRequestErrorClassification.KEY_RECOVERY_MESSAGE, (String) null);
                        hashMap3 = Wja3o2vx62(optJSONObject);
                    }
                }
            }
            return new FacebookRequestErrorClassification(hashMap, hashMap2, hashMap3, str, str2, str3);
        }

        @NotNull
        public final synchronized FacebookRequestErrorClassification getDefaultErrorClassification() {
            FacebookRequestErrorClassification access$getDefaultInstance$cp;
            try {
                if (FacebookRequestErrorClassification.defaultInstance == null) {
                    FacebookRequestErrorClassification.defaultInstance = HISPj7KHQ7();
                }
                access$getDefaultInstance$cp = FacebookRequestErrorClassification.defaultInstance;
                C8255OooO0o0.OooOO0O(access$getDefaultInstance$cp, "null cannot be cast to non-null type com.facebook.internal.FacebookRequestErrorClassification");
            } catch (Throwable th) {
                throw th;
            }
            return access$getDefaultInstance$cp;
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.facebook.FacebookRequestError$Category[] r0 = com.facebook.FacebookRequestError.Category.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.facebook.FacebookRequestError$Category r1 = com.facebook.FacebookRequestError.Category.OTHER     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.facebook.FacebookRequestError$Category r1 = com.facebook.FacebookRequestError.Category.LOGIN_RECOVERABLE     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.facebook.FacebookRequestError$Category r1 = com.facebook.FacebookRequestError.Category.TRANSIENT     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                $EnumSwitchMapping$0 = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.FacebookRequestErrorClassification.WhenMappings.<clinit>():void");
        }
    }

    public FacebookRequestErrorClassification(@Nullable Map<Integer, ? extends Set<Integer>> map, @Nullable Map<Integer, ? extends Set<Integer>> map2, @Nullable Map<Integer, ? extends Set<Integer>> map3, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.otherErrors = map;
        this.transientErrors = map2;
        this.loginRecoverableErrors = map3;
        this.otherRecoveryMessage = str;
        this.transientRecoveryMessage = str2;
        this.loginRecoverableRecoveryMessage = str3;
    }

    @Nullable
    public static final FacebookRequestErrorClassification createFromJSON(@Nullable JSONArray jSONArray) {
        return Companion.createFromJSON(jSONArray);
    }

    @NotNull
    public static final synchronized FacebookRequestErrorClassification getDefaultErrorClassification() {
        FacebookRequestErrorClassification defaultErrorClassification;
        synchronized (FacebookRequestErrorClassification.class) {
            defaultErrorClassification = Companion.getDefaultErrorClassification();
        }
        return defaultErrorClassification;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0065, code lost:
        r2 = r1.transientErrors.get(java.lang.Integer.valueOf(r2));
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.facebook.FacebookRequestError.Category classify(int r2, int r3, boolean r4) {
        /*
            r1 = this;
            if (r4 == 0) goto L_0x0005
            com.facebook.FacebookRequestError$Category r2 = com.facebook.FacebookRequestError.Category.TRANSIENT
            return r2
        L_0x0005:
            java.util.Map<java.lang.Integer, java.util.Set<java.lang.Integer>> r4 = r1.otherErrors
            if (r4 == 0) goto L_0x002e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            boolean r4 = r4.containsKey(r0)
            if (r4 == 0) goto L_0x002e
            java.util.Map<java.lang.Integer, java.util.Set<java.lang.Integer>> r4 = r1.otherErrors
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.lang.Object r4 = r4.get(r0)
            java.util.Set r4 = (java.util.Set) r4
            if (r4 == 0) goto L_0x002b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            boolean r4 = r4.contains(r0)
            if (r4 == 0) goto L_0x002e
        L_0x002b:
            com.facebook.FacebookRequestError$Category r2 = com.facebook.FacebookRequestError.Category.OTHER
            return r2
        L_0x002e:
            java.util.Map<java.lang.Integer, java.util.Set<java.lang.Integer>> r4 = r1.loginRecoverableErrors
            if (r4 == 0) goto L_0x0057
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            boolean r4 = r4.containsKey(r0)
            if (r4 == 0) goto L_0x0057
            java.util.Map<java.lang.Integer, java.util.Set<java.lang.Integer>> r4 = r1.loginRecoverableErrors
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.lang.Object r4 = r4.get(r0)
            java.util.Set r4 = (java.util.Set) r4
            if (r4 == 0) goto L_0x0054
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            boolean r4 = r4.contains(r0)
            if (r4 == 0) goto L_0x0057
        L_0x0054:
            com.facebook.FacebookRequestError$Category r2 = com.facebook.FacebookRequestError.Category.LOGIN_RECOVERABLE
            return r2
        L_0x0057:
            java.util.Map<java.lang.Integer, java.util.Set<java.lang.Integer>> r4 = r1.transientErrors
            if (r4 == 0) goto L_0x0080
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            boolean r4 = r4.containsKey(r0)
            if (r4 == 0) goto L_0x0080
            java.util.Map<java.lang.Integer, java.util.Set<java.lang.Integer>> r4 = r1.transientErrors
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r2 = r4.get(r2)
            java.util.Set r2 = (java.util.Set) r2
            if (r2 == 0) goto L_0x007d
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto L_0x0080
        L_0x007d:
            com.facebook.FacebookRequestError$Category r2 = com.facebook.FacebookRequestError.Category.TRANSIENT
            return r2
        L_0x0080:
            com.facebook.FacebookRequestError$Category r2 = com.facebook.FacebookRequestError.Category.OTHER
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.FacebookRequestErrorClassification.classify(int, int, boolean):com.facebook.FacebookRequestError$Category");
    }

    @Nullable
    public final Map<Integer, Set<Integer>> getLoginRecoverableErrors() {
        return this.loginRecoverableErrors;
    }

    @Nullable
    public final Map<Integer, Set<Integer>> getOtherErrors() {
        return this.otherErrors;
    }

    @Nullable
    public final String getRecoveryMessage(@Nullable FacebookRequestError.Category category) {
        int i = category == null ? -1 : WhenMappings.$EnumSwitchMapping$0[category.ordinal()];
        if (i == 1) {
            return this.otherRecoveryMessage;
        }
        if (i == 2) {
            return this.loginRecoverableRecoveryMessage;
        }
        if (i != 3) {
            return null;
        }
        return this.transientRecoveryMessage;
    }

    @Nullable
    public final Map<Integer, Set<Integer>> getTransientErrors() {
        return this.transientErrors;
    }
}
