package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.graphics.Insets;
import android.hardware.display.DisplayManager;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.ironsource.d9;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.text.Regex;
import oOOO0O0O.o0OOoooO.C4504eyd3OXAZgV;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONObject;

public abstract class N3 {
    public static final O3 a = new O3(0, 2.0f, 0);

    /* renamed from: b  reason: collision with root package name */
    public static final M3 f4390b = new M3(0, 0);
    public static String c;
    public static float d = -1.0f;
    public static boolean e = true;
    public static JSONObject f;
    public static Integer g;
    public static Float h;
    public static final boolean i = E3.a.F();

    public static String a() {
        Display a2;
        Context d2 = Kb.d();
        if (d2 == null || (a2 = a(d2)) == null) {
            return "0x0";
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        a2.getMetrics(displayMetrics);
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        sb.append('x');
        sb.append(i3);
        return sb.toString();
    }

    public static float b() {
        Display a2;
        if (d == -1.0f) {
            Context d2 = Kb.d();
            if (d2 == null || (a2 = a(d2)) == null) {
                return 2.0f;
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            a2.getMetrics(displayMetrics);
            float f2 = displayMetrics.density;
            if (f2 == 0.0f) {
                return 2.0f;
            }
            d = f2;
        }
        return d;
    }

    public static HashMap c() {
        HashMap hashMap = new HashMap();
        try {
            hashMap.put("d-device-screen-density", String.valueOf(b()));
            O3 d2 = d();
            StringBuilder sb = new StringBuilder();
            sb.append(d2.a);
            sb.append('X');
            sb.append(d2.f4397b);
            hashMap.put("d-device-screen-size", sb.toString());
            hashMap.put("d-density-dependent-screen-size", a());
            hashMap.put("d-orientation", String.valueOf(g()));
            Float f2 = h;
            hashMap.put("d-textsize", String.valueOf(f2 != null ? f2.floatValue() : 37.0f));
        } catch (Exception unused) {
        }
        return hashMap;
    }

    public static O3 d() {
        Context d2 = Kb.d();
        if (d2 == null) {
            return a;
        }
        Display a2 = a(d2);
        if (a2 == null) {
            return a;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        a2.getMetrics(displayMetrics);
        float f2 = displayMetrics.density;
        return new O3((int) (((float) displayMetrics.widthPixels) / f2), f2, (int) (((float) displayMetrics.heightPixels) / f2));
    }

    public static String e() {
        String str = null;
        if (e) {
            return null;
        }
        String str2 = c;
        if (str2 != null) {
            return str2;
        }
        Context d2 = Kb.d();
        if (d2 != null) {
            ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
            str = C5781d6.a(d2, "display_info_store").a.getString("gesture_margin", (String) null);
        }
        c = str;
        return str;
    }

    public static Integer f() {
        Context d2 = Kb.d();
        if (d2 == null) {
            return null;
        }
        int i2 = Settings.Secure.getInt(d2.getContentResolver(), "navigation_mode", -1);
        if (i2 == 0 || i2 == 1) {
            return 0;
        }
        return i2 != 2 ? null : 1;
    }

    public static byte g() {
        Display a2;
        Context d2 = Kb.d();
        if (d2 == null || (a2 = a(d2)) == null) {
            return 1;
        }
        int rotation = a2.getRotation();
        if (rotation == 1) {
            return 3;
        }
        if (rotation != 2) {
            return rotation != 3 ? (byte) 1 : 4;
        }
        return 2;
    }

    public static O3 h() {
        Context d2 = Kb.d();
        if (d2 == null) {
            return a;
        }
        Display a2 = a(d2);
        if (a2 == null) {
            return a;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        a2.getRealMetrics(displayMetrics);
        float f2 = displayMetrics.density;
        return new O3((int) (((float) displayMetrics.widthPixels) / f2), f2, (int) (((float) displayMetrics.heightPixels) / f2));
    }

    public static final void b(Context context) {
        Window window;
        WindowInsets rootWindowInsets;
        if (!e && (context instanceof Activity) && (window = ((Activity) context).getWindow()) != null && (rootWindowInsets = window.getDecorView().getRootWindowInsets()) != null) {
            a(rootWindowInsets, context);
        }
    }

    public static void a(WindowInsets windowInsets, Context context) {
        C8255OooO0o0.OooOOO0(windowInsets, "insets");
        if (!e) {
            Kb.a((Runnable) new C4504eyd3OXAZgV(29, windowInsets, context));
        }
    }

    public static Display a(Context context) {
        if (E3.a.E()) {
            Object systemService = context.getSystemService("display");
            DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
            if (displayManager != null) {
                return displayManager.getDisplay(0);
            }
            return null;
        }
        Object systemService2 = context.getSystemService("window");
        WindowManager windowManager = systemService2 instanceof WindowManager ? (WindowManager) systemService2 : null;
        if (windowManager != null) {
            return windowManager.getDefaultDisplay();
        }
        return null;
    }

    public static final void b(WindowInsets windowInsets, Context context) {
        C8255OooO0o0.OooOOO0(windowInsets, "$insets");
        try {
            String DxDJysLV5r = windowInsets.getSystemGestureInsets().toString();
            C8255OooO0o0.OooOO0o(DxDJysLV5r, "toString(...)");
            String[] strArr = (String[]) new Regex("Insets").split(DxDJysLV5r, 0).toArray(new String[0]);
            StringBuffer stringBuffer = new StringBuffer();
            if (strArr.length > 1) {
                String[] strArr2 = (String[]) new Regex(",").split(new Regex("[^0-9,=a-zA-Z]*").replace((CharSequence) strArr[1], ""), 0).toArray(new String[0]);
                stringBuffer.append("{");
                int length = strArr2.length;
                for (int i2 = 0; i2 < length; i2++) {
                    String[] strArr3 = (String[]) new Regex(d9.i.f4696b).split(strArr2[i2], 0).toArray(new String[0]);
                    if (strArr3.length == 2) {
                        stringBuffer.append('\"' + strArr3[0] + '\"');
                        stringBuffer.append(":");
                        stringBuffer.append(C6083y2.b(((float) Integer.parseInt(strArr3[1])) / b()));
                        if (i2 < strArr2.length - 1) {
                            stringBuffer.append(", ");
                        }
                    }
                }
                stringBuffer.append("}");
            }
            if (stringBuffer.length() > 0) {
                c = stringBuffer.toString();
                ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
                C8255OooO0o0.OooOO0(context);
                C5796e6.a(C5781d6.a(context, "display_info_store"), "gesture_margin", stringBuffer.toString(), false, 4, (Object) null);
            }
        } catch (Exception unused) {
        }
    }

    public static int a(WindowInsets windowInsets) {
        C8255OooO0o0.OooOOO0(windowInsets, "insets");
        if (E3.a.z()) {
            I9 a2 = J9.a(g());
            Insets BsUTWEAMAI = windowInsets.getInsets(16);
            C8255OooO0o0.OooOO0o(BsUTWEAMAI, "getInsets(...)");
            int ordinal = a2.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal != 3) {
                            throw new NoWhenBranchMatchedException();
                        } else if (!(BsUTWEAMAI.right == 0 && BsUTWEAMAI.bottom == 0)) {
                            return 1;
                        }
                    }
                } else if (!(BsUTWEAMAI.left == 0 && BsUTWEAMAI.bottom == 0)) {
                    return 1;
                }
            }
            if (!(BsUTWEAMAI.left == 0 && BsUTWEAMAI.right == 0)) {
                return 1;
            }
        }
        return 0;
    }

