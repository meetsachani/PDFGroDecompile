package com.artifex.sonui.editor;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;

public class SelectionHandle extends View implements View.OnTouchListener {
    public static final int KIND_END = 2;
    public static final int KIND_START = 1;
    private int a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f3879b;
    private int c;
    private boolean d = false;
    private int e;
    private int f;
    private int g = 0;
    /* access modifiers changed from: private */
    public int h = 0;
    /* access modifiers changed from: private */
    public int i = 0;
    private boolean j = false;
    private SelectionHandleListener k;

    public interface SelectionHandleListener {
        void onDrag(SelectionHandle selectionHandle);

        void onEndDrag(SelectionHandle selectionHandle);

        void onStartDrag(SelectionHandle selectionHandle);
    }

    public SelectionHandle(Context context) {
        super(context);
        a(context);
    }

    public int getKind() {
        return this.a;
    }

    public Point getPoint() {
        Point point = new Point();
        int i2 = getLayoutParams().width;
        int i3 = getLayoutParams().height;
        int i4 = this.a;
        if (i4 == 1) {
            point.set((i2 / 2) + this.h, this.i + i3);
        } else if (i4 == 2) {
            point.set((i2 / 2) + this.h, this.i);
        }
        return point;
    }

    public Point getPosition() {
        return new Point(this.h, this.i);
    }

    public void hide() {
        setVisibility(8);
    }

    public void moveTo(int i2, int i3) {
        offsetLeftAndRight(i2 - this.h);
        offsetTopAndBottom(i3 - this.i);
        this.h = i2;
        this.i = i3;
        invalidate();
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.j) {
            Paint paint = new Paint();
            paint.setColor(-7829249);
            int width = getWidth();
            int height = getHeight();
            Path path = new Path();
            int i2 = this.a;
            if (i2 == 1) {
                float f2 = (float) (width / 4);
                path.moveTo(f2, 0.0f);
                float f3 = (float) ((height * 2) / 3);
                path.lineTo(f2, f3);
                path.lineTo((float) (width / 2), (float) height);
                float f4 = (float) ((width * 3) / 4);
                path.lineTo(f4, f3);
                path.lineTo(f4, 0.0f);
                path.lineTo(f2, 0.0f);
            } else {
                if (i2 == 2) {
                    float f5 = (float) (width / 4);
                    float f6 = (float) height;
                    path.moveTo(f5, f6);
                    float f7 = (float) (height / 3);
                    path.lineTo(f5, f7);
                    path.lineTo((float) (width / 2), 0.0f);
                    float f8 = (float) ((width * 3) / 4);
                    path.lineTo(f8, f7);
                    path.lineTo(f8, f6);
                    path.lineTo(f5, f6);
                }
                canvas.drawPath(path, paint);
            }
            path.close();
            canvas.drawPath(path, paint);
        }
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        SelectionHandleListener selectionHandleListener;
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        if (!rect.contains(rawX, rawY) && !this.d) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            Point position = getPosition();
            this.f3879b = rawX - position.x;
            this.c = rawY - position.y;
            this.e = rawX;
            this.f = rawY;
        } else if (action == 1) {
            this.d = false;
            SelectionHandleListener selectionHandleListener2 = this.k;
            if (selectionHandleListener2 != null) {
                selectionHandleListener2.onEndDrag(this);
            }
        } else if (action == 2) {
            if (!this.d) {
                int abs = Math.abs(rawX - this.e);
                int abs2 = Math.abs(rawY - this.f);
                int i2 = this.g;
                if (abs > i2 || abs2 > i2) {
                    this.d = true;
                    SelectionHandleListener selectionHandleListener3 = this.k;
                    if (selectionHandleListener3 != null) {
                        selectionHandleListener3.onStartDrag(this);
                    }
                }
            }
            moveTo(rawX - this.f3879b, rawY - this.c);
            if (this.d && (selectionHandleListener = this.k) != null) {
                selectionHandleListener.onDrag(this);
            }
        }
        return true;
    }

    public void setMayDraw(boolean z) {
        if (z != this.j) {
            this.j = z;
            invalidate();
        }
    }

    public void setPoint(int i2, int i3) {
        int i4;
        int i5 = getLayoutParams().width;
        int i6 = getLayoutParams().height;
        int i7 = this.a;
        if (i7 == 1) {
            i4 = i2 - (i5 / 2);
            i3 -= i6;
        } else if (i7 == 2) {
            i4 = i2 - (i5 / 2);
        } else {
            return;
        }
        moveTo(i4, i3);
    }

    public void setSelectionHandleListener(SelectionHandleListener selectionHandleListener) {
        this.k = selectionHandleListener;
    }

    public void show() {
        setVisibility(0);
    }

    public SelectionHandle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    private void a(Context context) {
        setOnTouchListener(this);
        this.g = (int) context.getResources().getDimension(R.dimen.sodk_editor_drag_slop);
        setWillNotDraw(false);
        this.a = Integer.parseInt((String) getTag());
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            public void onGlobalLayout() {
                SelectionHandle selectionHandle = SelectionHandle.this;
                selectionHandle.offsetLeftAndRight(selectionHandle.h);
                SelectionHandle selectionHandle2 = SelectionHandle.this;
                selectionHandle2.offsetTopAndBottom(selectionHandle2.i);
                SelectionHandle.this.invalidate();
            }
        });
        moveTo(0, 0);
    }

    public SelectionHandle(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(context);
    }
}
