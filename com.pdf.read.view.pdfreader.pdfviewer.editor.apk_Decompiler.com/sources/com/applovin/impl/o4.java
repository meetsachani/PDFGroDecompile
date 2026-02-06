package com.applovin.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import java.util.Objects;
import java.util.Set;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;

public final class o4 {

    /* renamed from: b  reason: collision with root package name */
    private static k f3418b;
    private static SharedPreferences c;
    private final SharedPreferences a;

    public o4(k kVar) {
        this.a = k.o().getSharedPreferences("com.applovin.sdk.preferences." + kVar.i0(), 0);
        f3418b = kVar;
    }

    public void a(String str, Object obj, SharedPreferences.Editor editor) {
        a(str, obj, (SharedPreferences) null, editor);
    }

    public void b(n4 n4Var, Object obj) {
        b(n4Var, obj, this.a);
    }

    public void a(String str, Object obj, SharedPreferences sharedPreferences) {
        a(str, obj, sharedPreferences, (SharedPreferences.Editor) null);
    }

    public void b(n4 n4Var, Object obj, SharedPreferences sharedPreferences) {
        a(n4Var.a(), obj, sharedPreferences);
    }

    public static void a(String str, Object obj, SharedPreferences sharedPreferences, SharedPreferences.Editor editor) {
        boolean z = editor != null;
        if (!z) {
            editor = sharedPreferences.edit();
        }
        if (obj == null) {
            editor.remove(str);
        } else if (obj instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Float) {
            editor.putFloat(str, ((Float) obj).floatValue());
        } else if (obj instanceof Integer) {
            editor.putInt(str, ((Integer) obj).intValue());
        } else if (obj instanceof Long) {
            editor.putLong(str, ((Long) obj).longValue());
        } else if (obj instanceof Double) {
            editor.putLong(str, Double.doubleToRawLongBits(((Double) obj).doubleValue()));
        } else if (obj instanceof String) {
            editor.putString(str, (String) obj);
        } else if (obj instanceof Set) {
            editor.putStringSet(str, (Set) obj);
        } else {
            o.h("SharedPreferencesManager", "Unable to put default value of invalid type: " + obj);
            return;
        }
        if (!z) {
            a(editor);
        }
    }

    public static void b(n4 n4Var, Object obj, Context context) {
        a(n4Var.a(), obj, a(context), (SharedPreferences.Editor) null);
    }

    public void b(n4 n4Var) {
        a(this.a.edit().remove(n4Var.a()));
    }

    public Object a(n4 n4Var, Object obj) {
        return a(n4Var, obj, this.a);
    }

    public Object a(n4 n4Var, Object obj, SharedPreferences sharedPreferences) {
        return a(n4Var.a(), obj, n4Var.b(), sharedPreferences);
    }

    public static Object a(n4 n4Var, Object obj, Context context) {
        return a(n4Var.a(), obj, n4Var.b(), a(context));
    }

    public static Object a(n4 n4Var, Object obj, SharedPreferences sharedPreferences, boolean z) {
        return a(n4Var.a(), obj, n4Var.b(), sharedPreferences, z);
    }

    public static Object a(String str, Object obj, Class cls, SharedPreferences sharedPreferences) {
        return a(str, obj, cls, sharedPreferences, true);
    }

    public static Object a(String str, Object obj, Class cls, SharedPreferences sharedPreferences, boolean z) {
        Object obj2;
        long j;
        int i;
        Class<Integer> cls2 = Integer.class;
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            if (sharedPreferences.contains(str)) {
                if (Boolean.class.equals(cls)) {
                    obj2 = obj != null ? Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) obj).booleanValue())) : Boolean.valueOf(sharedPreferences.getBoolean(str, false));
                } else if (Float.class.equals(cls)) {
                    obj2 = obj != null ? Float.valueOf(sharedPreferences.getFloat(str, ((Float) obj).floatValue())) : Float.valueOf(sharedPreferences.getFloat(str, 0.0f));
                } else {
                    Class<Long> cls3 = Long.class;
                    if (cls2.equals(cls)) {
                        if (obj != null) {
                            if (obj.getClass().equals(cls3)) {
                                i = ((Long) obj).intValue();
                            } else {
                                i = ((Integer) obj).intValue();
                            }
                            obj2 = Integer.valueOf(sharedPreferences.getInt(str, i));
                        } else {
                            obj2 = Integer.valueOf(sharedPreferences.getInt(str, 0));
                        }
                    } else if (cls3.equals(cls)) {
                        if (obj != null) {
                            if (obj.getClass().equals(cls2)) {
                                j = ((Integer) obj).longValue();
                            } else {
                                j = ((Long) obj).longValue();
                            }
                            obj2 = Long.valueOf(sharedPreferences.getLong(str, j));
                        } else {
                            obj2 = Long.valueOf(sharedPreferences.getLong(str, 0));
                        }
                    } else if (Double.class.equals(cls)) {
                        obj2 = obj != null ? Double.valueOf(Double.longBitsToDouble(sharedPreferences.getLong(str, Double.doubleToRawLongBits(((Double) obj).doubleValue())))) : Double.valueOf(Double.longBitsToDouble(sharedPreferences.getLong(str, 0)));
                    } else if (String.class.equals(cls)) {
                        obj2 = sharedPreferences.getString(str, (String) obj);
                    } else {
                        obj2 = Set.class.isAssignableFrom(cls) ? sharedPreferences.getStringSet(str, (Set) obj) : obj;
                    }
                }
                if (obj2 != null) {
                    return cls.cast(obj2);
                }
                StrictMode.setThreadPolicy(allowThreadDiskReads);
                return obj;
            }
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            return obj;
        } catch (Throwable th) {
            if (z) {
                o.c("SharedPreferencesManager", "Error getting value for key: " + str, th);
            }
            return obj;
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }

    public Object a(n4 n4Var) {
        Object a2 = a(n4Var, (Object) null);
        b(n4Var);
        return a2;
    }

    public void a(SharedPreferences sharedPreferences) {
        a(sharedPreferences.edit().clear());
    }

    public static void a(SharedPreferences.Editor editor) {
        try {
            if (a7.h()) {
                k kVar = f3418b;
                if (kVar == null || kVar.q0() == null) {
                    editor.apply();
                    return;
                }
                r5 q0 = f3418b.q0();
                k kVar2 = f3418b;
                Objects.requireNonNull(editor);
                q0.a((w4) new f6(kVar2, true, "commitSharedPreferencesChanges", new C3381OooO0Oo(editor, 1)), r5.b.OTHER);
                return;
            }
            editor.commit();
        } catch (Throwable unused) {
        }
    }

    private static SharedPreferences a(Context context) {
        if (c == null) {
            c = context.getSharedPreferences("com.applovin.sdk.shared", 0);
        }
        return c;
    }
}
