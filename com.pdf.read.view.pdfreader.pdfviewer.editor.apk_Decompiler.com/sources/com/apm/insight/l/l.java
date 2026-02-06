package com.apm.insight.l;

import android.os.Build;
import android.text.TextUtils;
import com.apm.insight.a;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStreamReader;
import java.util.Locale;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0OooOO.C8024DxDJysLV5r;

public final class l {
    private static final CharSequence a = "amigo";

    /* renamed from: b  reason: collision with root package name */
    private static final CharSequence f3218b = "funtouch";

    public static String a() {
        String str;
        String str2 = "";
        if (d.b()) {
            if (!d.b()) {
                return str2;
            }
            return "miui_" + a("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
        } else if (d.c()) {
            String str3 = Build.DISPLAY;
            return (str3 == null || !str3.toLowerCase(Locale.getDefault()).contains("flyme")) ? str2 : str3;
        } else if (!b()) {
            String a2 = d.a();
            if (a2 == null || !a2.toLowerCase(Locale.getDefault()).contains("emotionui")) {
                str = str2;
            } else {
                StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(a2, "_");
                OooOO0o.append(Build.DISPLAY);
                str = OooOO0o.toString();
            }
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            String a3 = a("ro.vivo.os.build.display.id");
            if (TextUtils.isEmpty(a3) || !a3.toLowerCase(Locale.getDefault()).contains(f3218b)) {
                String str4 = Build.DISPLAY;
                if (TextUtils.isEmpty(str4) || !str4.toLowerCase(Locale.getDefault()).contains(a)) {
                    String str5 = Build.MANUFACTURER + Build.BRAND;
                    if (!TextUtils.isEmpty(str5)) {
                        String lowerCase = str5.toLowerCase(Locale.getDefault());
                        if (lowerCase.contains(C8024DxDJysLV5r.o000o0OO) || lowerCase.contains("qiku")) {
                            return C0810OooO0o.OooOO0O(new StringBuilder(), a("ro.build.uiversion"), "_", str4);
                        }
                    }
                    if (!TextUtils.isEmpty(a("ro.letv.release.version"))) {
                        str2 = C0810OooO0o.OooOO0O(new StringBuilder("eui_"), a("ro.letv.release.version"), "_", str4);
                    }
                    return !TextUtils.isEmpty(str2) ? str2 : str4;
                }
                StringBuilder OooOO0o2 = C2371HISPj7KHQ7.OooOO0o(str4, "_");
                OooOO0o2.append(a("ro.gn.sv.version"));
                return OooOO0o2.toString();
            }
            return a("ro.vivo.os.build.display.id") + "_" + a("ro.vivo.product.version");
        } else if (!b()) {
            return str2;
        } else {
            return "coloros_" + a("ro.build.version.opporom") + "_" + Build.DISPLAY;
        }
    }

    private static boolean b() {
        String str = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(str)) {
            return str.toLowerCase(Locale.getDefault()).contains("oppo");
        }
        return false;
    }

    private static String a(String str) {
        BufferedReader bufferedReader;
        String str2 = "";
        try {
            Process exec = Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str)));
            bufferedReader = new BufferedReader(new InputStreamReader(exec.getInputStream()), 1024);
            try {
                str2 = bufferedReader.readLine();
                exec.destroy();
                a.a((Closeable) bufferedReader);
                return str2;
            } catch (Throwable unused) {
                a.a((Closeable) bufferedReader);
                return str2;
            }
        } catch (Throwable unused2) {
            bufferedReader = null;
            a.a((Closeable) bufferedReader);
            return str2;
        }
    }
}
