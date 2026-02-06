package com.inmobi.media;

import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class S6 implements R6 {
    public final R6 a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicBoolean f4422b = new AtomicBoolean(false);

    public S6(R6 r6) {
        C8255OooO0o0.OooOOO0(r6, "mediaChangeReceiver");
        this.a = r6;
    }

    public final void a() {
        if (this.f4422b.getAndSet(false)) {
            this.a.a();
        }
    }

    public final void b() {
        if (!this.f4422b.getAndSet(true)) {
            this.a.b();
        }
    }
}
