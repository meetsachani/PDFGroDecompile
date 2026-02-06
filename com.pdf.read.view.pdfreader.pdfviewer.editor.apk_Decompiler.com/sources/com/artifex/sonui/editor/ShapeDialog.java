package com.artifex.sonui.editor;

import android.content.Context;
import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.PopupWindow;

public class ShapeDialog implements View.OnTouchListener, PopupWindow.OnDismissListener {
    private static ShapeDialog c;
    private final Context a;

    /* renamed from: b  reason: collision with root package name */
    private final View f3880b;
    private NUIPopupWindow d;
    /* access modifiers changed from: private */
    public final onSelectShapeListener e;
    private int[] f;
    private final Point g = new Point();
    /* access modifiers changed from: private */
    public final Shape[] h = {new Shape("diamond", "Diamond", ""), new Shape("speech1", "WedgeEllipseCallout", ""), new Shape("speech2", "WedgeRectCallout", ""), new Shape("pentagon", "Pentagon", ""), new Shape("star", "Star", ""), new Shape("circle", "Ellipse", ""), new Shape("triangle1", "Triangle", ""), new Shape("triangle2", "RtTriangle", ""), new Shape("arrow1", "Arrow", ""), new Shape("arrow2", "LeftRightArrow", ""), new Shape("text", "TextBox", "fill-color:transparent"), new Shape("line", "Line", ""), new Shape("arrow-line", "Line", "end-decoration:\"arrow\""), new Shape("square", "Rect", ""), new Shape("rounded-square", "RoundRect", "")};

    public class Shape {
        public final String name;
        public final String properties;
        public final String shape;

        public Shape(String str, String str2, String str3) {
            this.name = str;
            this.shape = str2;
            this.properties = str3;
        }
    }

    public interface onSelectShapeListener {
        void onSelectShape(Shape shape);
    }

    public ShapeDialog(Context context, View view, onSelectShapeListener onselectshapelistener) {
        this.a = context;
        this.f3880b = view;
        this.e = onselectshapelistener;
    }

    /* access modifiers changed from: private */
    public void a() {
        this.d.dismiss();
        c = null;
    }

    public void onDismiss() {
        a();
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f = new int[2];
            this.d.getContentView().getLocationOnScreen(this.f);
            this.g.set((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        } else if (action == 2) {
            NUIPopupWindow nUIPopupWindow = this.d;
            int[] iArr = this.f;
            nUIPopupWindow.update(iArr[0] - (this.g.x - ((int) motionEvent.getRawX())), iArr[1] - (this.g.y - ((int) motionEvent.getRawY())), -1, -1, true);
        }
        return true;
    }

    public void show() {
        c = this;
        View inflate = LayoutInflater.from(this.a).inflate(R.layout.sodk_editor_shape_dialog, (ViewGroup) null);
        ((SOTextView) inflate.findViewById(R.id.shape_dialog_title)).setText(this.a.getString(R.string.sodk_editor_shape_upper));
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.row1);
        LinearLayout linearLayout2 = (LinearLayout) inflate.findViewById(R.id.row2);
        LinearLayout linearLayout3 = (LinearLayout) inflate.findViewById(R.id.row3);
        for (int i = 0; i < 3; i++) {
            LinearLayout linearLayout4 = new LinearLayout[]{linearLayout, linearLayout2, linearLayout3}[i];
            int childCount = linearLayout4.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                ((ImageButton) linearLayout4.getChildAt(i2)).setOnClickListener(new View.OnClickListener() {
                    public void onClick(View view) {
                        String str = (String) view.getTag();
                        int length = ShapeDialog.this.h.length;
                        for (int i = 0; i < length; i++) {
                            if (ShapeDialog.this.h[i].name.equalsIgnoreCase(str)) {
                                ShapeDialog.this.e.onSelectShape(ShapeDialog.this.h[i]);
                                ShapeDialog.this.a();
                                return;
                            }
                        }
                    }
                });
            }
        }
        NUIPopupWindow nUIPopupWindow = new NUIPopupWindow(this.a);
        this.d = nUIPopupWindow;
        nUIPopupWindow.setContentView(inflate);
        this.d.setClippingEnabled(false);
        inflate.setOnTouchListener(this);
        this.d.setOnDismissListener(this);
        this.d.setFocusable(true);
        inflate.measure(0, 0);
        this.d.setWidth(inflate.getMeasuredWidth());
        this.d.setHeight(inflate.getMeasuredHeight());
        this.d.showAtLocation(this.f3880b, 51, 50, 50);
    }
}
