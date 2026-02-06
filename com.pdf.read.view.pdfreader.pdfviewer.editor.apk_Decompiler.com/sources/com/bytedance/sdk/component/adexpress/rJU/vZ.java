package com.bytedance.sdk.component.adexpress.rJU;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.graphics.Paint;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;

public class vZ extends ImageView {
    private boolean Bm = true;
    private float Da;
    private AnimatedImageDrawable EM;
    private int Eq;
    private Movie Is;
    private int PLq;
    private float VH;
    private float bTR;
    private volatile boolean eAq;
    private boolean eV = true;
    private int nO;
    private boolean rJU = false;
    private long vDE;
    private boolean vZ = true;

    public vZ(Context context) {
        super(context);
        Is();
    }

    private void Eq() {
        if (this.Is != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (this.vDE == 0) {
                this.vDE = uptimeMillis;
            }
            int duration = this.Is.duration();
            if (duration == 0) {
                duration = 1000;
            }
            if (this.Bm || Math.abs(duration - this.Eq) >= 60) {
                this.Eq = (int) ((uptimeMillis - this.vDE) % ((long) duration));
                return;
            }
            this.Eq = duration;
            this.eAq = true;
        }
    }

    private void setDrawable(Drawable drawable) {
        if (drawable != null) {
            setImageDrawable(drawable);
            if (drawable instanceof AnimatedImageDrawable) {
                AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) drawable;
                this.EM = animatedImageDrawable;
                if (!this.eAq) {
                    animatedImageDrawable.start();
                }
                if (!this.Bm) {
                    animatedImageDrawable.setRepeatCount(0);
                }
            }
            vDE();
        }
    }

    private void vDE() {
        if (this.Is != null && !this.eV && this.vZ) {
            postInvalidateOnAnimation();
        }
    }

    public void Is() {
        if (!this.eV) {
            setLayerType(1, (Paint) null);
        }
    }

    public void onDraw(Canvas canvas) {
        if (this.Is == null || this.eV) {
            super.onDraw(canvas);
            return;
        }
        try {
            if (!this.eAq) {
                Eq();
                Is(canvas);
                vDE();
                return;
            }
            Is(canvas);
        } catch (Throwable unused) {
        }
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.Is != null && !this.eV) {
            this.bTR = ((float) (getWidth() - this.nO)) / 2.0f;
            this.Da = ((float) (getHeight() - this.PLq)) / 2.0f;
        }
        this.vZ = getVisibility() == 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001d, code lost:
        r5 = android.view.View.MeasureSpec.getSize(r5);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onMeasure(int r5, int r6) {
        /*
            r4 = this;
            super.onMeasure(r5, r6)
            boolean r0 = r4.eV
            if (r0 != 0) goto L_0x004d
            android.graphics.Movie r0 = r4.Is
            if (r0 == 0) goto L_0x004d
            int r0 = r0.width()
            android.graphics.Movie r1 = r4.Is
            int r1 = r1.height()
            int r2 = android.view.View.MeasureSpec.getMode(r5)
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r2 == 0) goto L_0x0027
            int r5 = android.view.View.MeasureSpec.getSize(r5)
            if (r0 <= r5) goto L_0x0027
            float r2 = (float) r0
            float r5 = (float) r5
            float r2 = r2 / r5
            goto L_0x0028
        L_0x0027:
            r2 = r3
        L_0x0028:
            int r5 = android.view.View.MeasureSpec.getMode(r6)
            if (r5 == 0) goto L_0x0038
            int r5 = android.view.View.MeasureSpec.getSize(r6)
            if (r1 <= r5) goto L_0x0038
            float r6 = (float) r1
            float r5 = (float) r5
            float r6 = r6 / r5
            goto L_0x0039
        L_0x0038:
            r6 = r3
        L_0x0039:
            float r5 = java.lang.Math.max(r2, r6)
            float r3 = r3 / r5
            r4.VH = r3
            float r5 = (float) r0
            float r5 = r5 * r3
            int r5 = (int) r5
            r4.nO = r5
            float r6 = (float) r1
            float r6 = r6 * r3
            int r6 = (int) r6
            r4.PLq = r6
            r4.setMeasuredDimension(r5, r6)
        L_0x004d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.rJU.vZ.onMeasure(int, int):void");
    }

    public void onScreenStateChanged(int i) {
        super.onScreenStateChanged(i);
        if (this.Is != null) {
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            this.vZ = z;
            vDE();
        }
    }

    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (this.Is != null) {
            this.vZ = i == 0;
            vDE();
        }
    }

    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (this.Is != null) {
            this.vZ = i == 0;
            vDE();
        }
    }

    public void setRepeatConfig(boolean z) {
        this.Bm = z;
        if (!z) {
            try {
                AnimatedImageDrawable animatedImageDrawable = this.EM;
                if (animatedImageDrawable != null) {
                    animatedImageDrawable.setRepeatCount(0);
                }
            } catch (Exception unused) {
            }
        }
    }

    private void Is(Canvas canvas) {
        Movie movie = this.Is;
        if (movie != null) {
            movie.setTime(this.Eq);
            float f = this.VH;
            if (f == 0.0f) {
                canvas.scale(1.0f, 1.0f);
                this.Is.draw(canvas, 0.0f, 0.0f);
            } else {
                canvas.scale(f, f);
                Movie movie2 = this.Is;
                float f2 = this.bTR;
                float f3 = this.VH;
                movie2.draw(canvas, f2 / f3, this.Da / f3);
            }
            canvas.restore();
        }
    }
}
