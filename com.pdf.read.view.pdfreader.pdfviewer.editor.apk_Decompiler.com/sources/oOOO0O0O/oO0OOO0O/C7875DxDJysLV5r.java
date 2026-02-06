package oOOO0O0O.oO0OOo0o;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import oOOO0O0O.o00o000.C2660SJowARcXwM;

/* renamed from: oOOO0O0O.oO0OOo0o.DxDJysLV5r  reason: case insensitive filesystem */
public final class C7875DxDJysLV5r extends C2660SJowARcXwM implements Animatable, ValueAnimator.AnimatorUpdateListener {
    public int o0000OOO;
    public int o0000OOo;
    public ValueAnimator o0000Oo;
    public int o0000Oo0;
    public Path o0000OoO;

    public final void draw(Canvas canvas) {
        Canvas canvas2 = canvas;
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        float f = (float) width;
        float max = Math.max(1.0f, f / 22.0f);
        int i = this.o0000OOO;
        Path path = this.o0000OoO;
        if (!(i == width && this.o0000OOo == height)) {
            path.reset();
            float f2 = f - max;
            float f3 = ((float) height) / 2.0f;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(f2, f3, max, direction);
            float f4 = f - (5.0f * max);
            path.addRect(f4, f3 - max, f2, f3 + max, direction);
            path.addCircle(f4, f3, max, direction);
            this.o0000OOO = width;
            this.o0000OOo = height;
        }
        canvas.save();
        float f5 = f / 2.0f;
        float f6 = ((float) height) / 2.0f;
        canvas2.rotate((float) this.o0000Oo0, f5, f6);
        for (int i2 = 0; i2 < 12; i2++) {
            Paint paint = (Paint) this.o0000OO;
            paint.setAlpha((i2 + 5) * 17);
            canvas2.rotate(30.0f, f5, f6);
            canvas2.drawPath(path, paint);
        }
        canvas.restore();
    }

    public final boolean isRunning() {
        return this.o0000Oo.isRunning();
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.o0000Oo0 = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }

    public final void start() {
        ValueAnimator valueAnimator = this.o0000Oo;
        if (!valueAnimator.isRunning()) {
            valueAnimator.addUpdateListener(this);
            valueAnimator.start();
        }
    }

    public final void stop() {
        ValueAnimator valueAnimator = this.o0000Oo;
        if (valueAnimator.isRunning()) {
            valueAnimator.removeAllListeners();
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.cancel();
        }
    }
}
