package com.artifex.sonui.editor;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import java.util.Arrays;

public class Ruler extends View {
    private boolean a = false;

    /* renamed from: b  reason: collision with root package name */
    private final Rect f3870b = new Rect();
    protected float[] mGraduations = null;
    protected int mOffsetX;
    protected int mOffsetY;
    protected final Paint mPaint = new Paint();
    protected final Rect mRect = new Rect();
    protected float mScale;

    public Ruler(Context context) {
        super(context);
        a();
    }

    private void a() {
        setWillNotDraw(false);
        this.mPaint.setTypeface(Typeface.DEFAULT_BOLD);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setColor(-16777216);
        Paint paint = this.mPaint;
        paint.setTextSize(paint.getTextSize() * 2.0f);
    }

    public void drawTextCentered(Canvas canvas, Paint paint, String str, float f, float f2) {
        float textSize = paint.getTextSize();
        Paint.Style style = paint.getStyle();
        paint.setTextSize((getEffectiveScale() * textSize) / 2.0f);
        paint.getTextBounds(str, 0, str.length(), this.f3870b);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        canvas.drawText(str, f - this.f3870b.exactCenterX(), f2 - this.f3870b.exactCenterY(), paint);
        paint.setTextSize(textSize);
        paint.setStyle(style);
    }

    public float getEffectiveScale() {
        return this.mScale;
    }

    public void onUpdate() {
        throw new AssertionError();
    }

    public void setGraduations(float[] fArr) {
        if (!Arrays.equals(fArr, this.mGraduations)) {
            this.a = true;
        }
        this.mGraduations = fArr;
    }

    public void setOffsetX(int i) {
        if (i != this.mOffsetX) {
            this.a = true;
        }
        this.mOffsetX = i;
    }

    public void setOffsetY(int i) {
        if (i != this.mOffsetY) {
            this.a = true;
        }
        this.mOffsetY = i;
    }

    public void setScale(float f) {
        if (f != this.mScale) {
            this.a = true;
        }
        this.mScale = f;
    }

    public void update() {
        if (this.a) {
            this.a = false;
            new Handler().post(new Runnable() {
                public void run() {
                    this.onUpdate();
                }
            });
        }
    }

    public Ruler(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public Ruler(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
