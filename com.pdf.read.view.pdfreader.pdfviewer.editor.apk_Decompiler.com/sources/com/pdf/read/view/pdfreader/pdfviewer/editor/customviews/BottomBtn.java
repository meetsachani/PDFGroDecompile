package com.pdf.read.view.pdfreader.pdfviewer.editor.customviews;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o0oooo0.C7101BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BottomBtn extends LinearLayout {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BottomBtn(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        C8255OooO0o0.OooOOO0(context, "context");
        LayoutInflater.from(context).inflate(R.layout.layout_bottom_button, this, true);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7101BsUTWEAMAI.eyd3OXAZgV);
            C8255OooO0o0.OooOO0o(obtainStyledAttributes, "obtainStyledAttributes(...)");
            int resourceId = obtainStyledAttributes.getResourceId(2, R.drawable.ic_flip_black);
            if (resourceId > 0) {
                View findViewById = findViewById(R.id.imgButton);
                C8255OooO0o0.OooOO0O(findViewById, "null cannot be cast to non-null type android.widget.ImageView");
                ((ImageView) findViewById).setImageResource(resourceId);
            }
            String string = obtainStyledAttributes.getString(3);
            if (string != null) {
                View findViewById2 = findViewById(R.id.tvButton);
                C8255OooO0o0.OooOO0O(findViewById2, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) findViewById2).setText(string);
            }
            obtainStyledAttributes.recycle();
        }
        setClickable(true);
        setFocusable(true);
    }

    public final void setEnable(boolean z) {
        setAlpha(z ? 1.0f : 0.4f);
        setClickable(z);
        setFocusable(z);
    }
}
