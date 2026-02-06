package oOOO0O0O.o0oO0O0o;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import java.nio.ByteBuffer;
import java.util.List;
import oOOO0O0O.o00o000.C2663eyd3OXAZgV;
import oOOO0O0O.o0OoO00O.C4728OooO0O0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0oO0O0o.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C4809R7N8DF4OVS extends Drawable implements C4804OooO00o, Animatable {
    private static final int GRAVITY = 119;
    private List<C2663eyd3OXAZgV> animationCallbacks;
    private boolean applyGravity;
    private Rect destRect;
    private boolean isRecycled;
    private boolean isRunning;
    private boolean isStarted;
    private boolean isVisible = true;
    private int loopCount;
    private int maxLoopCount = -1;
    private Paint paint;
    private final C4801BsUTWEAMAI state;

    public C4809R7N8DF4OVS(C4801BsUTWEAMAI bsUTWEAMAI) {
        C8368OooOo0o.OooOOo0(bsUTWEAMAI, "Argument must not be null");
        this.state = bsUTWEAMAI;
    }

    public final void BsUTWEAMAI() {
        this.isRecycled = true;
        this.state.HISPj7KHQ7.HISPj7KHQ7();
    }

    public final void DxDJysLV5r() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        if (callback == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (this.state.HISPj7KHQ7.DxDJysLV5r() == this.state.HISPj7KHQ7.R7N8DF4OVS() - 1) {
            this.loopCount++;
        }
        int i = this.maxLoopCount;
        if (i != -1 && this.loopCount >= i) {
            List<C2663eyd3OXAZgV> list = this.animationCallbacks;
            if (list != null) {
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    this.animationCallbacks.get(i2).HISPj7KHQ7(this);
                }
            }
            stop();
        }
    }

    public final ByteBuffer HISPj7KHQ7() {
        return this.state.HISPj7KHQ7.Wja3o2vx62();
    }

    public final void R7N8DF4OVS(C4728OooO0O0 oooO0O0, Bitmap bitmap) {
        this.state.HISPj7KHQ7.OooO0OO(oooO0O0, bitmap);
    }

    public final Bitmap Wja3o2vx62() {
        return this.state.HISPj7KHQ7.BsUTWEAMAI();
    }

    public final void cWbN6pumKk() {
        C8368OooOo0o.OooOOOO(!this.isRecycled, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.state.HISPj7KHQ7.R7N8DF4OVS() == 1) {
            invalidateSelf();
        } else if (!this.isRunning) {
            this.isRunning = true;
            this.state.HISPj7KHQ7.OooO0Oo(this);
            invalidateSelf();
        }
    }

    public final void draw(Canvas canvas) {
        if (!this.isRecycled) {
            if (this.applyGravity) {
                int intrinsicWidth = getIntrinsicWidth();
                int intrinsicHeight = getIntrinsicHeight();
                Rect bounds = getBounds();
                if (this.destRect == null) {
                    this.destRect = new Rect();
                }
                Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.destRect);
                this.applyGravity = false;
            }
            Bitmap eyd3OXAZgV = this.state.HISPj7KHQ7.eyd3OXAZgV();
            if (this.destRect == null) {
                this.destRect = new Rect();
            }
            Rect rect = this.destRect;
            if (this.paint == null) {
                this.paint = new Paint(2);
            }
            canvas.drawBitmap(eyd3OXAZgV, (Rect) null, rect, this.paint);
        }
    }

    public final int eyd3OXAZgV() {
        return this.state.HISPj7KHQ7.SJowARcXwM();
    }

    public final Drawable.ConstantState getConstantState() {
        return this.state;
    }

    public final int getIntrinsicHeight() {
        return this.state.HISPj7KHQ7.cWbN6pumKk();
    }

    public final int getIntrinsicWidth() {
        return this.state.HISPj7KHQ7.OyIbF7L6XB();
    }

    public final int getOpacity() {
        return -2;
    }

    public final boolean isRunning() {
        return this.isRunning;
    }

    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.applyGravity = true;
    }

    public final void setAlpha(int i) {
        if (this.paint == null) {
            this.paint = new Paint(2);
        }
        this.paint.setAlpha(i);
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.paint == null) {
            this.paint = new Paint(2);
        }
        this.paint.setColorFilter(colorFilter);
    }

    public final boolean setVisible(boolean z, boolean z2) {
        C8368OooOo0o.OooOOOO(!this.isRecycled, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.isVisible = z;
        if (!z) {
            this.isRunning = false;
            this.state.HISPj7KHQ7.OooO0o0(this);
        } else if (this.isStarted) {
            cWbN6pumKk();
        }
        return super.setVisible(z, z2);
    }

    public final void start() {
        this.isStarted = true;
        this.loopCount = 0;
        if (this.isVisible) {
            cWbN6pumKk();
        }
    }

    public final void stop() {
        this.isStarted = false;
        this.isRunning = false;
        this.state.HISPj7KHQ7.OooO0o0(this);
    }
}
