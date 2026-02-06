package com.artifex.sonui.editor;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.text.InputFilter;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import com.artifex.solib.c;
import com.artifex.solib.h;
import com.artifex.sonui.editor.PDFFormEditor;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class PDFFormCheckboxEditor extends PDFFormEditor {
    public PDFFormCheckboxEditor(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void a(Canvas canvas) {
        double factor = this.mPageView.getFactor();
        double convertDpToPixel = (double) Utilities.convertDpToPixel(1.0f);
        Double.isNaN(convertDpToPixel);
        int HISPj7KHQ7 = (int) C2371HISPj7KHQ7.HISPj7KHQ7(convertDpToPixel, convertDpToPixel, convertDpToPixel, factor);
        if (HISPj7KHQ7 < 2) {
            HISPj7KHQ7 = 2;
        }
        Paint paint = new Paint();
        paint.setColor(-65536);
        paint.setStrokeWidth((float) HISPj7KHQ7);
        paint.setStyle(Paint.Style.STROKE);
        Rect rect = new Rect(0, 0, getWidth(), getHeight());
        int i = (-HISPj7KHQ7) / 2;
        rect.inset(i, i);
        rect.offset(3, 1);
        canvas.drawRect(rect, paint);
    }

    public void doubleTap(float f, float f2) {
    }

    public SOEditText getEditText() {
        return (SOEditText) findViewById(R.id.pdf_checkbox_editor);
    }

    public void onDraw(Canvas canvas) {
        if (!this.mStopped) {
            super.onDraw(canvas);
            if (this.mDocViewAtRest) {
                a(canvas);
            }
        }
    }

    public void setupInput() {
        this.mEditText.requestFocus();
    }

    public void singleTap(float f, float f2) {
        toggle();
    }

    public void start(DocMuPdfPageView docMuPdfPageView, int i, c cVar, DocView docView, h hVar, Rect rect, PDFFormEditor.EditorListener editorListener) {
        super.start(docMuPdfPageView, i, cVar, docView, hVar, rect, editorListener);
        AnonymousClass1 r1 = new InputFilter() {
            public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                if (charSequence.toString().equals("\n")) {
                    new Handler().post(new Runnable() {
                        public void run() {
                            PDFFormCheckboxEditor.this.stop();
                            PDFFormCheckboxEditor.this.mEditorListener.onStopped();
                        }
                    });
                    return null;
                } else if (!charSequence.toString().equals(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
                    return null;
                } else {
                    PDFFormCheckboxEditor.this.toggle();
                    return null;
                }
            }
        };
        this.mEditText.setFilters(new InputFilter[]{r1});
    }

    public boolean stop() {
        if (this.mStopped) {
            return true;
        }
        super.stop();
        SOEditText sOEditText = this.mEditText;
        if (sOEditText != null) {
            sOEditText.setOnKeyListener((View.OnKeyListener) null);
            this.mEditText.setFilters(new InputFilter[0]);
        }
        return true;
    }

    public void toggle() {
        this.mWidget.i();
        this.mDoc.a(this.mPageNumber);
    }
}
