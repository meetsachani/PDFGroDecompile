package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

public class MBRotationView extends FrameLayout {
    private Camera a;

    /* renamed from: b  reason: collision with root package name */
    private Matrix f5470b;
    private int c;
    private int d;
    private int e = 40;
    private int f = 20;
    private int g = 0;
    private int h = 0;
    private int i;
    private int j = 0;
    private float k = 0.5f;
    private float l = 0.9f;
    private boolean m = true;
    private boolean n = false;
    private boolean o = false;
    Runnable p = new Runnable() {
        public void run() {
            MBRotationView.this.b();
        }
    };

    public MBRotationView(Context context) {
        super(context);
        a();
    }

    private void b(Canvas canvas) {
        int height = getHeight() / 2;
        int i2 = ((this.g * this.c) / 2) / this.e;
        a(canvas, i2, height, 0);
        a(canvas, i2, height, 1);
        if (Math.abs(this.g) > this.e / 2) {
            a(canvas, i2, height, 3);
            a(canvas, i2, height, 2);
            return;
        }
        a(canvas, i2, height, 2);
        a(canvas, i2, height, 3);
    }

    private int c(int i2) {
        int i3;
        int i4;
        int i5;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    i3 = i2 != 3 ? 0 : this.h;
                } else if (this.o) {
                    i4 = this.h;
                } else {
                    i5 = this.h;
                    i3 = i5 + 1;
                }
            } else if (this.o) {
                i5 = this.h;
                i3 = i5 + 1;
            } else {
                i4 = this.h;
            }
            i3 = i4 - 1;
        } else {
            i3 = this.o ? this.h - 2 : this.h + 2;
        }
        int childCount = i3 % getChildCount();
        return childCount >= 0 ? childCount : getChildCount() + childCount;
    }

    public void dispatchDraw(Canvas canvas) {
        if (getChildCount() != 0) {
            if (this.n) {
                b(canvas);
            } else {
                a(canvas);
            }
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6 = i4 - i2;
        float f2 = (float) i6;
        float f3 = this.k;
        int i7 = (int) (((1.0f - f3) * f2) / 2.0f);
        int i8 = i5 - i3;
        float f4 = (float) i8;
        float f5 = this.l;
        int i9 = (int) (((1.0f - f5) * f4) / 2.0f);
        this.c = (int) (f4 * f5);
        this.d = (int) (f2 * f3);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            childAt.layout(i7, i9, i6 - i7, i8 - i9);
            childAt.setClickable(true);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            int i11 = layoutParams.width;
            int i12 = this.d;
            if (i11 != i12) {
                layoutParams.width = i12;
                layoutParams.height = this.c;
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public void setAutoscroll(boolean z) {
        if (z) {
            postDelayed(this.p, (long) (1000 / this.f));
        }
        this.m = z;
    }

    public void setHeightRatio(float f2) {
        this.l = f2;
    }

    public void setRotateV(boolean z) {
        this.n = z;
        invalidate();
    }

    public void setWidthRatio(float f2) {
        this.k = f2;
    }

    private void a() {
        this.a = new Camera();
        this.f5470b = new Matrix();
        setWillNotDraw(false);
    }

    private void a(Canvas canvas) {
        int width = getWidth() / 2;
        int i2 = ((this.g * this.d) / 2) / this.e;
        b(canvas, i2, width, 0);
        b(canvas, i2, width, 1);
        if (Math.abs(this.g) > this.e / 2) {
            b(canvas, i2, width, 3);
            b(canvas, i2, width, 2);
            return;
        }
        b(canvas, i2, width, 2);
        b(canvas, i2, width, 3);
    }

    private void b(int i2, int i3, int i4) {
        float f2 = ((float) (-i2)) / 2.0f;
        if (i4 == 0) {
            this.a.translate(0.0f, f2, 0.0f);
            float f3 = (float) (-i3);
            this.a.rotateX(f3);
            this.a.translate(0.0f, f2, 0.0f);
            this.a.translate(0.0f, f2, 0.0f);
            this.a.rotateX(f3);
            this.a.translate(0.0f, f2, 0.0f);
        } else if (i4 == 1) {
            this.a.translate(0.0f, f2, 0.0f);
            this.a.rotateX((float) i3);
            this.a.translate(0.0f, f2, 0.0f);
        } else if (i4 == 2) {
            this.a.translate(0.0f, f2, 0.0f);
            this.a.rotateX((float) (-i3));
            this.a.translate(0.0f, f2, 0.0f);
        } else if (i4 == 3) {
            this.a.rotateX(0.0f);
        }
    }

    public MBRotationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    private void a(Canvas canvas, int i2, int i3, int i4) {
        canvas.save();
        this.a.save();
        this.f5470b.reset();
        float f2 = (float) i2;
        this.a.translate(0.0f, f2, 0.0f);
        this.a.rotateX((float) this.g);
        this.a.translate(0.0f, f2, 0.0f);
        if (i2 == 0) {
            if (this.o) {
                b(this.c, this.e, i4);
            } else {
                b(-this.c, -this.e, i4);
            }
        } else if (i2 > 0) {
            b(this.c, this.e, i4);
        } else if (i2 < 0) {
            b(-this.c, -this.e, i4);
        }
        this.a.getMatrix(this.f5470b);
        this.a.restore();
        this.f5470b.preTranslate((float) ((-getWidth()) / 2), (float) (-i3));
        this.f5470b.postTranslate((float) (getWidth() / 2), (float) i3);
        canvas.concat(this.f5470b);
        View childAt = getChildAt(c(i4));
        if (childAt != null) {
            drawChild(canvas, childAt, 0);
        }
        canvas.restore();
    }

    /* access modifiers changed from: private */
    public void b() {
        if (getChildCount() != 0) {
            int i2 = this.g - 1;
            this.g = i2;
            this.i = this.h;
            a(i2);
            if (this.m) {
                postDelayed(this.p, (long) (1000 / this.f));
            }
        }
    }

    public MBRotationView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a();
    }

    private void b(Canvas canvas, int i2, int i3, int i4) {
        canvas.save();
        this.a.save();
        this.f5470b.reset();
        float f2 = (float) i2;
        this.a.translate(f2, 0.0f, 0.0f);
        this.a.rotateY((float) this.g);
        this.a.translate(f2, 0.0f, 0.0f);
        if (i2 == 0) {
            if (this.o) {
                a(this.d, this.e, i4);
            } else {
                a(-this.d, -this.e, i4);
            }
        } else if (i2 > 0) {
            a(this.d, this.e, i4);
        } else if (i2 < 0) {
            a(-this.d, -this.e, i4);
        }
        this.a.getMatrix(this.f5470b);
        this.a.restore();
        this.f5470b.preTranslate((float) (-i3), (float) ((-getHeight()) / 2));
        this.f5470b.postTranslate((float) i3, (float) (getHeight() / 2));
        canvas.concat(this.f5470b);
        View childAt = getChildAt(c(i4));
        if (childAt != null) {
            drawChild(canvas, childAt, 0);
        }
        canvas.restore();
    }

    private void a(int i2) {
        int i3 = this.e;
        int i4 = this.i;
        this.g = i2 % i3;
        b(i4 - (i2 / i3));
        invalidate();
    }

    private void a(int i2, int i3, int i4) {
        if (i4 == 0) {
            float f2 = (float) ((-i2) / 2);
            this.a.translate(f2, 0.0f, 0.0f);
            float f3 = (float) (-i3);
            this.a.rotateY(f3);
            this.a.translate(f2, 0.0f, 0.0f);
            this.a.translate(f2, 0.0f, 0.0f);
            this.a.rotateY(f3);
            this.a.translate(f2, 0.0f, 0.0f);
        } else if (i4 == 1) {
            float f4 = (float) (i2 / 2);
            this.a.translate(f4, 0.0f, 0.0f);
            this.a.rotateY((float) i3);
            this.a.translate(f4, 0.0f, 0.0f);
        } else if (i4 == 2) {
            float f5 = (float) ((-i2) / 2);
            this.a.translate(f5, 0.0f, 0.0f);
            this.a.rotateY((float) (-i3));
            this.a.translate(f5, 0.0f, 0.0f);
        } else if (i4 == 3) {
            this.a.rotateY(0.0f);
        }
    }

    private void b(int i2) {
        int i3;
        this.h = i2;
        if (Math.abs(this.g) > this.e / 2) {
            i3 = c(2);
        } else {
            i3 = c(3);
        }
        if (this.j != i3) {
            this.j = i3;
        }
    }
}
