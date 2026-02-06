package com.artifex.sonui.editor;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;

public class SOEditText extends EditText {
    private SOEditTextOnSelectionChangeListener a = null;

    /* renamed from: b  reason: collision with root package name */
    private SOEditTextOnTextChangeListener f3874b = null;

    public SOEditText(Context context) {
        super(context);
    }

    public void onSelectionChanged(int i, int i2) {
        SOEditTextOnSelectionChangeListener sOEditTextOnSelectionChangeListener = this.a;
        if (sOEditTextOnSelectionChangeListener != null) {
            sOEditTextOnSelectionChangeListener.onSelectionChanged(i, i2);
        }
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        SOEditTextOnTextChangeListener sOEditTextOnTextChangeListener = this.f3874b;
        if (sOEditTextOnTextChangeListener != null) {
            sOEditTextOnTextChangeListener.onTextChanged(charSequence);
        }
    }

    public void setOnEditorActionListener(final SOEditTextOnEditorActionListener sOEditTextOnEditorActionListener) {
        setOnEditorActionListener(new TextView.OnEditorActionListener() {
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return sOEditTextOnEditorActionListener.onEditorAction((SOEditText) textView, i, keyEvent);
            }
        });
    }

    public void setOnSelectionChangeListener(SOEditTextOnSelectionChangeListener sOEditTextOnSelectionChangeListener) {
        this.a = sOEditTextOnSelectionChangeListener;
    }

    public void setOnTextChangeListener(SOEditTextOnTextChangeListener sOEditTextOnTextChangeListener) {
        this.f3874b = sOEditTextOnTextChangeListener;
    }

    public SOEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SOEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public SOEditText(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
