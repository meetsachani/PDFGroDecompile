package com.mbridge.msdk.thrid.okio;

import java.io.IOException;

public abstract class g implements r {
    private final r a;

    public g(r rVar) {
        if (rVar != null) {
            this.a = rVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    public void a(c cVar, long j) throws IOException {
        this.a.a(cVar, j);
    }

    public t b() {
        return this.a.b();
    }

    public void close() throws IOException {
        this.a.close();
    }

    public void flush() throws IOException {
        this.a.flush();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.a.toString() + ")";
    }
}
