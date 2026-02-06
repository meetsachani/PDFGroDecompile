package com.bytedance.sdk.openadsdk.multipro.EM;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Is;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.VH;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

class vDE {
    private static SoftReference<ConcurrentHashMap<String, Map<String, Object>>> Is;

    public static Map<String, ?> Eq(Context context, String str) {
        SharedPreferences Is2 = Is(context, str);
        if (Is2 == null) {
            return null;
        }
        return Is2.getAll();
    }

    @Nullable
    public static SharedPreferences Is(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences(Is(str), 0);
        } catch (Throwable th) {
            ySz.Eq("SPMultiHelperImpl", "getSharedPreferences error ", th.getMessage());
            return null;
        }
    }

    private static void vDE(String str) {
        Map map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = Is;
        if (softReference != null && softReference.get() != null && (map = (Map) Is.get().get(Is(str))) != null) {
            map.clear();
        }
    }

    private static String Is(String str) {
        return TextUtils.isEmpty(str) ? "sphelper_ttopenadsdk" : str;
    }

    private static Object Is(String str, String str2) {
        ConcurrentHashMap concurrentHashMap;
        Map map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = Is;
        if (softReference == null || (concurrentHashMap = softReference.get()) == null || (map = (Map) concurrentHashMap.get(Is(str))) == null) {
            return null;
        }
        return map.get(str2);
    }

    private static Object vDE(Context context, String str, String str2, String str3) {
        String Is2 = Is(str);
        if (!Is(context, Is2, str2)) {
            return null;
        }
        if (str3.equalsIgnoreCase("string")) {
            return Is.Is(context, Is2, str2, (String) null);
        }
        if (str3.equalsIgnoreCase("boolean")) {
            return Boolean.valueOf(Is.Is(context, Is2, str2, false));
        }
        if (str3.equalsIgnoreCase("int")) {
            return Integer.valueOf(Is.Is(context, Is2, str2, 0));
        }
        if (str3.equalsIgnoreCase("long")) {
            return Long.valueOf(Is.Is(context, Is2, str2, 0));
        }
        if (str3.equalsIgnoreCase("float")) {
            return Float.valueOf(Is.Is(context, Is2, str2, 0.0f));
        }
        if (str3.equalsIgnoreCase("string_set")) {
            return Is.Is(context, Is2, str2, (String) null);
        }
        return null;
    }

    private static void Is(String str, String str2, Object obj) {
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = Is;
        if (softReference == null || softReference.get() == null) {
            Is = new SoftReference<>(new ConcurrentHashMap());
        }
        String Is2 = Is(str);
        ConcurrentHashMap concurrentHashMap = Is.get();
        if (concurrentHashMap.get(Is2) == null) {
            concurrentHashMap.put(Is2, new HashMap());
        }
        ((Map) concurrentHashMap.get(Is2)).put(str2, obj);
    }

    public static synchronized <T> void Is(Context context, String str, String str2, T t) {
        synchronized (vDE.class) {
            String Is2 = Is.Is(str, str2);
            if (VH.bTR(Is2)) {
                Is Is3 = Is.Is(context, Is2);
                if (!t.equals(Is(Is2, str2))) {
                    Is.Eq vDE = Is3.vDE();
                    Is(vDE, str2, t);
                    vDE.apply();
                    Is(Is2, str2, (Object) t);
                    return;
                }
                return;
            }
            SharedPreferences Is4 = Is(context, Is2);
            if (Is4 != null) {
                if (!t.equals(Is(Is2, str2))) {
                    SharedPreferences.Editor edit = Is4.edit();
                    Is(edit, str2, t);
                    edit.apply();
                    Is(Is2, str2, (Object) t);
                }
            }
        }
    }

    public static void vDE(Context context, String str, String str2) {
        try {
            String Is2 = Is.Is(str, str2);
            if (VH.bTR(Is2)) {
                Is.Is(context, Is2).vDE().remove(str2).apply();
                return;
            }
            SharedPreferences Is3 = Is(context, Is2);
            if (Is3 != null) {
                SharedPreferences.Editor edit = Is3.edit();
                edit.remove(str2);
                edit.apply();
                SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = Is;
                if (softReference != null && softReference.get() != null) {
                    Map map = (Map) Is.get().get(Is(Is2));
                    if (map == null) {
                        return;
                    }
                    if (map.size() != 0) {
                        map.remove(str2);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void vDE(Context context, String str) {
        if (VH.bTR(str)) {
            Is.Is(context, str).vDE().clear().apply();
            vDE(str);
            return;
        }
        SharedPreferences Is2 = Is(context, str);
        if (Is2 != null) {
            SharedPreferences.Editor edit = Is2.edit();
            edit.clear();
            edit.apply();
            vDE(str);
        }
    }

    public static <T> void Is(SharedPreferences.Editor editor, String str, T t) {
        if (t instanceof Integer) {
            editor.putInt(str, ((Integer) t).intValue());
        }
        if (t instanceof Long) {
            editor.putLong(str, ((Long) t).longValue());
        }
        if (t instanceof Float) {
            editor.putFloat(str, ((Float) t).floatValue());
        }
        if (t instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) t).booleanValue());
        }
        if (t instanceof String) {
            editor.putString(str, (String) t);
        }
    }

    public static <T> void Is(Is.Eq eq, String str, T t) {
        if (t instanceof Integer) {
            eq.putInt(str, ((Integer) t).intValue());
        }
        if (t instanceof Long) {
            eq.putLong(str, ((Long) t).longValue());
        }
        if (t instanceof Float) {
            eq.putFloat(str, ((Float) t).floatValue());
        }
        if (t instanceof Boolean) {
            eq.putBoolean(str, ((Boolean) t).booleanValue());
        }
        if (t instanceof String) {
            eq.putString(str, (String) t);
        }
    }

    public static String Is(Context context, String str, String str2, String str3) {
        Object Is2 = Is(str, str2);
        if (Is2 != null) {
            return String.valueOf(Is2);
        }
        Object vDE = vDE(context, str, str2, str3);
        Is(str, str2, vDE);
        return String.valueOf(vDE);
    }

    public static boolean Is(Context context, String str, String str2) {
        String Is2 = Is.Is(str, str2);
        if (VH.bTR(Is2)) {
            return Is.Is(context, Is2).Is(str2);
        }
        SharedPreferences Is3 = Is(context, Is2);
        return Is3 != null && Is3.contains(str2);
    }
}
