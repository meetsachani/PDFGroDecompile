package com.ironsource;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class a extends Thread {
    private static final int l = 1;
    private static final b m = new C0125a();
    private static final gj n = new b();
    private b a = m;

    /* renamed from: b  reason: collision with root package name */
    private gj f4604b = n;
    private final Handler c = new Handler(Looper.getMainLooper());
    private final int d;
    private String e = "";
    private boolean f = false;
    private boolean g = false;
    /* access modifiers changed from: private */
    public volatile int h = 0;
    private int i = 1;
    private int j = 0;
    private final Runnable k = new c();

    /* renamed from: com.ironsource.a$a  reason: collision with other inner class name */
    public class C0125a implements b {
        public void a() {
        }

        public void b() {
            throw new RuntimeException("ANRHandler has given up");
        }
    }

    public class b implements gj {
        public void a(InterruptedException interruptedException) {
            Log.w("ANRHandler", "Interrupted: " + interruptedException.getMessage());
        }
    }

    public class c implements Runnable {
        public c() {
        }

        public void run() {
            a aVar = a.this;
            int unused = aVar.h = (aVar.h + 1) % Integer.MAX_VALUE;
        }
    }

    public a(int i2) {
        this.d = i2;
    }

    public int a() {
        return this.j;
    }

    public int b() {
        return this.i;
    }

    public a c() {
        this.e = null;
        return this;
    }

    public void run() {
        setName("|ANR-ANRHandler|");
        int i2 = -1;
        while (!isInterrupted() && this.j < this.i) {
            int i3 = this.h;
            this.c.post(this.k);
            try {
                Thread.sleep((long) this.d);
                if (this.h != i3) {
                    this.j = 0;
                } else if (this.g || !Debug.isDebuggerConnected()) {
                    this.j++;
                    this.a.a();
                    String str = q9.l;
                    if (str != null && !str.trim().isEmpty()) {
                        new mc(q9.l, String.valueOf(System.currentTimeMillis()), "ANR").a();
                    }
                } else {
                    if (this.h != i2) {
                        Log.w("ANRHandler", "An ANR was detected but ignored because the debugger is connected (you can prevent this with setIgnoreDebugger(true))");
                    }
                    i2 = this.h;
                }
            } catch (InterruptedException e2) {
                this.f4604b.a(e2);
                return;
            }
        }
        if (this.j >= this.i) {
            this.a.b();
        }
    }

    public a b(boolean z) {
        this.f = z;
        return this;
    }

    public a a(b bVar) {
        if (bVar == null) {
            bVar = m;
        }
        this.a = bVar;
        return this;
    }

    public a a(gj gjVar) {
        if (gjVar == null) {
            gjVar = n;
        }
        this.f4604b = gjVar;
        return this;
    }

    public a a(String str) {
        if (str == null) {
            str = "";
        }
        this.e = str;
        return this;
    }

    public a a(boolean z) {
        this.g = z;
        return this;
    }

    private String a(StackTraceElement[] stackTraceElementArr) {
        String str = "";
        if (stackTraceElementArr != null && stackTraceElementArr.length > 0) {
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                if (stackTraceElement != null) {
                    StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
                    OooOO0O.append(stackTraceElement.toString());
                    OooOO0O.append(";\n");
                    str = OooOO0O.toString();
                }
            }
        }
        return str;
    }

    public void a(int i2) {
        this.i = i2;
    }
}
