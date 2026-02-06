package com.facebook;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.facebook.internal.Logger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class LegacyTokenHelper {
    @NotNull
    public static final String APPLICATION_ID_KEY = "com.facebook.TokenCachingStrategy.ApplicationId";
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String DECLINED_PERMISSIONS_KEY = "com.facebook.TokenCachingStrategy.DeclinedPermissions";
    @NotNull
    public static final String DEFAULT_CACHE_KEY = "com.facebook.SharedPreferencesTokenCachingStrategy.DEFAULT_KEY";
    @NotNull
    public static final String EXPIRATION_DATE_KEY = "com.facebook.TokenCachingStrategy.ExpirationDate";
    @NotNull
    public static final String EXPIRED_PERMISSIONS_KEY = "com.facebook.TokenCachingStrategy.ExpiredPermissions";
    private static final long INVALID_BUNDLE_MILLISECONDS = Long.MIN_VALUE;
    @NotNull
    private static final String IS_SSO_KEY = "com.facebook.TokenCachingStrategy.IsSSO";
    @NotNull
    private static final String JSON_VALUE = "value";
    @NotNull
    private static final String JSON_VALUE_ENUM_TYPE = "enumType";
    @NotNull
    private static final String JSON_VALUE_TYPE = "valueType";
    @NotNull
    public static final String LAST_REFRESH_DATE_KEY = "com.facebook.TokenCachingStrategy.LastRefreshDate";
    @NotNull
    public static final String PERMISSIONS_KEY = "com.facebook.TokenCachingStrategy.Permissions";
    private static final String TAG = "LegacyTokenHelper";
    @NotNull
    public static final String TOKEN_KEY = "com.facebook.TokenCachingStrategy.Token";
    @NotNull
    public static final String TOKEN_SOURCE_KEY = "com.facebook.TokenCachingStrategy.AccessTokenSource";
    @NotNull
    private static final String TYPE_BOOLEAN = "bool";
    @NotNull
    private static final String TYPE_BOOLEAN_ARRAY = "bool[]";
    @NotNull
    private static final String TYPE_BYTE = "byte";
    @NotNull
    private static final String TYPE_BYTE_ARRAY = "byte[]";
    @NotNull
    private static final String TYPE_CHAR = "char";
    @NotNull
    private static final String TYPE_CHAR_ARRAY = "char[]";
    @NotNull
    private static final String TYPE_DOUBLE = "double";
    @NotNull
    private static final String TYPE_DOUBLE_ARRAY = "double[]";
    @NotNull
    private static final String TYPE_ENUM = "enum";
    @NotNull
    private static final String TYPE_FLOAT = "float";
    @NotNull
    private static final String TYPE_FLOAT_ARRAY = "float[]";
    @NotNull
    private static final String TYPE_INTEGER = "int";
    @NotNull
    private static final String TYPE_INTEGER_ARRAY = "int[]";
    @NotNull
    private static final String TYPE_LONG = "long";
    @NotNull
    private static final String TYPE_LONG_ARRAY = "long[]";
    @NotNull
    private static final String TYPE_SHORT = "short";
    @NotNull
    private static final String TYPE_SHORT_ARRAY = "short[]";
    @NotNull
    private static final String TYPE_STRING = "string";
    @NotNull
    private static final String TYPE_STRING_LIST = "stringList";
    @NotNull
    private final SharedPreferences cache;
    @NotNull
    private final String cacheKey;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @Nullable
        public final String getApplicationId(@NotNull Bundle bundle) {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            return bundle.getString(LegacyTokenHelper.APPLICATION_ID_KEY);
        }

        @Nullable
        public final Date getExpirationDate(@NotNull Bundle bundle) {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            long j = bundle.getLong(LegacyTokenHelper.EXPIRATION_DATE_KEY, Long.MIN_VALUE);
            if (j == Long.MIN_VALUE) {
                return null;
            }
            return new Date(j);
        }

        public final long getExpirationMilliseconds(@NotNull Bundle bundle) {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            return bundle.getLong(LegacyTokenHelper.EXPIRATION_DATE_KEY);
        }

        @Nullable
        public final Date getLastRefreshDate(@NotNull Bundle bundle) {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            long j = bundle.getLong(LegacyTokenHelper.LAST_REFRESH_DATE_KEY, Long.MIN_VALUE);
            if (j == Long.MIN_VALUE) {
                return null;
            }
            return new Date(j);
        }

        public final long getLastRefreshMilliseconds(@NotNull Bundle bundle) {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            return bundle.getLong(LegacyTokenHelper.LAST_REFRESH_DATE_KEY);
        }

        @Nullable
        public final Set<String> getPermissions(@NotNull Bundle bundle) {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            ArrayList<String> stringArrayList = bundle.getStringArrayList(LegacyTokenHelper.PERMISSIONS_KEY);
            if (stringArrayList == null) {
                return null;
            }
            return new HashSet(stringArrayList);
        }

        @Nullable
        public final AccessTokenSource getSource(@NotNull Bundle bundle) {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            return bundle.containsKey(LegacyTokenHelper.TOKEN_SOURCE_KEY) ? (AccessTokenSource) bundle.getSerializable(LegacyTokenHelper.TOKEN_SOURCE_KEY) : bundle.getBoolean(LegacyTokenHelper.IS_SSO_KEY) ? AccessTokenSource.FACEBOOK_APPLICATION_WEB : AccessTokenSource.WEB_VIEW;
        }

        @Nullable
        public final String getToken(@NotNull Bundle bundle) {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            return bundle.getString(LegacyTokenHelper.TOKEN_KEY);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:3:0x0004, code lost:
            r1 = r7.getString(com.facebook.LegacyTokenHelper.TOKEN_KEY);
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean hasTokenInformation(@org.jetbrains.annotations.Nullable android.os.Bundle r7) {
            /*
                r6 = this;
                r0 = 0
                if (r7 != 0) goto L_0x0004
                return r0
            L_0x0004:
                java.lang.String r1 = "com.facebook.TokenCachingStrategy.Token"
                java.lang.String r1 = r7.getString(r1)
                if (r1 == 0) goto L_0x0020
                int r1 = r1.length()
                if (r1 != 0) goto L_0x0013
                goto L_0x0020
            L_0x0013:
                java.lang.String r1 = "com.facebook.TokenCachingStrategy.ExpirationDate"
                r2 = 0
                long r4 = r7.getLong(r1, r2)
                int r7 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                if (r7 == 0) goto L_0x0020
                r0 = 1
            L_0x0020:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.LegacyTokenHelper.Companion.hasTokenInformation(android.os.Bundle):boolean");
        }

        public final void putApplicationId(@NotNull Bundle bundle, @Nullable String str) {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            bundle.putString(LegacyTokenHelper.APPLICATION_ID_KEY, str);
        }

        public final void putDeclinedPermissions(@NotNull Bundle bundle, @NotNull Collection<String> collection) {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            C8255OooO0o0.OooOOO0(collection, "value");
            bundle.putStringArrayList(LegacyTokenHelper.DECLINED_PERMISSIONS_KEY, new ArrayList(collection));
        }

        public final void putExpirationDate(@NotNull Bundle bundle, @NotNull Date date) {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            C8255OooO0o0.OooOOO0(date, "value");
            bundle.putLong(LegacyTokenHelper.EXPIRATION_DATE_KEY, date.getTime());
        }

        public final void putExpirationMilliseconds(@NotNull Bundle bundle, long j) {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            bundle.putLong(LegacyTokenHelper.EXPIRATION_DATE_KEY, j);
        }

        public final void putExpiredPermissions(@NotNull Bundle bundle, @NotNull Collection<String> collection) {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            C8255OooO0o0.OooOOO0(collection, "value");
            bundle.putStringArrayList(LegacyTokenHelper.EXPIRED_PERMISSIONS_KEY, new ArrayList(collection));
        }

        public final void putLastRefreshDate(@NotNull Bundle bundle, @NotNull Date date) {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            C8255OooO0o0.OooOOO0(date, "value");
            bundle.putLong(LegacyTokenHelper.LAST_REFRESH_DATE_KEY, date.getTime());
        }

        public final void putLastRefreshMilliseconds(@NotNull Bundle bundle, long j) {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            bundle.putLong(LegacyTokenHelper.LAST_REFRESH_DATE_KEY, j);
        }

        public final void putPermissions(@NotNull Bundle bundle, @NotNull Collection<String> collection) {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            C8255OooO0o0.OooOOO0(collection, "value");
            bundle.putStringArrayList(LegacyTokenHelper.PERMISSIONS_KEY, new ArrayList(collection));
        }

        public final void putSource(@NotNull Bundle bundle, @NotNull AccessTokenSource accessTokenSource) {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            C8255OooO0o0.OooOOO0(accessTokenSource, "value");
            bundle.putSerializable(LegacyTokenHelper.TOKEN_SOURCE_KEY, accessTokenSource);
        }

        public final void putToken(@NotNull Bundle bundle, @NotNull String str) {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            C8255OooO0o0.OooOOO0(str, "value");
            bundle.putString(LegacyTokenHelper.TOKEN_KEY, str);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LegacyTokenHelper(@NotNull Context context) {
        this(context, (String) null, 2, (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    /* JADX WARNING: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x018b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void Wja3o2vx62(java.lang.String r8, android.os.Bundle r9, android.content.SharedPreferences.Editor r10) {
        /*
            java.lang.Object r9 = r9.get(r8)
            if (r9 != 0) goto L_0x0007
            return
        L_0x0007:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            boolean r1 = r9 instanceof java.lang.Byte
            r2 = 0
            java.lang.String r3 = "value"
            if (r1 == 0) goto L_0x0022
            java.lang.Number r9 = (java.lang.Number) r9
            byte r9 = r9.byteValue()
            r0.put(r3, r9)
            java.lang.String r9 = "byte"
        L_0x001e:
            r1 = r2
            r2 = r9
            goto L_0x0189
        L_0x0022:
            boolean r1 = r9 instanceof java.lang.Short
            if (r1 == 0) goto L_0x0032
            java.lang.Number r9 = (java.lang.Number) r9
            short r9 = r9.shortValue()
            r0.put(r3, r9)
            java.lang.String r9 = "short"
            goto L_0x001e
        L_0x0032:
            boolean r1 = r9 instanceof java.lang.Integer
            if (r1 == 0) goto L_0x0042
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r0.put(r3, r9)
            java.lang.String r9 = "int"
            goto L_0x001e
        L_0x0042:
            boolean r1 = r9 instanceof java.lang.Long
            if (r1 == 0) goto L_0x0052
            java.lang.Number r9 = (java.lang.Number) r9
            long r4 = r9.longValue()
            r0.put(r3, r4)
            java.lang.String r9 = "long"
            goto L_0x001e
        L_0x0052:
            boolean r1 = r9 instanceof java.lang.Float
            if (r1 == 0) goto L_0x0063
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            double r4 = (double) r9
            r0.put(r3, r4)
            java.lang.String r9 = "float"
            goto L_0x001e
        L_0x0063:
            boolean r1 = r9 instanceof java.lang.Double
            if (r1 == 0) goto L_0x0073
            java.lang.Number r9 = (java.lang.Number) r9
            double r4 = r9.doubleValue()
            r0.put(r3, r4)
            java.lang.String r9 = "double"
            goto L_0x001e
        L_0x0073:
            boolean r1 = r9 instanceof java.lang.Boolean
            if (r1 == 0) goto L_0x0083
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            r0.put(r3, r9)
            java.lang.String r9 = "bool"
            goto L_0x001e
        L_0x0083:
            boolean r1 = r9 instanceof java.lang.Character
            if (r1 == 0) goto L_0x0091
            java.lang.String r9 = r9.toString()
            r0.put(r3, r9)
            java.lang.String r9 = "char"
            goto L_0x001e
        L_0x0091:
            boolean r1 = r9 instanceof java.lang.String
            if (r1 == 0) goto L_0x009b
            r0.put(r3, r9)
            java.lang.String r9 = "string"
            goto L_0x001e
        L_0x009b:
            boolean r1 = r9 instanceof java.lang.Enum
            if (r1 == 0) goto L_0x00b7
            java.lang.String r1 = r9.toString()
            r0.put(r3, r1)
            java.lang.Class r9 = r9.getClass()
            java.lang.String r9 = r9.getName()
            java.lang.String r1 = "enumType"
            r0.put(r1, r9)
            java.lang.String r9 = "enum"
            goto L_0x001e
        L_0x00b7:
            org.json.JSONArray r1 = new org.json.JSONArray
            r1.<init>()
            boolean r4 = r9 instanceof byte[]
            r5 = 0
            if (r4 == 0) goto L_0x00d2
            byte[] r9 = (byte[]) r9
            int r2 = r9.length
        L_0x00c4:
            if (r5 >= r2) goto L_0x00ce
            byte r4 = r9[r5]
            r1.put(r4)
            int r5 = r5 + 1
            goto L_0x00c4
        L_0x00ce:
            java.lang.String r2 = "byte[]"
            goto L_0x0189
        L_0x00d2:
            boolean r4 = r9 instanceof short[]
            if (r4 == 0) goto L_0x00e7
            short[] r9 = (short[]) r9
            int r2 = r9.length
        L_0x00d9:
            if (r5 >= r2) goto L_0x00e3
            short r4 = r9[r5]
            r1.put(r4)
            int r5 = r5 + 1
            goto L_0x00d9
        L_0x00e3:
            java.lang.String r2 = "short[]"
            goto L_0x0189
        L_0x00e7:
            boolean r4 = r9 instanceof int[]
            if (r4 == 0) goto L_0x00fc
            int[] r9 = (int[]) r9
            int r2 = r9.length
        L_0x00ee:
            if (r5 >= r2) goto L_0x00f8
            r4 = r9[r5]
            r1.put(r4)
            int r5 = r5 + 1
            goto L_0x00ee
        L_0x00f8:
            java.lang.String r2 = "int[]"
            goto L_0x0189
        L_0x00fc:
            boolean r4 = r9 instanceof long[]
            if (r4 == 0) goto L_0x0111
            long[] r9 = (long[]) r9
            int r2 = r9.length
        L_0x0103:
            if (r5 >= r2) goto L_0x010d
            r6 = r9[r5]
            r1.put(r6)
            int r5 = r5 + 1
            goto L_0x0103
        L_0x010d:
            java.lang.String r2 = "long[]"
            goto L_0x0189
        L_0x0111:
            boolean r4 = r9 instanceof float[]
            if (r4 == 0) goto L_0x0127
            float[] r9 = (float[]) r9
            int r2 = r9.length
        L_0x0118:
            if (r5 >= r2) goto L_0x0123
            r4 = r9[r5]
            double r6 = (double) r4
            r1.put(r6)
            int r5 = r5 + 1
            goto L_0x0118
        L_0x0123:
            java.lang.String r2 = "float[]"
            goto L_0x0189
        L_0x0127:
            boolean r4 = r9 instanceof double[]
            if (r4 == 0) goto L_0x013b
            double[] r9 = (double[]) r9
            int r2 = r9.length
        L_0x012e:
            if (r5 >= r2) goto L_0x0138
            r6 = r9[r5]
            r1.put(r6)
            int r5 = r5 + 1
            goto L_0x012e
        L_0x0138:
            java.lang.String r2 = "double[]"
            goto L_0x0189
        L_0x013b:
            boolean r4 = r9 instanceof boolean[]
            if (r4 == 0) goto L_0x014f
            boolean[] r9 = (boolean[]) r9
            int r2 = r9.length
        L_0x0142:
            if (r5 >= r2) goto L_0x014c
            boolean r4 = r9[r5]
            r1.put(r4)
            int r5 = r5 + 1
            goto L_0x0142
        L_0x014c:
            java.lang.String r2 = "bool[]"
            goto L_0x0189
        L_0x014f:
            boolean r4 = r9 instanceof char[]
            if (r4 == 0) goto L_0x0167
            char[] r9 = (char[]) r9
            int r2 = r9.length
        L_0x0156:
            if (r5 >= r2) goto L_0x0164
            char r4 = r9[r5]
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r1.put(r4)
            int r5 = r5 + 1
            goto L_0x0156
        L_0x0164:
            java.lang.String r2 = "char[]"
            goto L_0x0189
        L_0x0167:
            boolean r4 = r9 instanceof java.util.List
            if (r4 == 0) goto L_0x0188
            java.util.List r9 = (java.util.List) r9
            java.util.Iterator r9 = r9.iterator()
        L_0x0171:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L_0x0185
            java.lang.Object r2 = r9.next()
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L_0x0181
            java.lang.Object r2 = org.json.JSONObject.NULL
        L_0x0181:
            r1.put(r2)
            goto L_0x0171
        L_0x0185:
            java.lang.String r2 = "stringList"
            goto L_0x0189
        L_0x0188:
            r1 = r2
        L_0x0189:
            if (r2 == 0) goto L_0x01a1
            java.lang.String r9 = "valueType"
            r0.put(r9, r2)
            if (r1 == 0) goto L_0x0195
            r0.putOpt(r3, r1)
        L_0x0195:
            java.lang.String r9 = r0.toString()
            java.lang.String r0 = "json.toString()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r9, r0)
            r10.putString(r8, r9)
        L_0x01a1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.LegacyTokenHelper.Wja3o2vx62(java.lang.String, android.os.Bundle, android.content.SharedPreferences$Editor):void");
    }

    @Nullable
    public static final String getApplicationId(@NotNull Bundle bundle) {
        return Companion.getApplicationId(bundle);
    }

    @Nullable
    public static final Date getExpirationDate(@NotNull Bundle bundle) {
        return Companion.getExpirationDate(bundle);
    }

    public static final long getExpirationMilliseconds(@NotNull Bundle bundle) {
        return Companion.getExpirationMilliseconds(bundle);
    }

    @Nullable
    public static final Date getLastRefreshDate(@NotNull Bundle bundle) {
        return Companion.getLastRefreshDate(bundle);
    }

    public static final long getLastRefreshMilliseconds(@NotNull Bundle bundle) {
        return Companion.getLastRefreshMilliseconds(bundle);
    }

    @Nullable
    public static final Set<String> getPermissions(@NotNull Bundle bundle) {
        return Companion.getPermissions(bundle);
    }

    @Nullable
    public static final AccessTokenSource getSource(@NotNull Bundle bundle) {
        return Companion.getSource(bundle);
    }

    @Nullable
    public static final String getToken(@NotNull Bundle bundle) {
        return Companion.getToken(bundle);
    }

    public static final boolean hasTokenInformation(@Nullable Bundle bundle) {
        return Companion.hasTokenInformation(bundle);
    }

    public static final void putApplicationId(@NotNull Bundle bundle, @Nullable String str) {
        Companion.putApplicationId(bundle, str);
    }

    public static final void putDeclinedPermissions(@NotNull Bundle bundle, @NotNull Collection<String> collection) {
        Companion.putDeclinedPermissions(bundle, collection);
    }

    public static final void putExpirationDate(@NotNull Bundle bundle, @NotNull Date date) {
        Companion.putExpirationDate(bundle, date);
    }

    public static final void putExpirationMilliseconds(@NotNull Bundle bundle, long j) {
        Companion.putExpirationMilliseconds(bundle, j);
    }

    public static final void putExpiredPermissions(@NotNull Bundle bundle, @NotNull Collection<String> collection) {
        Companion.putExpiredPermissions(bundle, collection);
    }

    public static final void putLastRefreshDate(@NotNull Bundle bundle, @NotNull Date date) {
        Companion.putLastRefreshDate(bundle, date);
    }

    public static final void putLastRefreshMilliseconds(@NotNull Bundle bundle, long j) {
        Companion.putLastRefreshMilliseconds(bundle, j);
    }

    public static final void putPermissions(@NotNull Bundle bundle, @NotNull Collection<String> collection) {
        Companion.putPermissions(bundle, collection);
    }

    public static final void putSource(@NotNull Bundle bundle, @NotNull AccessTokenSource accessTokenSource) {
        Companion.putSource(bundle, accessTokenSource);
    }

    public static final void putToken(@NotNull Bundle bundle, @NotNull String str) {
        Companion.putToken(bundle, str);
    }

    public final void HISPj7KHQ7(Bundle bundle, String str) {
        String str2;
        String string;
        String string2 = this.cache.getString(str, JsonUtils.EMPTY_JSON);
        if (string2 != null) {
            JSONObject jSONObject = new JSONObject(string2);
            String string3 = jSONObject.getString(JSON_VALUE_TYPE);
            if (string3 != null) {
                int i = 0;
                switch (string3.hashCode()) {
                    case -1573317553:
                        if (string3.equals(TYPE_STRING_LIST)) {
                            JSONArray jSONArray = jSONObject.getJSONArray("value");
                            int length = jSONArray.length();
                            ArrayList arrayList = new ArrayList(length);
                            while (i < length) {
                                Object obj = jSONArray.get(i);
                                if (obj == JSONObject.NULL) {
                                    str2 = null;
                                } else {
                                    C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.String");
                                    str2 = (String) obj;
                                }
                                arrayList.add(i, str2);
                                i++;
                            }
                            bundle.putStringArrayList(str, arrayList);
                            return;
                        }
                        return;
                    case -1383386164:
                        if (string3.equals(TYPE_BOOLEAN_ARRAY)) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("value");
                            int length2 = jSONArray2.length();
                            boolean[] zArr = new boolean[length2];
                            while (i < length2) {
                                zArr[i] = jSONArray2.getBoolean(i);
                                i++;
                            }
                            bundle.putBooleanArray(str, zArr);
                            return;
                        }
                        return;
                    case -1374008726:
                        if (string3.equals(TYPE_BYTE_ARRAY)) {
                            JSONArray jSONArray3 = jSONObject.getJSONArray("value");
                            int length3 = jSONArray3.length();
                            byte[] bArr = new byte[length3];
                            while (i < length3) {
                                bArr[i] = (byte) jSONArray3.getInt(i);
                                i++;
                            }
                            bundle.putByteArray(str, bArr);
                            return;
                        }
                        return;
                    case -1361632968:
                        if (string3.equals(TYPE_CHAR_ARRAY)) {
                            JSONArray jSONArray4 = jSONObject.getJSONArray("value");
                            int length4 = jSONArray4.length();
                            char[] cArr = new char[length4];
                            for (int i2 = 0; i2 < length4; i2++) {
                                String string4 = jSONArray4.getString(i2);
                                if (string4 != null && string4.length() == 1) {
                                    cArr[i2] = string4.charAt(0);
                                }
                            }
                            bundle.putCharArray(str, cArr);
                            return;
                        }
                        return;
                    case -1325958191:
                        if (string3.equals(TYPE_DOUBLE)) {
                            bundle.putDouble(str, jSONObject.getDouble("value"));
                            return;
                        }
                        return;
                    case -1097129250:
                        if (string3.equals(TYPE_LONG_ARRAY)) {
                            JSONArray jSONArray5 = jSONObject.getJSONArray("value");
                            int length5 = jSONArray5.length();
                            long[] jArr = new long[length5];
                            while (i < length5) {
                                jArr[i] = jSONArray5.getLong(i);
                                i++;
                            }
                            bundle.putLongArray(str, jArr);
                            return;
                        }
                        return;
                    case -891985903:
                        if (string3.equals(TYPE_STRING)) {
                            bundle.putString(str, jSONObject.getString("value"));
                            return;
                        }
                        return;
                    case -766441794:
                        if (string3.equals(TYPE_FLOAT_ARRAY)) {
                            JSONArray jSONArray6 = jSONObject.getJSONArray("value");
                            int length6 = jSONArray6.length();
                            float[] fArr = new float[length6];
                            while (i < length6) {
                                fArr[i] = (float) jSONArray6.getDouble(i);
                                i++;
                            }
                            bundle.putFloatArray(str, fArr);
                            return;
                        }
                        return;
                    case 104431:
                        if (string3.equals(TYPE_INTEGER)) {
                            bundle.putInt(str, jSONObject.getInt("value"));
                            return;
                        }
                        return;
                    case 3029738:
                        if (string3.equals(TYPE_BOOLEAN)) {
                            bundle.putBoolean(str, jSONObject.getBoolean("value"));
                            return;
                        }
                        return;
                    case 3039496:
                        if (string3.equals(TYPE_BYTE)) {
                            bundle.putByte(str, (byte) jSONObject.getInt("value"));
                            return;
                        }
                        return;
                    case 3052374:
                        if (string3.equals(TYPE_CHAR) && (string = jSONObject.getString("value")) != null && string.length() == 1) {
                            bundle.putChar(str, string.charAt(0));
                            return;
                        }
                        return;
                    case 3118337:
                        if (string3.equals(TYPE_ENUM)) {
                            try {
                                bundle.putSerializable(str, Enum.valueOf(Class.forName(jSONObject.getString(JSON_VALUE_ENUM_TYPE)), jSONObject.getString("value")));
                                return;
                            } catch (ClassNotFoundException | IllegalArgumentException unused) {
                                return;
                            }
                        } else {
                            return;
                        }
                    case 3327612:
                        if (string3.equals(TYPE_LONG)) {
                            bundle.putLong(str, jSONObject.getLong("value"));
                            return;
                        }
                        return;
                    case 97526364:
                        if (string3.equals(TYPE_FLOAT)) {
                            bundle.putFloat(str, (float) jSONObject.getDouble("value"));
                            return;
                        }
                        return;
                    case 100361105:
                        if (string3.equals(TYPE_INTEGER_ARRAY)) {
                            JSONArray jSONArray7 = jSONObject.getJSONArray("value");
                            int length7 = jSONArray7.length();
                            int[] iArr = new int[length7];
                            while (i < length7) {
                                iArr[i] = jSONArray7.getInt(i);
                                i++;
                            }
                            bundle.putIntArray(str, iArr);
                            return;
                        }
                        return;
                    case 109413500:
                        if (string3.equals(TYPE_SHORT)) {
                            bundle.putShort(str, (short) jSONObject.getInt("value"));
                            return;
                        }
                        return;
                    case 1359468275:
                        if (string3.equals(TYPE_DOUBLE_ARRAY)) {
                            JSONArray jSONArray8 = jSONObject.getJSONArray("value");
                            int length8 = jSONArray8.length();
                            double[] dArr = new double[length8];
                            while (i < length8) {
                                dArr[i] = jSONArray8.getDouble(i);
                                i++;
                            }
                            bundle.putDoubleArray(str, dArr);
                            return;
                        }
                        return;
                    case 2067161310:
                        if (string3.equals(TYPE_SHORT_ARRAY)) {
                            JSONArray jSONArray9 = jSONObject.getJSONArray("value");
                            int length9 = jSONArray9.length();
                            short[] sArr = new short[length9];
                            while (i < length9) {
                                sArr[i] = (short) jSONArray9.getInt(i);
                                i++;
                            }
                            bundle.putShortArray(str, sArr);
                            return;
                        }
                        return;
                    default:
                        return;
                }
            }
        } else {
            throw new IllegalStateException("Required value was null.".toString());
        }
    }

    public final void clear() {
        this.cache.edit().clear().apply();
    }

    @Nullable
    public final Bundle load() {
        Bundle bundle = new Bundle();
        for (String next : this.cache.getAll().keySet()) {
            try {
                C8255OooO0o0.OooOO0o(next, "key");
                HISPj7KHQ7(bundle, next);
            } catch (JSONException e) {
                Logger.Companion companion = Logger.Companion;
                LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
                String str = TAG;
                C8255OooO0o0.OooOO0o(str, "TAG");
                companion.log(loggingBehavior, 5, str, "Error reading cached value for key: '" + next + "' -- " + e);
                return null;
            }
        }
        return bundle;
    }

    public final void save(@NotNull Bundle bundle) {
        C8255OooO0o0.OooOOO0(bundle, "bundle");
        SharedPreferences.Editor edit = this.cache.edit();
        for (String next : bundle.keySet()) {
            try {
                C8255OooO0o0.OooOO0o(next, "key");
                C8255OooO0o0.OooOO0o(edit, "editor");
                Wja3o2vx62(next, bundle, edit);
            } catch (JSONException e) {
                Logger.Companion companion = Logger.Companion;
                LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
                String str = TAG;
                C8255OooO0o0.OooOO0o(str, "TAG");
                companion.log(loggingBehavior, 5, str, "Error processing value for key: '" + next + "' -- " + e);
                return;
            }
        }
        edit.apply();
    }

    public LegacyTokenHelper(@NotNull Context context, @Nullable String str) {
        C8255OooO0o0.OooOOO0(context, "context");
        str = (str == null || str.length() == 0) ? DEFAULT_CACHE_KEY : str;
        this.cacheKey = str;
        Context applicationContext = context.getApplicationContext();
        SharedPreferences sharedPreferences = (applicationContext != null ? applicationContext : context).getSharedPreferences(str, 0);
        C8255OooO0o0.OooOO0o(sharedPreferences, "context.getSharedPrefere…ey, Context.MODE_PRIVATE)");
        this.cache = sharedPreferences;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LegacyTokenHelper(Context context, String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(context, (i & 2) != 0 ? null : str);
    }
}
