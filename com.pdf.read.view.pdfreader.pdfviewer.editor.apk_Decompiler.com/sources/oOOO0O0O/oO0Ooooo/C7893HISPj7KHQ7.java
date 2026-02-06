package oOOO0O0O.oO0OOooo;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.gson.Gson;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.BaseVariableHolder;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OOooo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C7893HISPj7KHQ7 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    @NotNull
    private static final String KEY_CLASS_MAP = "class_map";
    @NotNull
    private static final String SHARED_PREFS_NAME = "PDF_READER_PREFS";
    @NotNull
    private static final Map<String, Object> mCacheMap = new LinkedHashMap();
    @NotNull
    private static HashMap<String, Class<?>> mClassInstanceMap = new HashMap<>();
    @Nullable
    private static final SharedPreferences sharedPreferences;

    static {
        Context appContext = BaseVariableHolder.Companion.HISPj7KHQ7().getAppContext();
        sharedPreferences = appContext != null ? appContext.getSharedPreferences(SHARED_PREFS_NAME, 0) : null;
    }

    public static void HISPj7KHQ7(Context context, Class cls, String str) {
        C8255OooO0o0.OooOOO0(context, "mContext");
        if (!mClassInstanceMap.containsKey(str) || mClassInstanceMap.get(str) == null) {
            mClassInstanceMap.put(str, cls);
            SharedPreferences sharedPreferences2 = context.getSharedPreferences(SHARED_PREFS_NAME, 0);
            SharedPreferences.Editor edit = sharedPreferences2 != null ? sharedPreferences2.edit() : null;
            Gson gson = new Gson();
            HashMap<String, Class<?>> hashMap = mClassInstanceMap;
            LinkedHashMap linkedHashMap = new LinkedHashMap(C8190OooOoO0.Wja3o2vx62(hashMap.size()));
            for (Map.Entry entry : hashMap.entrySet()) {
                Object key = entry.getKey();
                Class cls2 = (Class) entry.getValue();
                linkedHashMap.put(key, cls2 != null ? cls2.getName() : null);
            }
            String json = gson.toJson((Object) linkedHashMap);
            if (edit != null) {
                edit.putString(KEY_CLASS_MAP, json);
            }
            if (edit != null) {
                edit.apply();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0017  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object Wja3o2vx62(java.lang.Object r4, java.lang.String r5) {
        /*
            r0 = 0
            java.util.Map<java.lang.String, java.lang.Object> r1 = mCacheMap     // Catch:{ Exception -> 0x000e }
            boolean r2 = r1.containsKey(r5)     // Catch:{ Exception -> 0x000e }
            if (r2 == 0) goto L_0x0012
            java.lang.Object r1 = r1.get(r5)     // Catch:{ Exception -> 0x000e }
            goto L_0x0013
        L_0x000e:
            r1 = move-exception
            r1.printStackTrace()
        L_0x0012:
            r1 = r0
        L_0x0013:
            if (r1 == 0) goto L_0x0017
            goto L_0x0090
        L_0x0017:
            boolean r1 = r4 instanceof java.lang.Boolean
            if (r1 == 0) goto L_0x002f
            android.content.SharedPreferences r1 = sharedPreferences
            if (r1 == 0) goto L_0x0086
            r0 = r4
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            boolean r0 = r1.getBoolean(r5, r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L_0x0086
        L_0x002f:
            boolean r1 = r4 instanceof java.lang.Integer
            if (r1 == 0) goto L_0x0047
            android.content.SharedPreferences r1 = sharedPreferences
            if (r1 == 0) goto L_0x0086
            r0 = r4
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r0 = r1.getInt(r5, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x0086
        L_0x0047:
            boolean r1 = r4 instanceof java.lang.Float
            if (r1 == 0) goto L_0x005f
            android.content.SharedPreferences r1 = sharedPreferences
            if (r1 == 0) goto L_0x0086
            r0 = r4
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r0 = r1.getFloat(r5, r0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            goto L_0x0086
        L_0x005f:
            boolean r1 = r4 instanceof java.lang.Long
            if (r1 == 0) goto L_0x0077
            android.content.SharedPreferences r1 = sharedPreferences
            if (r1 == 0) goto L_0x0086
            r0 = r4
            java.lang.Number r0 = (java.lang.Number) r0
            long r2 = r0.longValue()
            long r0 = r1.getLong(r5, r2)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            goto L_0x0086
        L_0x0077:
            boolean r1 = r4 instanceof java.lang.String
            if (r1 == 0) goto L_0x0086
            android.content.SharedPreferences r1 = sharedPreferences
            if (r1 == 0) goto L_0x0086
            r0 = r4
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r1.getString(r5, r0)
        L_0x0086:
            if (r0 != 0) goto L_0x0089
            goto L_0x008a
        L_0x0089:
            r4 = r0
        L_0x008a:
            java.util.Map<java.lang.String, java.lang.Object> r0 = mCacheMap
            r0.put(r5, r4)
            r1 = r4
        L_0x0090:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7.Wja3o2vx62(java.lang.Object, java.lang.String):java.lang.Object");
    }

    public static void eyd3OXAZgV(Object obj, String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        try {
            mCacheMap.put(str, obj);
        } catch (Exception e) {
            e.printStackTrace();
        }
        SharedPreferences sharedPreferences2 = sharedPreferences;
        if (sharedPreferences2 != null) {
            SharedPreferences.Editor edit = sharedPreferences2.edit();
            if (obj instanceof Boolean) {
                edit.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Integer) {
                edit.putInt(str, ((Integer) obj).intValue());
            } else if (obj instanceof Float) {
                edit.putFloat(str, ((Float) obj).floatValue());
            } else if (obj instanceof Long) {
                edit.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof String) {
                edit.putString(str, (String) obj);
            } else if (obj != null) {
                Log.e("SharedPrefHelper", "ERROR: Attempting to save non-supported preference");
            }
            edit.apply();
        }
    }
}
