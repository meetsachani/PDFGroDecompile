package oOOO0O0O.oO000OOo;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.artifex.sonui.editor.R;
import oOOO0O0O.o000Oo00.Wja3o2vx62;
import oOOO0O0O.oO0OO0oo.C7772DxDJysLV5r;
import oOOO0O0O.oO0OO0oo.C7776cWbN6pumKk;
import oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62;

public final class HISPj7KHQ7 extends C7877Wja3o2vx62 implements C7772DxDJysLV5r {
    public boolean o0000OOo;
    public Paint o0000Oo;
    public boolean o0000Oo0;
    public int o0000OoO;
    public boolean o0000o;
    public int o0000o0;
    public float o0000o0O;
    public long o0000o0o;
    public AccelerateDecelerateInterpolator o0000oO0;

    public final int BsUTWEAMAI(C7776cWbN6pumKk cwbn6pumkk, boolean z) {
        this.o0000o = false;
        this.o0000o0o = 0;
        this.o0000Oo.setColor(this.o0000OoO);
        return 0;
    }

    public final void Wja3o2vx62(C7776cWbN6pumKk cwbn6pumkk, int i, int i2) {
        if (!this.o0000o) {
            invalidate();
            this.o0000o = true;
            this.o0000o0o = System.currentTimeMillis();
            this.o0000Oo.setColor(this.o0000o0);
        }
    }

    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2 = canvas;
        int width = getWidth();
        int height = getHeight();
        float f = this.o0000o0O;
        float min = (((float) Math.min(width, height)) - (f * 2.0f)) / 6.0f;
        float f2 = min * 2.0f;
        float f3 = (((float) width) / 2.0f) - (f2 + f);
        float f4 = ((float) height) / 2.0f;
        long currentTimeMillis = System.currentTimeMillis();
        int i = 0;
        while (i < 3) {
            int i2 = i + 1;
            long j = (currentTimeMillis - this.o0000o0o) - ((long) (i2 * R.styleable.AppCompatTheme_windowNoTitle));
            float interpolation = this.o0000oO0.getInterpolation(j > 0 ? ((float) (j % 750)) / 750.0f : 0.0f);
            canvas.save();
            float f5 = (float) i;
            canvas2.translate((f5 * f) + (f2 * f5) + f3, f4);
            float f6 = f2;
            if (((double) interpolation) < 0.5d) {
                float f7 = 1.0f - ((interpolation * 2.0f) * 0.7f);
                canvas2.scale(f7, f7);
            } else {
                float f8 = ((interpolation * 2.0f) * 0.7f) - 0.4f;
                canvas2.scale(f8, f8);
            }
            canvas2.drawCircle(0.0f, 0.0f, min, this.o0000Oo);
            canvas.restore();
            f2 = f6;
            i = i2;
        }
        super.dispatchDraw(canvas);
        if (this.o0000o) {
            invalidate();
        }
    }

    @Deprecated
    public void setPrimaryColors(int... iArr) {
        if (!this.o0000Oo0 && iArr.length > 1) {
            int i = iArr[0];
            this.o0000o0 = i;
            this.o0000Oo0 = true;
            if (this.o0000o) {
                this.o0000Oo.setColor(i);
            }
            this.o0000Oo0 = false;
        }
        if (!this.o0000OOo) {
            if (iArr.length > 1) {
                int i2 = iArr[1];
                this.o0000OoO = i2;
                this.o0000OOo = true;
                if (!this.o0000o) {
                    this.o0000Oo.setColor(i2);
                }
            } else if (iArr.length > 0) {
                int eyd3OXAZgV = Wja3o2vx62.eyd3OXAZgV(-1711276033, iArr[0]);
                this.o0000OoO = eyd3OXAZgV;
                this.o0000OOo = true;
                if (!this.o0000o) {
                    this.o0000Oo.setColor(eyd3OXAZgV);
                }
            }
            this.o0000OOo = false;
        }
    }
}
