package com.inmobi.media;

import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import com.ironsource.vc;
import java.io.File;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class V0 implements C6043v4 {
    public final AnimatedImageDrawable a;

    public V0(String str) {
        C8255OooO0o0.OooOOO0(str, vc.c.c);
        Drawable decodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(new File(str)));
        C8255OooO0o0.OooOO0O(decodeDrawable, "null cannot be cast to non-null type android.graphics.drawable.AnimatedImageDrawable");
        this.a = (AnimatedImageDrawable) decodeDrawable;
    }

    public final void a(C6071x4 x4Var) {
    }

    public final void b() {
    }

    public final boolean c() {
        return this.a.isRunning();
    }

    public final int d() {
        return this.a.getIntrinsicWidth();
    }

    public final void e() {
        this.a.start();
    }

    public final void start() {
        this.a.registerAnimationCallback(new U0(this));
        this.a.start();
    }

    public final void a(boolean z) {
    }

    public final int a() {
        return this.a.getIntrinsicHeight();
    }

    public final void a(Canvas canvas, float f, float f2) {
        C8255OooO0o0.OooOO0(canvas);
        canvas.translate(f, f2);
        this.a.draw(canvas);
    }
}
