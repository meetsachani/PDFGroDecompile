package com.artifex.sonui.editor;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.artifex.solib.SODoc;

public class ColorDialog implements View.OnTouchListener, PopupWindow.OnDismissListener {
    public static final int BG_COLORS = 2;
    public static final int FG_COLORS = 1;
    private static ColorDialog f;
    private final Context a;

    /* renamed from: b  reason: collision with root package name */
    private final View f3782b;
    /* access modifiers changed from: private */
    public final ColorChangedListener c;
    private final int d;
    private final SODoc e;
    private NUIPopupWindow g;
    private final String[] h = {"#000000", "#FFFFFF", "#D8D8D8", "#808080", "#EEECE1", "#1F497D", "#0070C0", "#C0504D", "#9BBB59", "#8064A2", "#4BACC6", "#F79646", "#FF0000", "#FFFF00", "#DBE5F1", "#F2DCDB", "#EBF1DD", "#00B050"};
    private boolean i = true;
    private int[] j;
    private final Point k = new Point();

    public ColorDialog(int i2, Context context, SODoc sODoc, View view, ColorChangedListener colorChangedListener) {
        this.a = context;
        this.f3782b = view;
        this.c = colorChangedListener;
        this.d = i2;
        this.e = sODoc;
    }

    public void onDismiss() {
        a();
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.j = new int[2];
            this.g.getContentView().getLocationOnScreen(this.j);
            this.k.set((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        } else if (action == 2) {
            NUIPopupWindow nUIPopupWindow = this.g;
            int[] iArr = this.j;
            nUIPopupWindow.update(iArr[0] - (this.k.x - ((int) motionEvent.getRawX())), iArr[1] - (this.k.y - ((int) motionEvent.getRawY())), -1, -1, true);
        }
        return true;
    }

    public void setShowTitle(boolean z) {
        this.i = z;
    }

    public void show() {
        int i2;
        Context context;
        f = this;
        View inflate = LayoutInflater.from(this.a).inflate(R.layout.sodk_editor_colors, (ViewGroup) null);
        SOTextView sOTextView = (SOTextView) inflate.findViewById(R.id.color_dialog_title);
        if (this.i) {
            if (this.d == 2) {
                context = this.a;
                i2 = R.string.sodk_editor_background;
            } else {
                context = this.a;
                i2 = R.string.sodk_editor_color;
            }
            sOTextView.setText(context.getString(i2));
        } else {
            sOTextView.setVisibility(8);
        }
        String[] bgColorList = this.d == 2 ? this.e.getBgColorList() : this.h;
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.fontcolors_row1);
        LinearLayout linearLayout2 = (LinearLayout) inflate.findViewById(R.id.fontcolors_row2);
        LinearLayout linearLayout3 = (LinearLayout) inflate.findViewById(R.id.fontcolors_row3);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            LinearLayout linearLayout4 = new LinearLayout[]{linearLayout, linearLayout2, linearLayout3}[i4];
            int childCount = linearLayout4.getChildCount();
            int i5 = 0;
            while (i5 < childCount) {
                Button button = (Button) linearLayout4.getChildAt(i5);
                int i6 = i3 + 1;
                if (i6 <= bgColorList.length) {
                    button.setVisibility(0);
                    button.setBackgroundColor(Color.parseColor(bgColorList[i3]));
                    button.setTag(bgColorList[i3]);
                    button.setOnClickListener(new View.OnClickListener() {
                        public void onClick(View view) {
                            ColorDialog.this.c.onColorChanged((String) view.getTag());
                            ColorDialog.this.onDismiss();
                        }
                    });
                } else {
                    button.setVisibility(8);
                }
                i5++;
                i3 = i6;
            }
        }
        Button button2 = (Button) inflate.findViewById(R.id.transparent_color_button);
        if (this.d == 2) {
            button2.setVisibility(0);
            button2.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    ColorDialog.this.c.onColorChanged((String) view.getTag());
                    ColorDialog.this.onDismiss();
                }
            });
        } else {
            button2.setVisibility(8);
        }
        NUIPopupWindow nUIPopupWindow = new NUIPopupWindow(this.a);
        this.g = nUIPopupWindow;
        nUIPopupWindow.setContentView(inflate);
        this.g.setClippingEnabled(false);
        inflate.setOnTouchListener(this);
        this.g.setOnDismissListener(this);
        this.g.setFocusable(true);
        inflate.measure(0, 0);
        this.g.setWidth(inflate.getMeasuredWidth());
        this.g.setHeight(inflate.getMeasuredHeight());
        this.g.showAtLocation(this.f3782b, 51, 50, 50);
    }

    private void a() {
        this.g.dismiss();
        f = null;
    }
}
