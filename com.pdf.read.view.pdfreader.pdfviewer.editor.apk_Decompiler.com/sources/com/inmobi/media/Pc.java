package com.inmobi.media;

import com.inmobi.unifiedId.InMobiUnifiedIdInterface;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class Pc {
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r5v1 */
    /* JADX WARNING: type inference failed for: r5v3 */
    /* JADX WARNING: type inference failed for: r5v4, types: [int] */
    /* JADX WARNING: type inference failed for: r5v5 */
    /* JADX WARNING: type inference failed for: r5v6 */
    /* JADX WARNING: type inference failed for: r5v8 */
    /* JADX WARNING: type inference failed for: r5v9 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0144  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.inmobi.media.Qc a() {
        /*
            r1 = 1
            java.lang.String r2 = "ufids"
            java.util.LinkedHashMap r0 = com.inmobi.media.K2.a
            java.lang.String r0 = "signals"
            java.lang.String r3 = "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig"
            r4 = 0
            com.inmobi.commons.core.configs.Config r0 = com.inmobi.media.V4.a(r0, r3, r4)
            com.inmobi.commons.core.configs.SignalsConfig r0 = (com.inmobi.commons.core.configs.SignalsConfig) r0
            com.inmobi.commons.core.configs.SignalsConfig$UnifiedIdServiceConfig r0 = r0.getUnifiedIdServiceConfig()
            boolean r0 = r0.isEnabled()
            if (r0 != 0) goto L_0x001d
            com.inmobi.unifiedId.InMobiUnifiedIdService.reset()
        L_0x001d:
            if (r0 != 0) goto L_0x0025
            com.inmobi.media.Qc r0 = new com.inmobi.media.Qc
            r0.<init>()
            return r0
        L_0x0025:
            com.inmobi.media.Jc r0 = com.inmobi.media.Jc.a
            java.lang.Boolean r0 = r0.c()
            if (r0 == 0) goto L_0x0032
            boolean r0 = r0.booleanValue()
            goto L_0x0033
        L_0x0032:
            r0 = r1
        L_0x0033:
            if (r0 == 0) goto L_0x0038
            com.inmobi.unifiedId.InMobiUnifiedIdService.reset()
        L_0x0038:
            if (r0 == 0) goto L_0x0040
            com.inmobi.media.Qc r0 = new com.inmobi.media.Qc
            r0.<init>()
            return r0
        L_0x0040:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            org.json.JSONObject r5 = com.inmobi.media.C6030u5.a()
            if (r5 == 0) goto L_0x0051
            java.util.Iterator r0 = r5.keys()
            r6 = r0
            goto L_0x0052
        L_0x0051:
            r6 = r4
        L_0x0052:
            java.lang.String r7 = "envelope"
            java.lang.String r8 = "src"
            if (r6 == 0) goto L_0x009e
        L_0x0058:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x009e
            java.lang.Object r0 = r6.next()
            r9 = r0
            java.lang.String r9 = (java.lang.String) r9
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x007b }
            r0.<init>()     // Catch:{ JSONException -> 0x007b }
            r0.put(r8, r9)     // Catch:{ JSONException -> 0x007b }
            java.lang.Object r10 = r5.get(r9)     // Catch:{ JSONException -> 0x007b }
            r0.put(r7, r10)     // Catch:{ JSONException -> 0x007b }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r9)     // Catch:{ JSONException -> 0x007b }
            r3.put(r9, r0)     // Catch:{ JSONException -> 0x007b }
            goto L_0x0058
        L_0x007b:
            r0 = move-exception
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = " Error in looping through publisher provided unif id "
            r10.<init>(r11)
            java.lang.String r0 = r0.getMessage()
            r10.append(r0)
            java.lang.String r0 = "  \n                                        "
            r10.append(r0)
            java.lang.Object r0 = r5.get(r9)
            r10.append(r0)
            java.lang.String r0 = r10.toString()
            oOOO0O0O.oO0oOo00.OooOO0O.Oooooo(r0)
            goto L_0x0058
        L_0x009e:
            org.json.JSONObject r0 = com.inmobi.media.C6030u5.b()
            r5 = 0
            if (r0 == 0) goto L_0x0117
            boolean r6 = r0.has(r2)     // Catch:{ JSONException -> 0x0114 }
            if (r6 == 0) goto L_0x0117
            org.json.JSONArray r2 = r0.getJSONArray(r2)     // Catch:{ JSONException -> 0x0114 }
            int r6 = r2.length()     // Catch:{ JSONException -> 0x0114 }
            r9 = r5
            r10 = r9
        L_0x00b5:
            if (r5 >= r6) goto L_0x0109
            org.json.JSONObject r11 = r2.getJSONObject(r5)     // Catch:{ JSONException -> 0x0110 }
            boolean r11 = r11.has(r8)     // Catch:{ JSONException -> 0x0110 }
            if (r11 == 0) goto L_0x00ca
            org.json.JSONObject r11 = r2.getJSONObject(r5)     // Catch:{ JSONException -> 0x0110 }
            java.lang.String r11 = r11.getString(r8)     // Catch:{ JSONException -> 0x0110 }
            goto L_0x00cb
        L_0x00ca:
            r11 = r4
        L_0x00cb:
            org.json.JSONObject r12 = r2.getJSONObject(r5)     // Catch:{ JSONException -> 0x0110 }
            boolean r12 = r12.has(r7)     // Catch:{ JSONException -> 0x0110 }
            if (r12 == 0) goto L_0x00de
            org.json.JSONObject r12 = r2.getJSONObject(r5)     // Catch:{ JSONException -> 0x0110 }
            java.lang.String r12 = r12.getString(r7)     // Catch:{ JSONException -> 0x0110 }
            goto L_0x00df
        L_0x00de:
            r12 = r4
        L_0x00df:
            long r13 = java.lang.System.currentTimeMillis()     // Catch:{ JSONException -> 0x0110 }
            org.json.JSONObject r15 = r2.getJSONObject(r5)     // Catch:{ JSONException -> 0x0110 }
            java.lang.String r4 = "expiry"
            long r16 = r15.getLong(r4)     // Catch:{ JSONException -> 0x0110 }
            int r4 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r4 <= 0) goto L_0x00f3
            r9 = r1
            goto L_0x0106
        L_0x00f3:
            if (r11 == 0) goto L_0x0106
            if (r12 == 0) goto L_0x0106
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0110 }
            r4.<init>()     // Catch:{ JSONException -> 0x0110 }
            r4.put(r8, r11)     // Catch:{ JSONException -> 0x0110 }
            r4.put(r7, r12)     // Catch:{ JSONException -> 0x0110 }
            r3.put(r11, r4)     // Catch:{ JSONException -> 0x0110 }
            r10 = r1
        L_0x0106:
            int r5 = r5 + r1
            r4 = 0
            goto L_0x00b5
        L_0x0109:
            if (r9 == 0) goto L_0x0112
            r1 = 0
            com.inmobi.unifiedId.InMobiUnifiedIdService.fetchUnifiedIdsInternal$media_release(r1)     // Catch:{ JSONException -> 0x0110 }
            goto L_0x0112
        L_0x0110:
            r5 = r10
            goto L_0x0114
        L_0x0112:
            r5 = r10
            goto L_0x0117
        L_0x0114:
            r0.toString()
        L_0x0117:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L_0x0144
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            java.util.Collection r1 = r3.values()
            java.util.Iterator r1 = r1.iterator()
        L_0x012a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x013a
            java.lang.Object r2 = r1.next()
            org.json.JSONObject r2 = (org.json.JSONObject) r2
            r0.put(r2)
            goto L_0x012a
        L_0x013a:
            com.inmobi.media.Qc r1 = new com.inmobi.media.Qc
            java.lang.String r0 = r0.toString()
            r1.<init>(r0, r5)
            return r1
        L_0x0144:
            com.inmobi.media.Qc r0 = new com.inmobi.media.Qc
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Pc.a():com.inmobi.media.Qc");
    }

    public static final void b(InMobiUnifiedIdInterface inMobiUnifiedIdInterface, JSONObject jSONObject, Error error) {
        if (inMobiUnifiedIdInterface != null) {
            inMobiUnifiedIdInterface.onFetchCompleted(jSONObject, error);
        }
    }

    public static void a(InMobiUnifiedIdInterface inMobiUnifiedIdInterface, JSONObject jSONObject, Error error) {
        short s;
        String message = error != null ? error.getMessage() : null;
        if (C8255OooO0o0.OooO0o(message, InMobiUnifiedIdInterface.NETWORK_FAILURE_AND_NO_LOCAL_DATA_PRESENT)) {
            s = 93;
        } else {
            s = C8255OooO0o0.OooO0o(message, InMobiUnifiedIdInterface.NO_LOCAL_DATA_PRESENT) ? (short) 94 : -1;
        }
        if (s >= 0) {
            LinkedHashMap OyIbF7L6XB = HISPj7KHQ7.OyIbF7L6XB(new Pair(IronSourceConstants.EVENTS_ERROR_CODE, Short.valueOf(s)));
            C5862ic icVar = C5862ic.a;
            C5862ic.b("FetchCallbackFailure", OyIbF7L6XB, C5922mc.SDK);
        }
        C5817fc.a(new C3429HISPj7KHQ7(inMobiUnifiedIdInterface, 21, jSONObject, error));
    }

    public static JSONObject a(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        if (jSONObject != null) {
            try {
                if (jSONObject.has("ufids")) {
                    JSONArray jSONArray2 = jSONObject.getJSONArray("ufids");
                    int length = jSONArray2.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject3 = jSONArray2.getJSONObject(i);
                        if (System.currentTimeMillis() < jSONObject3.getLong("expiry")) {
                            jSONArray.put(jSONObject3);
                        }
                    }
                }
            } catch (JSONException unused) {
                return null;
            }
        }
        if (jSONArray.length() <= 0) {
            return null;
        }
        jSONObject2.put("ufids", jSONArray);
        return jSONObject2;
    }

    public static JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        HashMap hashMap = new HashMap();
        JSONObject jSONObject3 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        if (jSONObject2 != null) {
            try {
                if (jSONObject2.has("ufids")) {
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("ufids");
                    int length = jSONArray2.length();
                    for (int i = 0; i < length; i++) {
                        String string = jSONArray2.getJSONObject(i).getString("src");
                        C8255OooO0o0.OooOO0(string);
                        JSONObject jSONObject4 = jSONArray2.getJSONObject(i);
                        C8255OooO0o0.OooOO0o(jSONObject4, "getJSONObject(...)");
                        hashMap.put(string, jSONObject4);
                    }
                }
            } catch (JSONException unused) {
                Objects.toString(jSONObject2);
                Objects.toString(jSONObject);
            }
        }
        if (jSONObject != null && jSONObject.has("ufids")) {
            JSONArray jSONArray3 = jSONObject.getJSONArray("ufids");
            int length2 = jSONArray3.length();
            for (int i2 = 0; i2 < length2; i2++) {
                String string2 = jSONArray3.getJSONObject(i2).getString("src");
                C8255OooO0o0.OooOO0(string2);
                JSONObject jSONObject5 = jSONArray3.getJSONObject(i2);
                C8255OooO0o0.OooOO0o(jSONObject5, "getJSONObject(...)");
                hashMap.put(string2, jSONObject5);
            }
        }
        Collection<JSONObject> values = hashMap.values();
        C8255OooO0o0.OooOO0o(values, "<get-values>(...)");
        for (JSONObject put : values) {
            jSONArray.put(put);
        }
        jSONObject3.put("ufids", jSONArray);
        return jSONObject3;
    }
}
