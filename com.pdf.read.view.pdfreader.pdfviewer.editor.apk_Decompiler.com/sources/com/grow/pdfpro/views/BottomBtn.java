package com.grow.pdfpro.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o0oooo0.C7101BsUTWEAMAI;

public class BottomBtn extends ConstraintLayout {
    public final LinearLayout o0000OoO = ((LinearLayout) findViewById(R.id.btn_bottom));

    public BottomBtn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(context).inflate(R.layout.layout_bottom_pdf, this, true);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7101BsUTWEAMAI.eyd3OXAZgV);
            int resourceId = obtainStyledAttributes.getResourceId(0, 2131231337);
            if (resourceId > 0) {
                ((ImageView) findViewById(R.id.imgButton)).setImageResource(resourceId);
            }
            String string = obtainStyledAttributes.getString(1);
            if (string != null) {
                ((TextView) findViewById(R.id.tvButton)).setText(string);
                findViewById(R.id.tvButton).setVisibility(0);
            } else {
                findViewById(R.id.tvButton).setVisibility(8);
            }
            obtainStyledAttributes.recycle();
        }
        setClickable(true);
        setFocusable(true);
    }

    public void setChecked(boolean z) {
        this.o0000OoO.setPressed(z);
    }

    public void setEnable(boolean z) {
        setAlpha(z ? 1.0f : 0.4f);
        setClickable(z);
        setFocusable(z);
    }
}
