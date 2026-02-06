package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import com.mbridge.msdk.foundation.controller.c;

public class ProgressBar extends View {
    Runnable a = new a();

    /* renamed from: b  reason: collision with root package name */
    private float f5654b;
    private float c;
    private float d;
    private Drawable e;
    private float f;
    private long g = 25;
    private Handler h = new Handler(Looper.getMainLooper());
    private Drawable i;
    private int j;
    private boolean k = false;
    private boolean l;
    private long m;
    private float n = 0.95f;
    private boolean o = false;
    private Drawable p;
    private Rect q = new Rect();
    private Drawable r;
    private float s;
    private boolean t;
    private int u;
    private int v;
    private int w;
    private long x;

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            ProgressBar.this.invalidate();
        }
    }

    public ProgressBar(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
        setWillNotDraw(false);
    }

    private float getVelocity() {
        if (this.t) {
            return this.l ? 1.0f : 0.4f;
        }
        if (this.x < 2000) {
            return this.v == 1 ? this.l ? 1.0f : 0.4f : this.u == 1 ? this.l ? 0.4f : 0.2f : this.l ? 0.2f : 0.05f;
        }
        return 0.05f;
    }

    public void draw(Canvas canvas) {
        if (!this.k) {
            this.k = true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = this.o ? 0 : currentTimeMillis - this.m;
        this.d = Math.abs(((float) j2) / 1000.0f);
        this.m = currentTimeMillis;
        this.x += j2;
        float velocity = getVelocity();
        this.c = velocity;
        float f2 = (velocity * this.d) + this.f5654b;
        this.f5654b = f2;
        if (!this.t) {
            float f3 = this.n;
            if (f2 > f3) {
                this.f5654b = f3;
            }
        }
        this.q.right = (int) (this.f5654b * this.s);
        this.h.removeCallbacksAndMessages((Object) null);
        this.h.postDelayed(this.a, this.g);
        super.draw(canvas);
        a(canvas, this.d);
    }

    public Bitmap getDrawingCache(boolean z) {
        return null;
    }

    public float getProgress() {
        return this.f5654b;
    }

    public void initResource(boolean z) {
        if (z || (this.i == null && this.p == null && this.r == null && this.e == null)) {
            Drawable drawable = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_highlight", "drawable", c.m().h()));
            this.i = drawable;
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.i.getIntrinsicHeight());
            }
            Drawable drawable2 = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_head", "drawable", c.m().h()));
            this.p = drawable2;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), this.p.getIntrinsicHeight());
            }
            this.r = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_tail", "drawable", c.m().h()));
            this.e = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_end_animation", "drawable", c.m().h()));
        }
    }

    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
    }

    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
    }

    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.s = (float) getMeasuredWidth();
    }

    public void onThemeChange() {
        if (this.k) {
            initResource(true);
        }
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.setBounds(0, 0, (int) (((double) drawable.getIntrinsicWidth()) * 1.5d), getHeight());
        }
        Drawable drawable2 = this.p;
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, getWidth(), getHeight());
        }
    }

    public void setPaused(boolean z) {
        this.o = z;
        if (!z) {
            this.m = System.currentTimeMillis();
        }
    }

    public void setProgress(float f2, boolean z) {
        if (z && f2 >= 1.0f) {
            startEndAnimation();
        }
    }

    public void setProgressBarListener(c cVar) {
    }

    public void setProgressState(int i2) {
        if (i2 == 5) {
            this.u = 1;
            this.v = 0;
            this.w = 0;
            this.x = 0;
        } else if (i2 == 6) {
            this.v = 1;
            if (this.w == 1) {
                startEndAnimation();
            }
            this.x = 0;
        } else if (i2 == 7) {
            startEndAnimation();
        } else if (i2 == 8) {
            this.w = 1;
            if (this.v == 1) {
                startEndAnimation();
            }
        }
    }

    public void setVisibility(int i2) {
        super.setVisibility(i2);
    }

    public void setVisible(boolean z) {
        if (z) {
            this.l = true;
            this.m = System.currentTimeMillis();
            this.d = 0.0f;
            this.x = 0;
            this.t = false;
            this.f = 0.0f;
            this.f5654b = 0.0f;
            this.s = (float) getMeasuredWidth();
            this.o = false;
            this.u = 0;
            this.v = 0;
            this.w = 0;
            Drawable drawable = this.i;
            if (drawable != null) {
                this.j = -drawable.getIntrinsicWidth();
            } else {
                this.j = 0;
            }
            Drawable drawable2 = this.r;
            if (drawable2 != null) {
                drawable2.setAlpha(255);
            }
            Drawable drawable3 = this.e;
            if (drawable3 != null) {
                drawable3.setAlpha(255);
            }
            Drawable drawable4 = this.p;
            if (drawable4 != null) {
                drawable4.setAlpha(255);
            }
            setVisibility(0);
            invalidate();
            return;
        }
        setVisibility(4);
    }

    public void startEndAnimation() {
        if (!this.t) {
            this.t = true;
            this.f = 0.0f;
        }
    }

    private void a(Canvas canvas, float f2) {
        Drawable drawable;
        Drawable drawable2;
        if (this.t) {
            float f3 = this.f;
            float f4 = this.s * 0.5f;
            int i2 = (int) ((1.0f - (f3 / f4)) * 255.0f);
            if (i2 < 0) {
                i2 = 0;
            }
            if (f3 > f4) {
                setVisible(false);
            }
            Drawable drawable3 = this.r;
            if (drawable3 != null) {
                drawable3.setAlpha(i2);
            }
            Drawable drawable4 = this.e;
            if (drawable4 != null) {
                drawable4.setAlpha(i2);
            }
            Drawable drawable5 = this.p;
            if (drawable5 != null) {
                drawable5.setAlpha(i2);
            }
            canvas.save();
            canvas.translate(this.f, 0.0f);
        }
        if (!(this.r == null || this.p == null)) {
            Drawable drawable6 = this.r;
            drawable6.setBounds(0, 0, (int) (((float) this.q.width()) - (((float) this.p.getIntrinsicWidth()) * 0.05f)), drawable6.getIntrinsicHeight());
            this.r.draw(canvas);
        }
        if (!(!this.t || (drawable2 = this.e) == null || this.p == null)) {
            int intrinsicWidth = drawable2.getIntrinsicWidth();
            Drawable drawable7 = this.e;
            drawable7.setBounds(0, 0, intrinsicWidth, drawable7.getIntrinsicHeight());
            canvas.save();
            canvas.translate((float) (-intrinsicWidth), 0.0f);
            this.e.draw(canvas);
            canvas.restore();
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate((float) (this.q.width() - getWidth()), 0.0f);
            this.p.draw(canvas);
            canvas.restore();
        }
        if (!this.t && Math.abs(this.f5654b - this.n) < 1.0E-5f && (drawable = this.i) != null) {
            int i3 = (int) ((f2 * 0.2f * this.s) + ((float) this.j));
            this.j = i3;
            if (drawable.getIntrinsicWidth() + i3 >= this.q.width()) {
                this.j = -this.i.getIntrinsicWidth();
            }
            canvas.save();
            canvas.translate((float) this.j, 0.0f);
            this.i.draw(canvas);
            canvas.restore();
        }
        if (this.t) {
            canvas.restore();
        }
    }

    public ProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }
}
