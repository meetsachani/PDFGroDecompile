package com.artifex.solib;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.LinkedBlockingDeque;

public class r {
    protected LinkedBlockingDeque<a> a = new LinkedBlockingDeque<>();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public boolean f3683b;
    /* access modifiers changed from: private */
    public Looper c = null;
    private Thread d = null;

    public static class a implements Runnable {
        public void a() {
        }

        public void run() {
        }
    }

    public r(Looper looper) {
        this.c = looper;
    }

    public void a() {
        Thread thread = new Thread(new Runnable() {
            public void run() {
                while (r.this.f3683b) {
                    try {
                        a take = r.this.a.take();
                        take.a();
                        new Handler(r.this.c).post(take);
                    } catch (InterruptedException unused) {
                    } catch (Throwable th) {
                        Log.e("Worker", "exception in Worker thread: " + th.toString());
                    }
                }
            }
        });
        this.d = thread;
        thread.start();
        this.f3683b = true;
    }

    public void c() {
        this.f3683b = false;
        this.d.interrupt();
        this.a.clear();
    }

    public void a(a aVar) {
        if (this.f3683b) {
            try {
                this.a.put(aVar);
            } catch (Throwable th) {
                Log.e("Worker", "exception in Worker.add: " + th.toString());
            }
        }
    }

    public void b(a aVar) {
        if (this.f3683b) {
            try {
                this.a.addFirst(aVar);
            } catch (Throwable th) {
                Log.e("Worker", "exception in Worker.addFirst: " + th.toString());
            }
        }
    }

    public boolean b() {
        return this.f3683b;
    }
}