    public static void a(LinkedHashMap linkedHashMap) {
        C8255OooO0o0.OooOOO0(linkedHashMap, "value");
        Context d2 = Kb.d();
        if (d2 != null) {
            Kb.a((Runnable) new C4504eyd3OXAZgV(28, linkedHashMap, d2));
        }
    }

    public static final void a(Map map, Context context) {
        C8255OooO0o0.OooOOO0(map, "$value");
        C8255OooO0o0.OooOOO0(context, "$context");
        Objects.toString(map);
        if (f == null) {
            f = new JSONObject();
        }
        for (Number intValue : map.keySet()) {
            int intValue2 = intValue.intValue();
            JSONObject jSONObject = f;
            if (jSONObject != null) {
                jSONObject.put(String.valueOf(intValue2), map.get(Integer.valueOf(intValue2)));
            }
        }
        ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
        C5796e6 a2 = C5781d6.a(context, "display_info_store");
        JSONObject jSONObject2 = f;
        C5796e6.a(a2, "safe_area", jSONObject2 != null ? jSONObject2.toString() : null, false, 4, (Object) null);
    }

    public static void a(Integer num) {
        Context d2 = Kb.d();
        if (d2 != null) {
            Kb.a((Runnable) new C6530OooOO0o(0, (Object) num, (Object) d2));
        }
    }

    public static final void a(Integer num, Context context) {
        C8255OooO0o0.OooOOO0(context, "$context");
        g = num;
        ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
        C5796e6.a(C5781d6.a(context, "display_info_store"), "nav_bar_type", num != null ? num.intValue() : -1, false, 4, (Object) null);
    }
}
