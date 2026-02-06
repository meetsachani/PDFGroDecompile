package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.w;
import java.util.concurrent.atomic.AtomicInteger;

public class x {
    private static final AtomicInteger a = new AtomicInteger();

    /* renamed from: b  reason: collision with root package name */
    private final Picasso f6879b;
    private final w.a c;
    private boolean d;
    private boolean e;
    private boolean f;
    private int g;
    private int h;
    private int i;
    private int j;
    private Drawable k;
    private Drawable l;
    private Object m;

    public x() {
        this.f = true;
        this.f6879b = null;
        this.c = new w.a((Uri) null, 0, (Bitmap.Config) null);
    }

    private w a(long j2) {
        int andIncrement = a.getAndIncrement();
        w d2 = this.c.d();
        d2.a = andIncrement;
        d2.f6877b = j2;
        boolean z = this.f6879b.loggingEnabled;
        if (z) {
            ag.a("Main", "created", d2.b(), d2.toString());
        }
        w transformRequest = this.f6879b.transformRequest(d2);
        if (transformRequest != d2) {
            transformRequest.a = andIncrement;
            transformRequest.f6877b = j2;
            if (z) {
                String a2 = transformRequest.a();
                ag.a("Main", "changed", a2, "into " + transformRequest);
            }
        }
        return transformRequest;
    }

    private Drawable f() {
        return this.g != 0 ? this.f6879b.context.getResources().getDrawable(this.g) : this.k;
    }

    public x b() {
        this.e = true;
        return this;
    }

    public x c() {
        this.e = false;
        return this;
    }

    public x d() {
        this.c.c();
        return this;
    }

    public x e() {
        this.d = true;
        return this;
    }

    public x(Picasso picasso, Uri uri, int i2) {
        this.f = true;
        if (!picasso.shutdown) {
            this.f6879b = picasso;
            this.c = new w.a(uri, i2, picasso.defaultBitmapConfig);
            return;
        }
        throw new IllegalStateException("Picasso instance already shut down. Cannot submit new requests.");
    }

    public x a() {
        if (this.g != 0) {
            throw new IllegalStateException("Placeholder resource already set.");
        } else if (this.k == null) {
            this.f = false;
            return this;
        } else {
            throw new IllegalStateException("Placeholder image already set.");
        }
    }

    public x a(int i2, int i3) {
        this.c.a(i2, i3);
        return this;
    }

    public x a(ae aeVar) {
        this.c.a(aeVar);
        return this;
    }

    public void a(ImageView imageView) {
        a(imageView, (e) null);
    }

    public void a(ImageView imageView, e eVar) {
        Bitmap quickMemoryCacheCheck;
        ImageView imageView2 = imageView;
        e eVar2 = eVar;
        long nanoTime = System.nanoTime();
        ag.a();
        if (imageView2 == null) {
            throw new IllegalArgumentException("Target must not be null.");
        } else if (!this.c.a()) {
            this.f6879b.cancelRequest(imageView2);
            if (this.f) {
                t.a(imageView2, f());
            }
        } else {
            if (this.e) {
                if (!this.c.b()) {
                    int width = imageView.getWidth();
                    int height = imageView.getHeight();
                    if (width == 0 || height == 0) {
                        if (this.f) {
                            t.a(imageView2, f());
                        }
                        this.f6879b.defer(imageView2, new h(this, imageView2, eVar2));
                        return;
                    }
                    this.c.a(width, height);
                } else {
                    throw new IllegalStateException("Fit cannot be used with resize.");
                }
            }
            w a2 = a(nanoTime);
            String a3 = ag.a(a2);
            if (!p.a(this.i) || (quickMemoryCacheCheck = this.f6879b.quickMemoryCacheCheck(a3)) == null) {
                if (this.f) {
                    t.a(imageView2, f());
                }
                this.f6879b.enqueueAndSubmit(new l(this.f6879b, imageView, a2, this.i, this.j, this.h, this.l, a3, this.m, eVar, this.d));
                return;
            }
            this.f6879b.cancelRequest(imageView2);
            Picasso picasso = this.f6879b;
            Context context = picasso.context;
            Picasso.d dVar = Picasso.d.MEMORY;
            t.a(imageView, context, quickMemoryCacheCheck, dVar, this.d, picasso.indicatorsEnabled);
            if (this.f6879b.loggingEnabled) {
                String b2 = a2.b();
                ag.a("Main", "completed", b2, "from " + dVar);
            }
            if (eVar2 != null) {
                eVar.a();
            }
        }
    }

    public void a(ac acVar) {
        Bitmap quickMemoryCacheCheck;
        long nanoTime = System.nanoTime();
        ag.a();
        if (acVar == null) {
            throw new IllegalArgumentException("Target must not be null.");
        } else if (!this.e) {
            Drawable drawable = null;
            if (!this.c.a()) {
                this.f6879b.cancelRequest(acVar);
                if (this.f) {
                    drawable = f();
                }
                acVar.b(drawable);
                return;
            }
            w a2 = a(nanoTime);
            String a3 = ag.a(a2);
            if (!p.a(this.i) || (quickMemoryCacheCheck = this.f6879b.quickMemoryCacheCheck(a3)) == null) {
                if (this.f) {
                    drawable = f();
                }
                acVar.b(drawable);
                this.f6879b.enqueueAndSubmit(new ad(this.f6879b, acVar, a2, this.i, this.j, this.l, a3, this.m, this.h));
                return;
            }
            this.f6879b.cancelRequest(acVar);
            acVar.a(quickMemoryCacheCheck, Picasso.d.MEMORY);
        } else {
            throw new IllegalStateException("Fit cannot be used with a Target.");
        }
    }
}
