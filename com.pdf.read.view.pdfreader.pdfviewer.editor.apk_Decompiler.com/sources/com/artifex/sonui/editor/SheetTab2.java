package com.artifex.sonui.editor;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

public class SheetTab2 extends LinearLayout {
    private static boolean a;

    /* renamed from: b  reason: collision with root package name */
    private int f3885b = 0;
    private boolean c = false;

    public SheetTab2(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(R.layout.sodk_editor_sheet_tab, this);
    }

    private View getOuterView() {
        return findViewById(R.id.sheetTab);
    }

    private Space getSpacerView() {
        return (Space) findViewById(R.id.spacer);
    }

    private ImageView getXView() {
        return (ImageView) findViewById(R.id.button2);
    }

    public static void setEditingEbabled(boolean z) {
        a = z;
    }

    public SOTextView getNameView() {
        return (SOTextView) findViewById(R.id.button1);
    }

    public int getSheetNumber() {
        return this.f3885b;
    }

    public String getText() {
        return getNameView().getText().toString();
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.c) {
            Paint paint = new Paint();
            paint.setColor(C3607eyd3OXAZgV.OooOo0(R.color.sodk_editor_excel_sheet_tab_highlight_color, getContext()));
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
                onClickListener.onClick(SheetTab2.this);
            }
        });
    }

    public void setOnClickTab(final View.OnClickListener onClickListener) {
        getOuterView().setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                onClickListener.onClick(SheetTab2.this);
            }
        });
    }

    public void setOnLongClickTab(final View.OnLongClickListener onLongClickListener) {
        getOuterView().setOnLongClickListener(new View.OnLongClickListener() {
            public boolean onLongClick(View view) {
                onLongClickListener.onLongClick(SheetTab2.this);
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
        this.f3885b = i;
    }

    public void setText(String str) {
        getNameView().setText(str);
    }

    public void showXView(boolean z) {
        ImageView imageView;
        int i;
        if (z) {
            imageView = getXView();
            i = 0;
        } else {
            imageView = getXView();
            i = 8;
        }
        imageView.setVisibility(i);
        getSpacerView().setVisibility(i);
    }

    public SheetTab2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
