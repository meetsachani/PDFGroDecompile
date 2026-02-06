package com.mbridge.msdk.thrid.okhttp.internal.connection;

import com.mbridge.msdk.thrid.okhttp.internal.c;
import java.io.IOException;

public final class e extends RuntimeException {
    private IOException a;

    /* renamed from: b  reason: collision with root package name */
    private IOException f5918b;

    public e(IOException iOException) {
        super(iOException);
        this.a = iOException;
        this.f5918b = iOException;
    }

    public IOException a() {
        return this.a;
    }

    public IOException b() {
        return this.f5918b;
    }

    public void a(IOException iOException) {
        c.a((Throwable) this.a, (Throwable) iOException);
        this.f5918b = iOException;
    }
}
