package com.artifex.sonui.editor;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.artifex.solib.SODoc;
import java.lang.reflect.Array;

public class AlignmentDialog implements View.OnClickListener, View.OnTouchListener, PopupWindow.OnDismissListener {
    private static AlignmentDialog e;
    private final Context a;

    /* renamed from: b  reason: collision with root package name */
    private final View f3773b;
    private final SODoc c;
    private final ImageButton[][] d;
    private NUIPopupWindow f;
    private int[] g;
    private final Point h = new Point();

    public AlignmentDialog(Context context, SODoc sODoc, View view) {
        int[] iArr = new int[2];
        iArr[1] = 3;
        iArr[0] = 3;
        this.d = (ImageButton[][]) Array.newInstance(ImageButton.class, iArr);
        this.a = context;
        this.f3773b = view;
        this.c = sODoc;
    }

    private void a() {
        int selectionAlignment = this.c.getSelectionAlignment();
        int selectionAlignmentV = this.c.getSelectionAlignmentV();
        int i = 0;
        while (i < 3) {
            int i2 = 0;
            while (i2 < 3) {
                this.d[i][i2].setSelected(i2 == selectionAlignment && i == selectionAlignmentV);
                i2++;
            }
            i++;
        }
    }

    private void b() {
        this.f.dismiss();
        e = null;
    }

    public void onClick(View view) {
        String[] split = ((String) view.getTag()).split(",");
        int parseInt = Integer.parseInt(split[0]);
        int parseInt2 = Integer.parseInt(split[1]);
        if (parseInt2 == 0) {
            this.c.setSelectionAlignment(0);
        } else if (parseInt2 == 1) {
            this.c.setSelectionAlignment(1);
        } else if (parseInt2 == 2) {
            this.c.setSelectionAlignment(2);
        }
        if (parseInt == 0) {
            this.c.setSelectionAlignmentV(0);
        } else if (parseInt == 1) {
            this.c.setSelectionAlignmentV(1);
        } else if (parseInt == 2) {
            this.c.setSelectionAlignmentV(2);
        }
        a();
    }

    public void onDismiss() {
        b();
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.g = new int[2];
            this.f.getContentView().getLocationOnScreen(this.g);
            this.h.set((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        } else if (action == 2) {
            NUIPopupWindow nUIPopupWindow = this.f;
            int[] iArr = this.g;
            nUIPopupWindow.update(iArr[0] - (this.h.x - ((int) motionEvent.getRawX())), iArr[1] - (this.h.y - ((int) motionEvent.getRawY())), -1, -1, true);
        }
        return true;
    }

    public void show() {
        e = this;
        View inflate = LayoutInflater.from(this.a).inflate(R.layout.sodk_editor_alignment_dialog, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.row1);
        LinearLayout linearLayout2 = (LinearLayout) inflate.findViewById(R.id.row2);
        LinearLayout linearLayout3 = (LinearLayout) inflate.findViewById(R.id.row3);
        for (int i = 0; i < 3; i++) {
            LinearLayout linearLayout4 = new LinearLayout[]{linearLayout, linearLayout2, linearLayout3}[i];
            int childCount = linearLayout4.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                ImageButton imageButton = (ImageButton) linearLayout4.getChildAt(i2);
                this.d[i][i2] = imageButton;
                imageButton.setTag("" + i + "," + i2);
                imageButton.setOnClickListener(this);
            }
        }
        a();
        NUIPopupWindow nUIPopupWindow = new NUIPopupWindow(inflate, -2, -2);
        this.f = nUIPopupWindow;
        nUIPopupWindow.setFocusable(true);
        inflate.measure(0, 0);
        Rect rect = new Rect();
        this.f3773b.getGlobalVisibleRect(rect);
        this.f.showAtLocation(this.f3773b, 51, rect.left, rect.bottom);
        this.f.setClippingEnabled(false);
        inflate.setOnTouchListener(this);
        this.f.setOnDismissListener(this);
    }
}
