package com.bykv.vk.openvk.preload.b;

import com.bykv.vk.openvk.preload.b.b.a;
import java.util.concurrent.atomic.AtomicLong;

public abstract class d<IN, OUT> {
    private static AtomicLong d = new AtomicLong();
    d a;

    /* renamed from: b  reason: collision with root package name */
    IN f4022b;
    OUT c;
    private a e;
    private b f;
    private long g;

    public abstract Object a(b<OUT> bVar, IN in) throws Throwable;

    public void a(Object... objArr) {
    }

    public final long b() {
        return this.g;
    }

    public final void c() {
        a aVar = this.e;
        if (aVar != null) {
            aVar.a(this.f, this);
        }
    }

    public final void d() {
        a aVar = this.e;
        if (aVar != null) {
            aVar.c(this.f, this);
        }
    }

    public final void e() {
        a aVar = this.e;
        if (aVar != null) {
            aVar.b(this.f, this);
        }
    }

    public final OUT f() {
        return this.c;
    }

    public final void a(b bVar, d dVar, IN in, a aVar, Object[] objArr) {
        this.f = new m(bVar);
        this.a = dVar;
        this.f4022b = in;
        this.e = aVar;
        if (dVar != null) {
            this.g = dVar.g;
        } else {
            long andIncrement = d.getAndIncrement();
            this.g = andIncrement;
            if (andIncrement < 0) {
                throw new RuntimeException("Pipeline ID use up!");
            }
        }
        a(objArr);
    }

    public final void b(Throwable th) {
        a aVar = this.e;
        if (aVar != null) {
            aVar.a(this.f, this, th);
        }
    }

    public final void c(Throwable th) {
        a aVar = this.e;
        if (aVar != null) {
            aVar.b(this.f, this, th);
        }
    }

    public final void d(Throwable th) {
        a aVar = this.e;
        if (aVar != null) {
            aVar.c(this.f, this, th);
        }
    }
}
