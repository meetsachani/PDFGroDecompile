package com.mbridge.msdk.thrid.okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o000ooo0.OooOOO0;

public class t {
    public static final t d = new a();
    private boolean a;

    /* renamed from: b  reason: collision with root package name */
    private long f6001b;
    private long c;

    public static class a extends t {
        public t a(long j) {
            return this;
        }

        public void e() throws IOException {
        }

        public t a(long j, TimeUnit timeUnit) {
            return this;
        }
    }

    public t a(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "timeout < 0: "));
        } else if (timeUnit != null) {
            this.c = timeUnit.toNanos(j);
            return this;
        } else {
            throw new IllegalArgumentException("unit == null");
        }
    }

    public t b() {
        this.c = 0;
        return this;
    }

    public long c() {
        if (this.a) {
            return this.f6001b;
        }
        throw new IllegalStateException("No deadline");
    }

    public boolean d() {
        return this.a;
    }

    public void e() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        } else if (this.a && this.f6001b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public long f() {
        return this.c;
    }

    public t a(long j) {
        this.a = true;
        this.f6001b = j;
        return this;
    }

    public t a() {
        this.a = false;
        return this;
    }
}
