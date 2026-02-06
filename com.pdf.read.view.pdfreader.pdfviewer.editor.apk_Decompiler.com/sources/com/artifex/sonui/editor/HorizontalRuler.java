package com.artifex.sonui.editor;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.LinearLayout;

public class HorizontalRuler extends Ruler {
    private Rect a = new Rect();

    /* renamed from: b  reason: collision with root package name */
    private float f3837b;

    public HorizontalRuler(Context context) {
        super(context);
    }

    private static String a(int i) {
        int floor = (int) Math.floor(Math.log((double) ((i + 1) * 25)) / Math.log(26.0d));
        char[] cArr = new char[floor];
        for (int i2 = floor - 1; i2 >= 0; i2--) {
            int i3 = i - 1;
            cArr[i2] = (char) ((char) ((char) ((char) ((char) ((i3 % 26) + 65)))));
            i = i3 / 26;
        }
        return new String(cArr);
    }

    public float getEffectiveScale() {
        return this.f3837b;
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float[] fArr = this.mGraduations;
        if (fArr != null && fArr.length != 0) {
            getLocalVisibleRect(this.a);
            float f = 0.0f;
            int i = 0;
            boolean z = false;
            while (true) {
                float[] fArr2 = this.mGraduations;
                if (i < fArr2.length) {
                    float round = (float) Math.round(fArr2[i]);
                    float f2 = this.mScale;
                    int i2 = this.mOffsetX;
                    int i3 = ((int) (f * f2)) - i2;
                    int i4 = ((int) (f2 * round)) - i2;
                    this.mRect.set(i3, 0, i4, getHeight());
                    if (canvas.getClipBounds().intersect(this.mRect)) {
                        z = true;
                    } else if (z) {
                        return;
                    }
                    this.mRect.set(i3, 0, i4, getHeight());
                    canvas.drawRect(this.mRect, this.mPaint);
                    drawTextCentered(canvas, this.mPaint, a(i), (float) ((i3 + i4) / 2), (float) (getHeight() / 2));
                    i++;
                    f = round;
                } else {
                    return;
                }
            }
        }
    }

    public void onUpdate() {
        Point realScreenSize = Utilities.getRealScreenSize(getContext());
        int i = realScreenSize.x;
        int i2 = realScreenSize.y;
        int dimension = (int) (((float) ((int) getResources().getDimension(R.dimen.sodk_editor_hruler_base_size))) * this.mScale);
        int min = Math.min(dimension, (((int) Math.sqrt((double) ((i2 * i2) + (i * i)))) * 7) / 100);
        this.f3837b = (this.mScale * ((float) min)) / ((float) dimension);
        getLayoutParams().height = min;
        requestLayout();
        invalidate();
        ((LinearLayout) getParent()).getLayoutParams().height = min;
        getParent().requestLayout();
        invalidate();
    }

    public HorizontalRuler(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public HorizontalRuler(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
