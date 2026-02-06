package com.artifex.sonui.editor;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Space;

public class SheetTab extends LinearLayout {
    private static boolean a;

    /* renamed from: b  reason: collision with root package name */
    private int f3881b = 0;
    private boolean c = false;

    public SheetTab(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(R.layout.sodk_editor_sheet_tab, this);
    }

    private View getOuterView() {
        return findViewById(R.id.sheetTab);
    }

    private Space getSpacerView() {
        return (Space) findViewById(R.id.spacer);
    }

    private SOTextView getXView() {
        return (SOTextView) findViewById(R.id.button2);
    }

    public static void setEditingEbabled(boolean z) {
        a = z;
    }

    public SOTextView getNameView() {
        return (SOTextView) findViewById(R.id.button1);
    }

    public int getSheetNumber() {
        return this.f3881b;
    }

    public String getText() {
        return getNameView().getText().toString();
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.c) {
            Paint paint = new Paint();
            paint.setColor(getContext().getColor(R.color.sodk_editor_excel_sheet_tab_highlight_color));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth((float) Utilities.convertDpToPixel((float) getContext().getResources().getInteger(R.integer.sodk_editor_selected_page_border_width)));
            canvas.drawRect(new Rect(0, 0, getWidth(), getHeight()), paint);
        }
    }

    public boolean performClick() {
        return getOuterView().performClick();
    }

    public void setHighlight(boolean z) {
        this.c = z;
        invalidate();
    }

    public void setOnClickDelete(final View.OnClickListener onClickListener) {
        getXView().setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                onClickListener.onClick(this);
            }
        });
    }

    public void setOnClickTab(final View.OnClickListener onClickListener) {
        getOuterView().setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                onClickListener.onClick(this);
            }
        });
    }

    public void setOnLongClickTab(final View.OnLongClickListener onLongClickListener) {
        getOuterView().setOnLongClickListener(new View.OnLongClickListener() {
            public boolean onLongClick(View view) {
                onLongClickListener.onLongClick(this);
                return true;
            }
        });
    }

    public void setSelected(boolean z) {
        boolean z2;
        getNameView().setSelected(z);
        getXView().setSelected(z);
        if (z) {
            setBackgroundResource(R.drawable.sodk_editor_sheet_tab_selected);
            if (a) {
                z2 = true;
                showXView(z2);
            }
        } else {
            setBackgroundResource(R.drawable.sodk_editor_sheet_tab);
        }
        z2 = false;
        showXView(z2);
    }

    public void setSheetNumber(int i) {
        this.f3881b = i;
    }

    public void setText(String str) {
        getNameView().setText(str);
    }

    public void showXView(boolean z) {
        SOTextView sOTextView;
        int i;
        if (z) {
            sOTextView = getXView();
            i = 0;
        } else {
            sOTextView = getXView();
            i = 8;
        }
        sOTextView.setVisibility(i);
        getSpacerView().setVisibility(i);
    }

    public SheetTab(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
