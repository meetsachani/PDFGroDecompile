package com.ironsource;

import java.util.ArrayList;

public class s8 {
    private a a = a.NOT_READY;

    /* renamed from: b  reason: collision with root package name */
    private ArrayList f5123b = new ArrayList();
    private String c;

    public enum a {
        NOT_READY,
        READY
    }

    public s8(String str) {
        this.c = str;
    }

    public synchronized void a() {
        try {
            Object[] array = this.f5123b.toArray();
            for (int i = 0; i < array.length; i++) {
                ((Runnable) array[i]).run();
                array[i] = null;
            }
            this.f5123b.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b() {
        this.a = a.NOT_READY;
    }

    public synchronized void c() {
        this.a = a.READY;
    }

    public synchronized void a(Runnable runnable) {
        if (this.a != a.READY) {
            this.f5123b.add(runnable);
        } else {
            runnable.run();
        }
    }
}
