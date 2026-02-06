package com.example.basemodule.utils.shimmer;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import oOOO0O0O.OoooO0.C0672OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oo0oOOo.C4874HISPj7KHQ7;
import oOOO0O0O.oo0oOOo.C4875Wja3o2vx62;
import oOOO0O0O.oo0oOOo.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AutoZoomRippleButton extends C0672OooOO0 {
    public static final /* synthetic */ int o0000OO0 = 0;
    /* access modifiers changed from: private */
    public boolean isRippleAnimating;
    private final ValueAnimator rippleAnimator;
    @NotNull
    private final Paint ripplePaint;
    /* access modifiers changed from: private */
    public float rippleRadius;
    private float rippleX;
    private float rippleY;
    private final ValueAnimator zoomInAnimator;
    private final ValueAnimator zoomOutAnimator;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AutoZoomRippleButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        C8255OooO0o0.OooOOO0(context, "context");
        Paint paint = new Paint(1);
        paint.setColor(context.getColor(17170443));
        paint.setAlpha(40);
        this.ripplePaint = paint;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.9f, 1.0f});
        ofFloat.setDuration(500);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addUpdateListener(new C4874HISPj7KHQ7(this, 0));
        ofFloat.addListener(new eyd3OXAZgV(this, 1));
        this.zoomInAnimator = ofFloat;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{1.0f, 0.9f});
        ofFloat2.setDuration(500);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat2.addUpdateListener(new C4874HISPj7KHQ7(this, 1));
        ofFloat2.addListener(new eyd3OXAZgV(this, 2));
        this.zoomOutAnimator = ofFloat2;
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat3.setDuration(1000);
        ofFloat3.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat3.addUpdateListener(new C4874HISPj7KHQ7(this, 2));
        ofFloat3.addListener(new eyd3OXAZgV(this, 0));
        this.rippleAnimator = ofFloat3;
        post(new C4875Wja3o2vx62(this, 0));
    }

    public static final void BsUTWEAMAI(AutoZoomRippleButton autoZoomRippleButton) {
        autoZoomRippleButton.zoomOutAnimator.start();
    }

    public static final void DxDJysLV5r(AutoZoomRippleButton autoZoomRippleButton) {
        autoZoomRippleButton.rippleX = ((float) autoZoomRippleButton.getWidth()) / 2.0f;
        autoZoomRippleButton.rippleY = ((float) autoZoomRippleButton.getHeight()) / 2.0f;
        autoZoomRippleButton.isRippleAnimating = true;
        autoZoomRippleButton.rippleAnimator.start();
    }

    public static void HISPj7KHQ7(AutoZoomRippleButton autoZoomRippleButton, ValueAnimator valueAnimator) {
        C8255OooO0o0.OooOOO0(valueAnimator, "animation");
        autoZoomRippleButton.rippleRadius = valueAnimator.getAnimatedFraction() * ((float) (Math.max(autoZoomRippleButton.getWidth(), autoZoomRippleButton.getHeight()) / 2)) * 0.9f;
        autoZoomRippleButton.invalidate();
    }

    public final void R7N8DF4OVS() {
        this.zoomInAnimator.start();
    }

    public final void onDraw(Canvas canvas) {
        C8255OooO0o0.OooOOO0(canvas, "canvas");
        super.onDraw(canvas);
        if (this.isRippleAnimating) {
            canvas.drawCircle(this.rippleX, this.rippleY, this.rippleRadius, this.ripplePaint);
        }
    }
}
