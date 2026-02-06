package com.inmobi.media;

import android.content.Context;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class O8 implements Runnable {
    public final WeakReference a;

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference f4399b;

    public O8(Context context, ImageView imageView) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(imageView, "imageView");
        this.a = new WeakReference(context);
        this.f4399b = new WeakReference(imageView);
    }

    public final void run() {
        Context context = (Context) this.a.get();
        ImageView imageView = (ImageView) this.f4399b.get();
        if (context != null && imageView != null) {
            HashMap hashMap = C5784d9.c;
            N8.a(context, imageView);
        }
    }
}
