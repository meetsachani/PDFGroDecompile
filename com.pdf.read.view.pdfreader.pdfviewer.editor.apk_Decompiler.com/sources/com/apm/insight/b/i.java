package com.apm.insight.b;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Printer;
import com.apm.insight.e;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public final class i {
    /* access modifiers changed from: private */
    public static int a = 5;

    /* renamed from: b  reason: collision with root package name */
    private static b f3168b;
    private static boolean c;
    private static Printer d;

    public interface a {
    }

    public static class b implements Printer {
        List<Printer> a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        List<Printer> f3169b = new ArrayList();
        boolean c = false;
        private List<Printer> d = new ArrayList();
        private boolean e = false;

        public final void println(String str) {
            if (!TextUtils.isEmpty(str)) {
                i.b();
                if (str.charAt(0) == '>' && this.c) {
                    for (Printer next : this.f3169b) {
                        if (!this.a.contains(next)) {
                            this.a.add(next);
                        }
                    }
                    this.f3169b.clear();
                    this.c = false;
                }
                if (this.a.size() > i.a) {
                    Log.e("LooperPrinterUtils", "wrapper contains too many printer,please check if the useless printer have been removed");
                }
                for (Printer next2 : this.a) {
                    if (next2 != null) {
                        next2.println(str);
                    }
                }
                str.charAt(0);
                i.b();
            }
        }
    }

    public static void a() {
        if (!c) {
            c = true;
            f3168b = new b();
            Printer d2 = d();
            d = d2;
            if (d2 != null) {
                f3168b.a.add(d2);
            }
            if (e.s()) {
                Looper.getMainLooper().setMessageLogging(f3168b);
            }
        }
    }

    public static /* synthetic */ a b() {
        return null;
    }

    private static Printer d() {
        try {
            Field declaredField = Class.forName("android.os.Looper").getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            return (Printer) declaredField.get(Looper.getMainLooper());
        } catch (Exception unused) {
            return null;
        }
    }

    public static void a(Printer printer) {
        if (printer != null && !f3168b.f3169b.contains(printer)) {
            f3168b.f3169b.add(printer);
            f3168b.c = true;
        }
    }
}
