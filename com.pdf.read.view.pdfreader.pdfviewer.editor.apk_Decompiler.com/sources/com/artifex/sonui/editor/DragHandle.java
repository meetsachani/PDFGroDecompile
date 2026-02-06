package com.artifex.sonui.editor;

import android.content.Context;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;

public class DragHandle extends FrameLayout implements View.OnTouchListener {
    public static final int DRAG = 7;
    public static final int RESIZE_BOTTOM_LEFT = 5;
    public static final int RESIZE_BOTTOM_RIGHT = 6;
    public static final int RESIZE_TOP_LEFT = 3;
    public static final int RESIZE_TOP_RIGHT = 4;
    public static final int ROTATE = 8;
    public static final int SELECTION_BOTTOM_RIGHT = 2;
    public static final int SELECTION_TOP_LEFT = 1;
    private int a;

    /* renamed from: b  reason: collision with root package name */
    private int f3815b;
    private boolean c = false;
    private int d;
    private int e;
    private int f = 0;
    private int g = 0;
    private int h = 0;
    private DragHandleListener i = null;
    private int j;

    public DragHandle(Context context, int i2, int i3) {
        super(context);
        this.j = i3;
        View.inflate(context, i2, this);
        setOnTouchListener(this);
        this.f = (int) context.getResources().getDimension(R.dimen.sodk_editor_drag_slop);
    }

    public int getKind() {
        return this.j;
    }

    public Point getPosition() {
        return new Point(this.g, this.h);
    }

    public boolean isDragKind() {
        return this.j == 7;
    }

    public boolean isResizeKind() {
        int i2 = this.j;
        return i2 == 3 || i2 == 4 || i2 == 5 || i2 == 6;
    }

    public boolean isRotateKind() {
        return this.j == 8;
    }

    public boolean isSelectionKind() {
        int i2 = this.j;
        return i2 == 1 || i2 == 2;
    }

    public void moveTo(int i2, int i3) {
        offsetLeftAndRight(i2 - this.g);
        offsetTopAndBottom(i3 - this.h);
        this.g = i2;
        this.h = i3;
        invalidate();
    }

    public Point offsetCircleToEdge() {
        int i2;
        int i3;
        ImageView imageView = (ImageView) findViewById(R.id.handle_image);
        if (imageView != null) {
            double intrinsicHeight = (double) imageView.getDrawable().getIntrinsicHeight();
            double scaleY = (double) imageView.getScaleY();
            Double.isNaN(intrinsicHeight);
            Double.isNaN(scaleY);
            Double.isNaN(intrinsicHeight);
            Double.isNaN(scaleY);
            Double.isNaN(intrinsicHeight);
            Double.isNaN(scaleY);
            i3 = (int) (((intrinsicHeight * scaleY) * 0.707d) / 2.0d);
            int i4 = this.j;
            i2 = (i4 == 1 || i4 == 3 || i4 == 5) ? -i3 : i3;
            if (i4 == 1 || i4 == 3 || i4 == 4) {
                i3 = -i3;
            }
        } else {
            i2 = 0;
            i3 = 0;
        }
        return new Point(i2, i3);
    }

    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        offsetLeftAndRight(this.g);
        offsetTopAndBottom(this.h);
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        DragHandleListener dragHandleListener;
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            Point position = getPosition();
            this.a = rawX - position.x;
            this.f3815b = rawY - position.y;
            this.d = rawX;
            this.e = rawY;
        } else if (action == 1) {
            this.c = false;
            DragHandleListener dragHandleListener2 = this.i;
            if (dragHandleListener2 != null) {
                dragHandleListener2.onEndDrag(this);
            }
        } else if (action == 2) {
            if (!this.c) {
                int abs = Math.abs(rawX - this.d);
                int abs2 = Math.abs(rawY - this.e);
                int i2 = this.f;
                if (abs > i2 || abs2 > i2) {
                    this.c = true;
                    DragHandleListener dragHandleListener3 = this.i;
                    if (dragHandleListener3 != null) {
                        dragHandleListener3.onStartDrag(this);
                    }
                }
            }
            moveTo(rawX - this.a, rawY - this.f3815b);
            if (this.c && (dragHandleListener = this.i) != null) {
                dragHandleListener.onDrag(this);
            }
        }
        return true;
    }

    public void setDragHandleListener(DragHandleListener dragHandleListener) {
        this.i = dragHandleListener;
    }

    public void show(boolean z) {
        int visibility = getVisibility();
        int i2 = z ? 0 : 8;
        setVisibility(i2);
        if (i2 != visibility) {
            requestLayout();
        }
    }
}
