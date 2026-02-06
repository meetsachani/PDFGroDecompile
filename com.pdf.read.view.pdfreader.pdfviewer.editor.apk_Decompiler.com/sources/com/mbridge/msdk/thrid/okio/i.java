package com.mbridge.msdk.thrid.okio;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class i extends t {
    private t e;

    public i(t tVar) {
        if (tVar != null) {
            this.e = tVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    public final i a(t tVar) {
        if (tVar != null) {
            this.e = tVar;
            return this;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    public t b() {
        return this.e.b();
    }

    public long c() {
        return this.e.c();
    }

    public boolean d() {
        return this.e.d();
    }

    public void e() throws IOException {
        this.e.e();
    }

    public final t g() {
        return this.e;
    }

    public t a(long j, TimeUnit timeUnit) {
        return this.e.a(j, timeUnit);
    }

    public t a(long j) {
        return this.e.a(j);
    }

    public t a() {
        return this.e.a();
    }
}
