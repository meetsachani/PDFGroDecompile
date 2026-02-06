package com.artifex.sonui.editor;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Button;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;

public class ToolbarButton extends Button {
    private float a;

    public ToolbarButton(Context context) {
        super(context);
        a();
    }

    private void a() {
        this.a = getTextSize();
    }

    public static int getMaxWidth(ToolbarButton[] toolbarButtonArr) {
        int length = toolbarButtonArr.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            ToolbarButton toolbarButton = toolbarButtonArr[i2];
            if (toolbarButton != null) {
                toolbarButton.measure(-2, -2);
                int measuredWidth = toolbarButtonArr[i2].getMeasuredWidth();
                if (measuredWidth > i) {
                    i = measuredWidth;
                }
            }
        }
        return i;
    }

    public static void setAllSameSize(int i, ToolbarButton[] toolbarButtonArr) {
        for (ToolbarButton toolbarButton : toolbarButtonArr) {
            if (toolbarButton != null) {
                toolbarButton.setWidth(i);
            }
        }
    }

    public void hideText() {
        setTextSize(0.0f);
    }

    public void setDrawableColor(int i) {
        Drawable[] compoundDrawables = getCompoundDrawables();
        for (Drawable drawable : compoundDrawables) {
            if (drawable != null) {
                drawable.setTint(i);
            }
        }
    }

    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setAlpha(z ? 1.0f : 0.4f);
    }

    public void setImageResource(int i) {
        setCompoundDrawablesWithIntrinsicBounds((Drawable) null, getContext().getDrawable(i), (Drawable) null, (Drawable) null);
    }

    public void showText() {
        setTextSize(0, this.a);
    }

    public ToolbarButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public static void setAllSameSize(ToolbarButton[] toolbarButtonArr) {
        int measuredWidth;
        ToolbarButton toolbarButton;
        String str;
        int i = 0;
        for (int i2 = 0; i2 < r0; i2++) {
            ToolbarButton toolbarButton2 = toolbarButtonArr[i2];
            if (toolbarButton2 != null) {
                String[] split = toolbarButton2.getText().toString().split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                if (split.length == 2) {
                    str = split[0] + "\n" + split[1];
                    toolbarButton = toolbarButtonArr[i2];
                } else if (split.length == 3) {
                    str = split[0] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + split[1] + "\n" + split[2];
                    toolbarButton = toolbarButtonArr[i2];
                }
                toolbarButton.setText(str);
                i++;
            }
        }
        if (i > 0) {
            for (int i3 = 0; i3 < r0; i3++) {
                ToolbarButton toolbarButton3 = toolbarButtonArr[i3];
                if (toolbarButton3 != null) {
                    String charSequence = toolbarButton3.getText().toString();
                    if (!charSequence.contains("\n")) {
                        toolbarButtonArr[i3].setText(charSequence.concat("\n"));
                    }
                }
            }
        }
        int i4 = 0;
        for (ToolbarButton toolbarButton4 : toolbarButtonArr) {
            if (toolbarButton4 != null && (measuredWidth = toolbarButton4.getMeasuredWidth()) > i4) {
                i4 = measuredWidth;
            }
        }
        setAllSameSize(i4, toolbarButtonArr);
    }

    public ToolbarButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
