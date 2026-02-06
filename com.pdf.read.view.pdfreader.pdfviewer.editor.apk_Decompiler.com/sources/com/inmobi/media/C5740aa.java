package com.inmobi.media;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.inmobi.commons.core.configs.SignalsConfig;
import com.ironsource.dc;
import com.ironsource.x4;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import oOOO0O0O.Oooo0o0.OooO0OO;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.aa  reason: case insensitive filesystem */
public final class C5740aa {
    public static final C5740aa a = new C5740aa();

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ KProperty[] f4459b;
    public static U9 c;
    public static final C6040v1 d = new C6040v1((Object) new JSONObject(), (Function0) Z9.a, true, true);

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C5740aa.class, "cachedJson", "getCachedJson()Lorg/json/JSONObject;", 0);
        C8256OooO0oO.OyIbF7L6XB(propertyReference1Impl);
        f4459b = new KProperty[]{propertyReference1Impl};
    }

    public static void b() {
        Context d2 = Kb.d();
        if (d2 != null) {
            Kb.a((Runnable) new OooO0OO(d2, 7));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x017c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.LinkedHashMap a() {
        /*
            r20 = this;
            com.inmobi.media.v1 r1 = d
            kotlin.reflect.KProperty[] r2 = f4459b
            r3 = 0
            r2 = r2[r3]
            r4 = r20
            java.lang.Object r1 = r1.getValue(r4, r2)
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            java.util.LinkedHashMap r2 = com.inmobi.media.K2.a
            java.lang.String r2 = "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig"
            r5 = 0
            java.lang.String r6 = "signals"
            com.inmobi.commons.core.configs.Config r2 = com.inmobi.media.V4.a(r6, r2, r5)
            com.inmobi.commons.core.configs.SignalsConfig r2 = (com.inmobi.commons.core.configs.SignalsConfig) r2
            com.inmobi.commons.core.configs.SignalsConfig$PublisherConfig r2 = r2.getPublisherConfig()
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            java.util.Map r6 = r2.getGeneralKeys()
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L_0x0031:
            boolean r7 = r6.hasNext()
            java.lang.String r8 = "double"
            java.lang.String r9 = "optString(...)"
            java.lang.String r10 = "string"
            java.lang.String r11 = "bool"
            r13 = 104431(0x197ef, float:1.46339E-40)
            r14 = -891985903(0xffffffffcad56011, float:-6991880.5)
            r15 = -1325958191(0xffffffffb0f77bd1, float:-1.8006806E-9)
            java.lang.String r3 = "int"
            if (r7 == 0) goto L_0x00c1
            java.lang.Object r7 = r6.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r16 = r7.getKey()
            r0 = r16
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r7 = r7.getValue()
            java.lang.String r7 = (java.lang.String) r7
            boolean r16 = r1.has(r0)
            if (r16 != 0) goto L_0x0066
        L_0x0064:
            r3 = 0
            goto L_0x0031
        L_0x0066:
            int r12 = r7.hashCode()
            if (r12 == r15) goto L_0x00ae
            if (r12 == r14) goto L_0x009c
            if (r12 == r13) goto L_0x0089
            r8 = 3029738(0x2e3aea, float:4.245567E-39)
            if (r12 == r8) goto L_0x0076
            goto L_0x0064
        L_0x0076:
            boolean r3 = r7.equals(r11)
            if (r3 != 0) goto L_0x007d
            goto L_0x0064
        L_0x007d:
            boolean r3 = r1.optBoolean(r0)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r5.put(r0, r3)
            goto L_0x0064
        L_0x0089:
            boolean r3 = r7.equals(r3)
            if (r3 != 0) goto L_0x0090
            goto L_0x0064
        L_0x0090:
            int r3 = r1.optInt(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.put(r0, r3)
            goto L_0x0064
        L_0x009c:
            boolean r3 = r7.equals(r10)
            if (r3 != 0) goto L_0x00a3
            goto L_0x0064
        L_0x00a3:
            java.lang.String r3 = r1.optString(r0)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r9)
            r5.put(r0, r3)
            goto L_0x0064
        L_0x00ae:
            boolean r3 = r7.equals(r8)
            if (r3 != 0) goto L_0x00b5
            goto L_0x0064
        L_0x00b5:
            double r7 = r1.optDouble(r0)
            java.lang.Double r3 = java.lang.Double.valueOf(r7)
            r5.put(r0, r3)
            goto L_0x0064
        L_0x00c1:
            java.util.Map r0 = r2.getAdSpecificKeys()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x00cd:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x01a3
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r6 = r2.getKey()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
            org.json.JSONArray r7 = r1.optJSONArray(r6)
            if (r7 == 0) goto L_0x00cd
            int r12 = r7.length()
            r13 = 0
        L_0x00f0:
            if (r13 >= r12) goto L_0x019e
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r6)
            r15 = 95
            r14.append(r15)
            if (r13 == 0) goto L_0x011a
            r15 = 1
            if (r13 == r15) goto L_0x0118
            r15 = 2
            if (r13 == r15) goto L_0x0115
            r15 = 3
            if (r13 == r15) goto L_0x0112
            r17 = r0
            r0 = 3029738(0x2e3aea, float:4.245567E-39)
        L_0x010f:
            r14 = 1
            goto L_0x0193
        L_0x0112:
            java.lang.String r15 = "nat"
            goto L_0x011c
        L_0x0115:
            java.lang.String r15 = "rew"
            goto L_0x011c
        L_0x0118:
            r15 = r3
            goto L_0x011c
        L_0x011a:
            java.lang.String r15 = "ban"
        L_0x011c:
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            int r15 = r2.hashCode()
            r17 = r0
            r0 = -1325958191(0xffffffffb0f77bd1, float:-1.8006806E-9)
            if (r15 == r0) goto L_0x017c
            r0 = -891985903(0xffffffffcad56011, float:-6991880.5)
            if (r15 == r0) goto L_0x0167
            r0 = 104431(0x197ef, float:1.46339E-40)
            if (r15 == r0) goto L_0x0151
            r0 = 3029738(0x2e3aea, float:4.245567E-39)
            if (r15 == r0) goto L_0x013e
        L_0x013d:
            goto L_0x010f
        L_0x013e:
            boolean r15 = r2.equals(r11)
            if (r15 != 0) goto L_0x0145
            goto L_0x013d
        L_0x0145:
            boolean r15 = r7.optBoolean(r13)
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r15)
            r5.put(r14, r15)
            goto L_0x010f
        L_0x0151:
            r0 = 3029738(0x2e3aea, float:4.245567E-39)
            boolean r15 = r2.equals(r3)
            if (r15 != 0) goto L_0x015b
            goto L_0x013d
        L_0x015b:
            int r15 = r7.optInt(r13)
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            r5.put(r14, r15)
            goto L_0x010f
        L_0x0167:
            r0 = 3029738(0x2e3aea, float:4.245567E-39)
            boolean r15 = r2.equals(r10)
            if (r15 != 0) goto L_0x0171
            goto L_0x013d
        L_0x0171:
            java.lang.String r15 = r7.optString(r13)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r15, r9)
            r5.put(r14, r15)
            goto L_0x010f
        L_0x017c:
            r0 = 3029738(0x2e3aea, float:4.245567E-39)
            boolean r15 = r2.equals(r8)
            if (r15 != 0) goto L_0x0186
            goto L_0x013d
        L_0x0186:
            double r18 = r7.optDouble(r13)
            java.lang.Double r15 = java.lang.Double.valueOf(r18)
            r5.put(r14, r15)
            goto L_0x010f
        L_0x0193:
            int r13 = r13 + r14
            r0 = r17
            r14 = -891985903(0xffffffffcad56011, float:-6991880.5)
            r15 = -1325958191(0xffffffffb0f77bd1, float:-1.8006806E-9)
            goto L_0x00f0
        L_0x019e:
            r13 = 104431(0x197ef, float:1.46339E-40)
            goto L_0x00cd
        L_0x01a3:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5740aa.a():java.util.LinkedHashMap");
    }

    public static final void b(JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "$this_saveSignalsToPersistentCache");
        Context d2 = Kb.d();
        if (d2 != null) {
            a.getClass();
            if (c == null) {
                c = new U9(d2, "pub_signals_store");
            }
            U9 u9 = c;
            if (u9 != null) {
                String jSONObject2 = jSONObject.toString();
                C8255OooO0o0.OooOO0o(jSONObject2, "toString(...)");
                u9.a("saved_signals", jSONObject2);
                d.a();
                I6.a((byte) 2, "PubSignalsStore", "Publisher Signals saved successfully.");
                return;
            }
            C8255OooO0o0.Ooooo00("prefDao");
            throw null;
        }
    }

    public static final void a(Context context) {
        C8255OooO0o0.OooOOO0(context, "$context");
        try {
            a.getClass();
            if (c == null) {
                c = new U9(context, "pub_signals_store");
            }
            U9 u9 = c;
            if (u9 != null) {
                u9.c("saved_signals");
                d.a();
                return;
            }
            C8255OooO0o0.Ooooo00("prefDao");
            throw null;
        } catch (Exception e) {
            I6.a((byte) 1, "PubSignalsStore", "Publisher signals could not be reset.");
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
        }
    }

    public static LinkedHashMap a(LinkedHashMap linkedHashMap, SignalsConfig.PublisherConfig publisherConfig) {
        Object a2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.putAll(linkedHashMap);
        for (Map.Entry next : publisherConfig.getGeneralKeys().entrySet()) {
            String str = (String) next.getKey();
            String str2 = (String) next.getValue();
            Object obj = linkedHashMap.get(str);
            if (!(obj == null || (a2 = a(obj, str2)) == null)) {
                linkedHashMap3.remove(str);
                linkedHashMap2.put(str, a2);
            }
        }
        for (Map.Entry next2 : publisherConfig.getAdSpecificKeys().entrySet()) {
            String str3 = (String) next2.getKey();
            String str4 = (String) next2.getValue();
            String OyIbF7L6XB = C2371HISPj7KHQ7.OyIbF7L6XB(str3, "_ban");
            String OyIbF7L6XB2 = C2371HISPj7KHQ7.OyIbF7L6XB(str3, "_int");
            String OyIbF7L6XB3 = C2371HISPj7KHQ7.OyIbF7L6XB(str3, "_rew");
            String OyIbF7L6XB4 = C2371HISPj7KHQ7.OyIbF7L6XB(str3, "_nat");
            Object obj2 = linkedHashMap.get(OyIbF7L6XB);
            Object obj3 = null;
            Object a3 = obj2 != null ? a(obj2, str4) : null;
            Object obj4 = linkedHashMap.get(OyIbF7L6XB2);
            Object a4 = obj4 != null ? a(obj4, str4) : null;
            Object obj5 = linkedHashMap.get(OyIbF7L6XB3);
            Object a5 = obj5 != null ? a(obj5, str4) : null;
            Object obj6 = linkedHashMap.get(OyIbF7L6XB4);
            if (obj6 != null) {
                obj3 = a(obj6, str4);
            }
            if (a3 != null || a4 != null || a5 != null || obj3 != null) {
                if (a3 != null) {
                    linkedHashMap3.remove(OyIbF7L6XB);
                }
                if (a4 != null) {
                    linkedHashMap3.remove(OyIbF7L6XB2);
                }
                if (a5 != null) {
                    linkedHashMap3.remove(OyIbF7L6XB3);
                }
                if (obj3 != null) {
                    linkedHashMap3.remove(OyIbF7L6XB4);
                }
                JSONArray jSONArray = new JSONArray();
                if (a3 == null) {
                    a3 = a(str4);
                }
                JSONArray put = jSONArray.put(a3);
                if (a4 == null) {
                    a4 = a(str4);
                }
                JSONArray put2 = put.put(a4);
                if (a5 == null) {
                    a5 = a(str4);
                }
                JSONArray put3 = put2.put(a5);
                if (obj3 == null) {
                    obj3 = a(str4);
                }
                JSONArray put4 = put3.put(obj3);
                C8255OooO0o0.OooOO0o(put4, "put(...)");
                linkedHashMap2.put(str3, put4);
            }
        }
        for (Map.Entry entry : linkedHashMap3.entrySet()) {
            Object value = entry.getValue();
            I6.a((byte) 1, "PubSignalsStore", "Publisher Signal, " + ((String) entry.getKey()) + dc.T + value + " Not supported");
        }
        return linkedHashMap2;
    }

    public static Object a(Object obj, String str) {
        int hashCode = str.hashCode();
        if (hashCode != -1325958191) {
            if (hashCode != -891985903) {
                if (hashCode != 104431) {
                    if (hashCode == 3029738 && str.equals("bool") && (obj instanceof Boolean)) {
                        return (Boolean) obj;
                    }
                } else if (str.equals("int") && (obj instanceof Integer)) {
                    return (Integer) obj;
                }
            } else if (str.equals("string") && (obj instanceof String)) {
                return (String) obj;
            }
        } else if (str.equals("double")) {
            if (obj instanceof Double) {
                return (Double) obj;
            }
            if (obj instanceof Integer) {
                return Double.valueOf((double) ((Number) obj).intValue());
            }
            if (obj instanceof Float) {
                return Double.valueOf((double) ((Number) obj).floatValue());
            }
        }
        return null;
    }

    public static Object a(String str) {
        int hashCode = str.hashCode();
        if (hashCode != -1325958191) {
            if (hashCode == -891985903) {
                boolean equals = str.equals("string");
                return x4.f;
            } else if (hashCode != 104431) {
                if (hashCode != 3029738) {
                    return x4.f;
                }
                boolean equals2 = str.equals("bool");
                return x4.f;
            } else if (!str.equals("int")) {
                return x4.f;
            } else {
                return Integer.valueOf(Integer.parseInt(x4.f));
            }
        } else if (!str.equals("double")) {
            return x4.f;
        } else {
            return Double.valueOf(Double.parseDouble(x4.f));
        }
    }

    public static JSONObject a(LinkedHashMap linkedHashMap) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                jSONObject.put(str, value);
            } else if (value instanceof Integer) {
                jSONObject.put(str, ((Number) value).intValue());
            } else if (value instanceof Boolean) {
                jSONObject.put(str, ((Boolean) value).booleanValue());
            } else if (value instanceof Double) {
                jSONObject.put(str, ((Number) value).doubleValue());
            } else if (value instanceof JSONArray) {
                jSONObject.put(str, value);
            }
        }
        return jSONObject;
    }

    public static void a(JSONObject jSONObject) {
        Kb.a((Runnable) new C6573cWbN6pumKk(jSONObject, 6));
    }

    public static JSONObject a(JSONObject jSONObject, SignalsConfig.PublisherConfig publisherConfig) {
        if (jSONObject.toString().length() <= publisherConfig.getPayloadSize()) {
            return jSONObject;
        }
        I6.a((byte) 1, "PubSignalsStore", "Publisher Signal payload size exceeded.");
        C6058w5 w5Var = C6058w5.a;
        C6058w5.d.a(new C5777d2(new IllegalStateException("Publisher signals size exceeds the limit")));
        return null;
    }
}
