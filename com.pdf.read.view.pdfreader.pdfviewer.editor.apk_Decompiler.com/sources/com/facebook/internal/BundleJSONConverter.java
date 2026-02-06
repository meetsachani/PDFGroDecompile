package com.facebook.internal;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class BundleJSONConverter {
    @NotNull
    public static final BundleJSONConverter INSTANCE = new Object();
    @NotNull
    private static final Map<Class<?>, Setter> SETTERS;

    /* renamed from: com.facebook.internal.BundleJSONConverter$1  reason: invalid class name */
    public static final class AnonymousClass1 implements Setter {
        public void setOnBundle(@NotNull Bundle bundle, @NotNull String str, @NotNull Object obj) throws JSONException {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(obj, "value");
            bundle.putBoolean(str, ((Boolean) obj).booleanValue());
        }

        public void setOnJSON(@NotNull JSONObject jSONObject, @NotNull String str, @NotNull Object obj) throws JSONException {
            C8255OooO0o0.OooOOO0(jSONObject, "json");
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(obj, "value");
            jSONObject.put(str, obj);
        }
    }

    /* renamed from: com.facebook.internal.BundleJSONConverter$2  reason: invalid class name */
    public static final class AnonymousClass2 implements Setter {
        public void setOnBundle(@NotNull Bundle bundle, @NotNull String str, @NotNull Object obj) throws JSONException {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(obj, "value");
            bundle.putInt(str, ((Integer) obj).intValue());
        }

        public void setOnJSON(@NotNull JSONObject jSONObject, @NotNull String str, @NotNull Object obj) throws JSONException {
            C8255OooO0o0.OooOOO0(jSONObject, "json");
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(obj, "value");
            jSONObject.put(str, obj);
        }
    }

    /* renamed from: com.facebook.internal.BundleJSONConverter$3  reason: invalid class name */
    public static final class AnonymousClass3 implements Setter {
        public void setOnBundle(@NotNull Bundle bundle, @NotNull String str, @NotNull Object obj) throws JSONException {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(obj, "value");
            bundle.putLong(str, ((Long) obj).longValue());
        }

        public void setOnJSON(@NotNull JSONObject jSONObject, @NotNull String str, @NotNull Object obj) throws JSONException {
            C8255OooO0o0.OooOOO0(jSONObject, "json");
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(obj, "value");
            jSONObject.put(str, obj);
        }
    }

    /* renamed from: com.facebook.internal.BundleJSONConverter$4  reason: invalid class name */
    public static final class AnonymousClass4 implements Setter {
        public void setOnBundle(@NotNull Bundle bundle, @NotNull String str, @NotNull Object obj) throws JSONException {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(obj, "value");
            bundle.putDouble(str, ((Double) obj).doubleValue());
        }

        public void setOnJSON(@NotNull JSONObject jSONObject, @NotNull String str, @NotNull Object obj) throws JSONException {
            C8255OooO0o0.OooOOO0(jSONObject, "json");
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(obj, "value");
            jSONObject.put(str, obj);
        }
    }

    /* renamed from: com.facebook.internal.BundleJSONConverter$5  reason: invalid class name */
    public static final class AnonymousClass5 implements Setter {
        public void setOnBundle(@NotNull Bundle bundle, @NotNull String str, @NotNull Object obj) throws JSONException {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(obj, "value");
            bundle.putString(str, (String) obj);
        }

        public void setOnJSON(@NotNull JSONObject jSONObject, @NotNull String str, @NotNull Object obj) throws JSONException {
            C8255OooO0o0.OooOOO0(jSONObject, "json");
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(obj, "value");
            jSONObject.put(str, obj);
        }
    }

    /* renamed from: com.facebook.internal.BundleJSONConverter$6  reason: invalid class name */
    public static final class AnonymousClass6 implements Setter {
        public void setOnBundle(@NotNull Bundle bundle, @NotNull String str, @NotNull Object obj) throws JSONException {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(obj, "value");
            throw new IllegalArgumentException("Unexpected type from JSON");
        }

        public void setOnJSON(@NotNull JSONObject jSONObject, @NotNull String str, @NotNull Object obj) throws JSONException {
            C8255OooO0o0.OooOOO0(jSONObject, "json");
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(obj, "value");
            JSONArray jSONArray = new JSONArray();
            for (String put : (String[]) obj) {
                jSONArray.put(put);
            }
            jSONObject.put(str, jSONArray);
        }
    }

    /* renamed from: com.facebook.internal.BundleJSONConverter$7  reason: invalid class name */
    public static final class AnonymousClass7 implements Setter {
        public void setOnBundle(@NotNull Bundle bundle, @NotNull String str, @NotNull Object obj) throws JSONException {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(obj, "value");
            JSONArray jSONArray = (JSONArray) obj;
            ArrayList arrayList = new ArrayList();
            if (jSONArray.length() == 0) {
                bundle.putStringArrayList(str, arrayList);
                return;
            }
            int length = jSONArray.length();
            int i = 0;
            while (i < length) {
                Object obj2 = jSONArray.get(i);
                if (obj2 instanceof String) {
                    arrayList.add(obj2);
                    i++;
                } else {
                    throw new IllegalArgumentException("Unexpected type in an array: " + obj2.getClass());
                }
            }
            bundle.putStringArrayList(str, arrayList);
        }

        public void setOnJSON(@NotNull JSONObject jSONObject, @NotNull String str, @NotNull Object obj) throws JSONException {
            C8255OooO0o0.OooOOO0(jSONObject, "json");
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(obj, "value");
            throw new IllegalArgumentException("JSONArray's are not supported in bundles.");
        }
    }

    public interface Setter {
        void setOnBundle(@NotNull Bundle bundle, @NotNull String str, @NotNull Object obj) throws JSONException;

        void setOnJSON(@NotNull JSONObject jSONObject, @NotNull String str, @NotNull Object obj) throws JSONException;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, com.facebook.internal.BundleJSONConverter] */
    static {
        HashMap hashMap = new HashMap();
        SETTERS = hashMap;
        hashMap.put(Boolean.class, new Object());
        hashMap.put(Integer.class, new Object());
        hashMap.put(Long.class, new Object());
        hashMap.put(Double.class, new Object());
        hashMap.put(String.class, new Object());
        hashMap.put(String[].class, new Object());
        hashMap.put(JSONArray.class, new Object());
    }

    @NotNull
    public static final Bundle convertToBundle(@NotNull JSONObject jSONObject) throws JSONException {
        C8255OooO0o0.OooOOO0(jSONObject, "jsonObject");
        Bundle bundle = new Bundle();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj = jSONObject.get(next);
            if (obj != JSONObject.NULL) {
                if (obj instanceof JSONObject) {
                    bundle.putBundle(next, convertToBundle((JSONObject) obj));
                } else {
                    Setter setter = SETTERS.get(obj.getClass());
                    if (setter != null) {
                        C8255OooO0o0.OooOO0o(next, "key");
                        setter.setOnBundle(bundle, next, obj);
                    } else {
                        throw new IllegalArgumentException("Unsupported type: " + obj.getClass());
                    }
                }
            }
        }
        return bundle;
    }

    @NotNull
    public static final JSONObject convertToJSON(@NotNull Bundle bundle) throws JSONException {
        C8255OooO0o0.OooOOO0(bundle, "bundle");
        JSONObject jSONObject = new JSONObject();
        for (String next : bundle.keySet()) {
            Object obj = bundle.get(next);
            if (obj != null) {
                if (obj instanceof List) {
                    JSONArray jSONArray = new JSONArray();
                    for (String put : (List) obj) {
                        jSONArray.put(put);
                    }
                    jSONObject.put(next, jSONArray);
                } else if (obj instanceof Bundle) {
                    jSONObject.put(next, convertToJSON((Bundle) obj));
                } else {
                    Setter setter = SETTERS.get(obj.getClass());
                    if (setter != null) {
                        C8255OooO0o0.OooOO0o(next, "key");
                        setter.setOnJSON(jSONObject, next, obj);
                    } else {
                        throw new IllegalArgumentException("Unsupported type: " + obj.getClass());
                    }
                }
            }
        }
        return jSONObject;
    }
}
