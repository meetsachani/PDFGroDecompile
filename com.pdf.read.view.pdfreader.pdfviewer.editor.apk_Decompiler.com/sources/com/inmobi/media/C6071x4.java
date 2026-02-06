package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.ImageView;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.inmobi.media.x4  reason: case insensitive filesystem */
public final class C6071x4 extends ImageView {
    public C6043v4 a;

    /* renamed from: b  reason: collision with root package name */
    public float f4590b = 1.0f;
    public boolean c = true;
    public String d = "unspecified";

    public C6071x4(Context context) {
        super(context, (AttributeSet) null);
        setLayerType(1, (Paint) null);
    }

    private final int getDensity() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (!(getContext() instanceof Activity)) {
            return PsExtractor.VIDEO_STREAM_MASK;
        }
        Context context = getContext();
        C8255OooO0o0.OooOO0O(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.densityDpi;
    }

    private static /* synthetic */ void getMContentMode$annotations() {
    }

    private final float getScale() {
        float density = ((float) getContext().getResources().getDisplayMetrics().densityDpi) / ((float) getDensity());
        this.f4590b = density;
        if (density < 0.1f) {
            this.f4590b = 0.1f;
        }
        if (this.f4590b > 5.0f) {
            this.f4590b = 5.0f;
        }
        return this.f4590b;
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        float f3;
        canvas.save();
        float f4 = this.f4590b;
        canvas.scale(f4, f4);
        float width = (float) getWidth();
        float height = (float) getHeight();
        C6043v4 v4Var = this.a;
        float d2 = ((float) (v4Var != null ? v4Var.d() : 0)) * this.f4590b;
        C6043v4 v4Var2 = this.a;
        float a2 = ((float) (v4Var2 != null ? v4Var2.a() : 0)) * this.f4590b;
        String str = this.d;
        if (C8255OooO0o0.OooO0o(str, "aspectFill")) {
            f = Math.max(height / a2, width / d2);
            float f5 = width - (d2 * f);
            float f6 = (float) 2;
            float f7 = this.f4590b * f;
            f3 = (f5 / f6) / f7;
            f2 = ((height - (a2 * f)) / f6) / f7;
            canvas.scale(f, f);
        } else if (C8255OooO0o0.OooO0o(str, "aspectFit")) {
            f = Math.min(height / a2, width / d2);
            float f8 = width - (d2 * f);
            float f9 = (float) 2;
            float f10 = this.f4590b * f;
            f3 = (f8 / f9) / f10;
            f2 = ((height - (a2 * f)) / f9) / f10;
            canvas.scale(f, f);
        } else {
            f = height / a2;
            canvas.scale(width / d2, f);
            f3 = 0.0f;
            f2 = 0.0f;
        }
        float[] fArr = {f3, f2, f};
        C6043v4 v4Var3 = this.a;
        if (v4Var3 != null) {
            v4Var3.a(canvas, fArr[0], fArr[1]);
        }
        canvas.restore();
    }

    public final void onDraw(Canvas canvas) {
        C8255OooO0o0.OooOOO0(canvas, "canvas");
        C6043v4 v4Var = this.a;
        if (v4Var == null) {
            return;
        }
        if (v4Var.c()) {
            v4Var.b();
            a(canvas);
            if (this.c) {
                postInvalidateOnAnimation();
                return;
            }
            return;
        }
        a(canvas);
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.c = getVisibility() == 0;
    }

    public final void onMeasure(int i, int i2) {
        int i3;
        this.f4590b = getScale();
        Drawable drawable = getDrawable();
        C6043v4 v4Var = this.a;
        int i4 = 1;
        if (drawable != null) {
            i3 = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (i3 <= 0) {
                i3 = 1;
            }
            if (intrinsicHeight > 0) {
                i4 = intrinsicHeight;
            }
        } else if (v4Var != null) {
            int d2 = v4Var.d();
            int a2 = v4Var.a();
            if (d2 <= 0) {
                d2 = 1;
            }
            if (a2 > 0) {
                i4 = a2;
            }
            i3 = d2;
        } else {
            i4 = 0;
            i3 = 0;
        }
        setMeasuredDimension(View.resolveSize(Math.max(getPaddingLeft() + getPaddingRight() + i3, getSuggestedMinimumWidth()), i), View.resolveSize(Math.max(getPaddingTop() + getPaddingBottom() + i4, getSuggestedMinimumHeight()), i2));
    }

    public final void onScreenStateChanged(int i) {
        super.onScreenStateChanged(i);
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        this.c = z;
        if (z) {
            postInvalidateOnAnimation();
        }
    }

    public final void onVisibilityChanged(View view, int i) {
        C8255OooO0o0.OooOOO0(view, "changedView");
        super.onVisibilityChanged(view, i);
        boolean z = i == 0;
        this.c = z;
        if (z) {
            postInvalidateOnAnimation();
        }
    }

    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        boolean z = i == 0;
        this.c = z;
        if (z) {
            postInvalidateOnAnimation();
        }
    }

    public final void setContentMode(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "contentMode");
        this.d = str;
    }

    public final void setGifImpl(@Nullable C6043v4 v4Var) {
        this.a = v4Var;
        if (v4Var != null) {
            v4Var.a(this);
            v4Var.start();
        }
        requestLayout();
    }

    public final void setPaused(boolean z) {
        C6043v4 v4Var = this.a;
        if (v4Var != null) {
            v4Var.a(z);
        }
    }
}
