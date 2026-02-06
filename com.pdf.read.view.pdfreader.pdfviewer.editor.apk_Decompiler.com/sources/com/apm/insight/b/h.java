package com.apm.insight.b;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Printer;
import java.util.concurrent.CopyOnWriteArrayList;

public final class h {
    private static volatile boolean a;

    /* renamed from: b  reason: collision with root package name */
    private static Printer f3167b;
    private static final CopyOnWriteArrayList<e> c = new CopyOnWriteArrayList<>();
    private static volatile boolean d = false;

    public interface a {
        String a();

        String b();

        String c();
    }

    public static void a() {
        if (!a) {
            a = true;
            f3167b = new Printer() {
                public final void println(String str) {
                    if (!TextUtils.isEmpty(str)) {
                        if (str.charAt(0) == '>') {
                            h.a(true, str);
                        } else if (str.charAt(0) == '<') {
                            h.a(false, str);
                        }
                    }
                }
            };
            i.a();
            i.a(f3167b);
        }
    }

    public static void a(e eVar) {
        CopyOnWriteArrayList<e> copyOnWriteArrayList = c;
        synchronized (copyOnWriteArrayList) {
            copyOnWriteArrayList.add(eVar);
        }
    }

    public static void a(boolean z, String str) {
        e.a = System.nanoTime() / 1000000;
        e.f3159b = SystemClock.currentThreadTimeMillis();
        CopyOnWriteArrayList<e> copyOnWriteArrayList = c;
        for (int i = 0; i < copyOnWriteArrayList.size(); i++) {
            e eVar = copyOnWriteArrayList.get(i);
            if (eVar == null || !eVar.a()) {
                if (!z && eVar.c) {
                    eVar.b("");
                }
            } else if (z) {
                if (!eVar.c) {
                    eVar.a(str);
                }
            } else if (eVar.c) {
                eVar.b(str);
            }
        }
    }
}
