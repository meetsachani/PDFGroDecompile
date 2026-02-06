package com.inmobi.media;

/* renamed from: com.inmobi.media.h0  reason: case insensitive filesystem */
public final class C5835h0 implements X9 {
    public final /* synthetic */ C5925n0 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f4503b;

    public C5835h0(C5925n0 n0Var, boolean z) {
        this.a = n0Var;
        this.f4503b = z;
    }

    public final void a(Object obj) {
        ((Boolean) obj).getClass();
        this.a.a("result pushed to queue");
        if (this.f4503b) {
            C5925n0 n0Var = this.a;
            n0Var.a("session end - cleanup");
            n0Var.g = null;
            n0Var.f.clear();
            n0Var.c.set(false);
            n0Var.d.set(false);
        }
    }

    public final void onError(Exception exc) {
        this.a.a(exc, "error in pushing to queue");
    }
}
