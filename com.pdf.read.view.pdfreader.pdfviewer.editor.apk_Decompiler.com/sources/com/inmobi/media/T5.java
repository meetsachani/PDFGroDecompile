package com.inmobi.media;

import java.lang.reflect.Field;
import java.util.Iterator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class T5 {
    /* JADX WARNING: Removed duplicated region for block: B:51:0x013f A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0141 A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean a(java.lang.Object r3, java.lang.Object r4) {
        /*
            java.lang.Class r0 = r3.getClass()
            java.lang.Class r1 = r4.getClass()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x00ac
            java.lang.Class r0 = r3.getClass()
            java.lang.Class r1 = java.lang.Integer.TYPE
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x002a
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            if (r3 != r4) goto L_0x0141
            goto L_0x013f
        L_0x002a:
            java.lang.Class r1 = java.lang.Long.TYPE
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0044
            java.lang.Long r3 = (java.lang.Long) r3
            long r0 = r3.longValue()
            java.lang.Long r4 = (java.lang.Long) r4
            long r3 = r4.longValue()
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 != 0) goto L_0x0141
            goto L_0x013f
        L_0x0044:
            java.lang.Class r1 = java.lang.Boolean.TYPE
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x005c
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r3 != r4) goto L_0x0141
            goto L_0x013f
        L_0x005c:
            java.lang.Class r1 = java.lang.Double.TYPE
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0076
            java.lang.Double r3 = (java.lang.Double) r3
            double r0 = r3.doubleValue()
            java.lang.Double r4 = (java.lang.Double) r4
            double r3 = r4.doubleValue()
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 != 0) goto L_0x0141
            goto L_0x013f
        L_0x0076:
            java.lang.Class r1 = java.lang.Byte.TYPE
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x008e
            java.lang.Byte r3 = (java.lang.Byte) r3
            byte r3 = r3.byteValue()
            java.lang.Byte r4 = (java.lang.Byte) r4
            byte r4 = r4.byteValue()
            if (r3 != r4) goto L_0x0141
            goto L_0x013f
        L_0x008e:
            java.lang.Class r1 = java.lang.Short.TYPE
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x00a6
            java.lang.Short r3 = (java.lang.Short) r3
            short r3 = r3.shortValue()
            java.lang.Short r4 = (java.lang.Short) r4
            short r4 = r4.shortValue()
            if (r3 != r4) goto L_0x0141
            goto L_0x013f
        L_0x00a6:
            boolean r3 = r3.equals(r4)
            goto L_0x0147
        L_0x00ac:
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            boolean r0 = r0.equals(r1)
            java.lang.Class<java.lang.Long> r2 = java.lang.Long.class
            if (r0 == 0) goto L_0x00d4
            java.lang.Class r0 = r4.getClass()
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x00d4
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.Long r4 = (java.lang.Long) r4
            long r0 = r4.longValue()
            int r4 = (int) r0
            if (r3 != r4) goto L_0x0141
            goto L_0x013f
        L_0x00d4:
            java.lang.Class r0 = r3.getClass()
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x00f8
            java.lang.Class r0 = r4.getClass()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x00f8
            java.lang.Long r3 = (java.lang.Long) r3
            long r0 = r3.longValue()
            int r3 = (int) r0
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            if (r3 != r4) goto L_0x0141
            goto L_0x013f
        L_0x00f8:
            java.lang.Class r0 = r3.getClass()
            boolean r0 = r0.equals(r1)
            java.lang.Class<java.lang.Byte> r2 = java.lang.Byte.class
            if (r0 == 0) goto L_0x011d
            java.lang.Class r0 = r4.getClass()
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x011d
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.Byte r4 = (java.lang.Byte) r4
            byte r4 = r4.byteValue()
            if (r3 != r4) goto L_0x0141
            goto L_0x013f
        L_0x011d:
            java.lang.Class r0 = r3.getClass()
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0143
            java.lang.Class r0 = r4.getClass()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0143
            java.lang.Byte r3 = (java.lang.Byte) r3
            byte r3 = r3.byteValue()
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            if (r3 != r4) goto L_0x0141
        L_0x013f:
            r3 = 1
            goto L_0x0147
        L_0x0141:
            r3 = 0
            goto L_0x0147
        L_0x0143:
            boolean r3 = r3.equals(r4)
        L_0x0147:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.T5.a(java.lang.Object, java.lang.Object):boolean");
    }

    public static final boolean b(Class cls) {
        Class cls2 = Integer.TYPE;
        if (!C8255OooO0o0.OooO0o(cls2, cls) && !C8255OooO0o0.OooO0o(cls2, cls)) {
            Class cls3 = Boolean.TYPE;
            if (!C8255OooO0o0.OooO0o(cls3, cls) && !C8255OooO0o0.OooO0o(cls3, cls)) {
                Class cls4 = Double.TYPE;
                if (!C8255OooO0o0.OooO0o(cls4, cls) && !C8255OooO0o0.OooO0o(cls4, cls)) {
                    Class cls5 = Float.TYPE;
                    if (!C8255OooO0o0.OooO0o(cls5, cls) && !C8255OooO0o0.OooO0o(cls5, cls)) {
                        Class cls6 = Long.TYPE;
                        if (!C8255OooO0o0.OooO0o(cls6, cls) && !C8255OooO0o0.OooO0o(cls6, cls) && !String.class.equals(cls)) {
                            Class cls7 = Byte.TYPE;
                            if (!C8255OooO0o0.OooO0o(cls7, cls) && !C8255OooO0o0.OooO0o(cls7, cls)) {
                                Class cls8 = Short.TYPE;
                                return C8255OooO0o0.OooO0o(cls8, cls) || C8255OooO0o0.OooO0o(cls8, cls);
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(Object obj, Object obj2) {
        C8255OooO0o0.OooOOO0(obj, "copyFrom");
        C8255OooO0o0.OooOOO0(obj2, "copyTo");
        Class<?> cls = obj.getClass();
        if (cls.isAssignableFrom(obj2.getClass())) {
            Object cast = cls.cast(obj2);
            C8255OooO0o0.OooOO0o(cast, "cast(...)");
            Field[] declaredFields = cls.getDeclaredFields();
            C8255OooO0o0.OooOO0o(declaredFields, "getDeclaredFields(...)");
            for (Field field : declaredFields) {
                try {
                    field.setAccessible(true);
                    field.set(cast, field.get(obj));
                } catch (IllegalAccessException unused) {
                }
            }
        }
    }

    public static boolean a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray.length() != jSONArray2.length()) {
            return false;
        }
        int length = jSONArray.length();
        int i = 0;
        while (i < length) {
            try {
                Object obj = jSONArray.get(i);
                Object obj2 = jSONArray2.get(i);
                if (!(obj instanceof JSONObject) || !(obj2 instanceof JSONObject)) {
                    if (!(obj instanceof JSONArray) || !(obj2 instanceof JSONArray)) {
                        C8255OooO0o0.OooOO0(obj);
                        C8255OooO0o0.OooOO0(obj2);
                        if (!a(obj, obj2)) {
                            return false;
                        }
                    } else if (!a((JSONArray) obj, (JSONArray) obj2)) {
                        return false;
                    }
                } else if (!a((JSONObject) obj, (JSONObject) obj2)) {
                    return false;
                }
                i++;
            } catch (JSONException unused) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(JSONObject jSONObject, JSONObject jSONObject2) {
        C8255OooO0o0.OooOOO0(jSONObject, "json1");
        C8255OooO0o0.OooOOO0(jSONObject2, "json2");
        if (jSONObject.length() != jSONObject2.length()) {
            return false;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            try {
                Object obj = jSONObject.get(next);
                Object obj2 = jSONObject2.get(next);
                if (!(obj instanceof JSONObject) || !(obj2 instanceof JSONObject)) {
                    if (!(obj instanceof JSONArray) || !(obj2 instanceof JSONArray)) {
                        C8255OooO0o0.OooOO0(obj);
                        C8255OooO0o0.OooOO0(obj2);
                        if (!a(obj, obj2)) {
                            return false;
                        }
                    } else if (!a((JSONArray) obj, (JSONArray) obj2)) {
                        return false;
                    }
                } else if (!a((JSONObject) obj, (JSONObject) obj2)) {
                    return false;
                }
            } catch (JSONException unused) {
            }
        }
        return true;
    }

    public static final Object a(JSONArray jSONArray, int i, Class cls) {
        Object obj;
        if (C8255OooO0o0.OooO0o(Integer.TYPE, cls)) {
            obj = Integer.valueOf(jSONArray.getInt(i));
        } else if (C8255OooO0o0.OooO0o(Double.TYPE, cls)) {
            obj = Double.valueOf(jSONArray.getDouble(i));
        } else if (C8255OooO0o0.OooO0o(Float.TYPE, cls)) {
            obj = Float.valueOf((float) jSONArray.getDouble(i));
        } else if (C8255OooO0o0.OooO0o(Long.TYPE, cls)) {
            obj = Long.valueOf(jSONArray.getLong(i));
        } else if (C8255OooO0o0.OooO0o(Byte.TYPE, cls)) {
            obj = Byte.valueOf((byte) jSONArray.getInt(i));
        } else if (C8255OooO0o0.OooO0o(Short.TYPE, cls)) {
            obj = Short.valueOf((short) jSONArray.getInt(i));
        } else {
            obj = jSONArray.get(i);
        }
        C8255OooO0o0.OooOO0(obj);
        return obj;
    }

    public static final Object a(JSONObject jSONObject, String str, Class cls) {
        Object obj;
        if (C8255OooO0o0.OooO0o(Integer.TYPE, cls)) {
            obj = Integer.valueOf(jSONObject.getInt(str));
        } else if (C8255OooO0o0.OooO0o(Double.TYPE, cls)) {
            obj = Double.valueOf(jSONObject.getDouble(str));
        } else if (C8255OooO0o0.OooO0o(Float.TYPE, cls)) {
            obj = Float.valueOf((float) jSONObject.getDouble(str));
        } else if (C8255OooO0o0.OooO0o(Long.TYPE, cls)) {
            obj = Long.valueOf(jSONObject.getLong(str));
        } else if (C8255OooO0o0.OooO0o(Byte.TYPE, cls)) {
            obj = Byte.valueOf((byte) jSONObject.getInt(str));
        } else if (C8255OooO0o0.OooO0o(Short.TYPE, cls)) {
            obj = Short.valueOf((short) jSONObject.getInt(str));
        } else {
            obj = jSONObject.get(str);
        }
        C8255OooO0o0.OooOO0(obj);
        return obj;
    }

    public static final boolean a(Class cls) {
        return Integer.class.equals(cls) || Boolean.class.equals(cls) || Double.class.equals(cls) || Float.class.equals(cls) || Long.class.equals(cls) || String.class.equals(cls) || Byte.class.equals(cls) || Short.class.equals(cls);
    }
}
