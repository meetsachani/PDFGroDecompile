package com.pgl.ssdk;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;

public class w {
    private static String a;

    /* renamed from: b  reason: collision with root package name */
    private static long[][] f6844b;
    /* access modifiers changed from: private */
    public static String c;

    public static class a implements Runnable {
        public void run() {
            if (TextUtils.isEmpty(w.c)) {
                String unused = w.c = w.d();
                x0.b(z.b(), "romtype", w.c);
            }
        }
    }

    public static JSONArray[] c(Context context) {
        if (f6844b == null) {
            f6844b = (long[][]) com.pgl.ssdk.ces.a.meta(157, context, (Object) null);
        }
        long[][] jArr = f6844b;
        if (jArr == null || jArr.length != 2) {
            f6844b = null;
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        long[][] jArr2 = f6844b;
        int i = 0;
        long[] jArr3 = jArr2[0];
        long[] jArr4 = jArr2[1];
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        while (i < jArr3.length) {
            try {
                jSONArray.put(i, currentTimeMillis - jArr3[i]);
                jSONArray2.put(i, currentTimeMillis - jArr4[i]);
                i++;
            } catch (JSONException unused) {
            }
        }
        return new JSONArray[]{jSONArray, jSONArray2};
    }

    public static boolean d(Context context) {
        Object meta = com.pgl.ssdk.ces.a.meta(155, context, (Object) null);
        if (meta instanceof Boolean) {
            return ((Boolean) meta).booleanValue();
        }
        return false;
    }

    public static int e() {
        return ((Integer) com.pgl.ssdk.ces.a.meta(162, (Context) null, (Object) null)).intValue();
    }

    public static boolean b(Context context) {
        Object meta = com.pgl.ssdk.ces.a.meta(156, context, (Object) null);
        if (meta instanceof Boolean) {
            return ((Boolean) meta).booleanValue();
        }
        return false;
    }

    public static String a(Context context) {
        String str = a;
        if (str != null) {
            return str;
        }
        String string = Settings.Global.getString(context.getContentResolver(), "boot_count");
        a = string;
        return string;
    }

    /* access modifiers changed from: private */
    public static String d() {
        if (b("com.samsung.android.knox.SemPersonaManager") || b("com.samsung.android.knoxguard.KnoxGuardManager")) {
            return "samsung";
        }
        if (b("androidhnext.Manifest") || b("androidhnext.R")) {
            return "honor";
        }
        if (b("androidhwext.Manifest") || b("androidhwext.R")) {
            return "huawei";
        }
        if (b("oppo.Manifest") || b("oppo.R") || b("oplus.Manifest") || b("oplus.R") || b("com.oneplus.Manifest") || b("com.oneplus.R")) {
            return "oppo";
        }
        if (b("vivo.Manifest") || b("vivo.R")) {
            return "vivo";
        }
        if (b("miui.Manifest") || b("miui.R") || b("miui.os.Build")) {
            return "xiaomi";
        }
        if (b("lineageos.platform.Manifest") || b("lineageos.platform.R")) {
            return "lineage";
        }
        if (c("/system/framework/com.motorola.motosignature.jar")) {
            return "moto";
        }
        return (c("/system/framework/transsion-framework.jar") || c("/system/framework/transsion-services.jar")) ? "transsion" : "other";
    }

    private static boolean b(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean c(String str) {
        try {
            return new File(str).exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String c() {
        if (!TextUtils.isEmpty(c)) {
            return c;
        }
        String a2 = x0.a(z.b(), "romtype", (String) null);
        c = a2;
        if (!TextUtils.isEmpty(a2)) {
            return c;
        }
        r0.b(new a());
        return "";
    }
}
