package com.apm.insight.runtime;

import android.os.SystemClock;
import android.util.Printer;
import com.apm.insight.a;
import java.util.ArrayList;
import java.util.List;

public class i {
    private static i a;

    /* renamed from: b  reason: collision with root package name */
    private long f3240b = -1;
    private final List<Printer> c = new ArrayList();
    private final List<Printer> d = new ArrayList();
    private boolean e = false;

    static {
        new Printer() {
            public final void println(String str) {
                if (str != null) {
                    if (str.charAt(0) == '>') {
                        i.a().a(str);
                    } else if (str.charAt(0) == '<') {
                        i.a().b(str);
                    }
                    i.c();
                }
            }
        };
    }

    private i() {
    }

    public static i a() {
        if (a == null) {
            synchronized (i.class) {
                try {
                    if (a == null) {
                        a = new i();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public static /* synthetic */ Printer c() {
        return null;
    }

    public final boolean b() {
        return this.f3240b != -1 && SystemClock.uptimeMillis() - this.f3240b > 5000;
    }

    public final void b(String str) {
        this.f3240b = SystemClock.uptimeMillis();
        try {
            a(this.d, str);
        } catch (Exception e2) {
            a.b((Throwable) e2);
        }
    }

    public final void a(String str) {
        this.f3240b = -1;
        try {
            a(this.c, str);
        } catch (Exception e2) {
            a.a((Throwable) e2);
        }
    }

    private static void a(List<? extends Printer> list, String str) {
        if (list != null && !list.isEmpty()) {
            try {
                int size = list.size();
                int i = 0;
                while (i < size) {
                    Printer printer = (Printer) list.get(i);
                    if (printer != null) {
                        printer.println(str);
                        i++;
                    } else {
                        return;
                    }
                }
            } catch (Throwable th) {
                a.a(th);
            }
        }
    }
}
