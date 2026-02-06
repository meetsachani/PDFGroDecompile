package com.pdf.read.view.pdfreader.pdfviewer.editor.customviews;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o0oooo0.C7101BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class EditBtn extends ConstraintLayout {
    @Nullable
    private View viewBg;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EditBtn(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        C8255OooO0o0.OooOOO0(context, "context");
        LayoutInflater.from(context).inflate(R.layout.layout_edit_buton, this, true);
        if (attributeSet != null) {
            this.viewBg = findViewById(R.id.viewBg);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7101BsUTWEAMAI.BsUTWEAMAI);
            C8255OooO0o0.OooOO0o(obtainStyledAttributes, "obtainStyledAttributes(...)");
            int resourceId = obtainStyledAttributes.getResourceId(0, R.drawable.ic_preview_highlight);
            if (resourceId > 0) {
                View findViewById = findViewById(R.id.imgEdit);
                C8255OooO0o0.OooOO0O(findViewById, "null cannot be cast to non-null type android.widget.ImageView");
                ((ImageView) findViewById).setImageResource(resourceId);
            }
            obtainStyledAttributes.recycle();
        }
        setClickable(true);
        setFocusable(true);
    }

    public final void setChoose(boolean z) {
        if (z) {
            View view = this.viewBg;
            C8255OooO0o0.OooOO0(view);
            view.setVisibility(0);
            return;
        }
        View view2 = this.viewBg;
        C8255OooO0o0.OooOO0(view2);
        view2.setVisibility(4);
    }

    public final void setEnable(boolean z) {
        setAlpha(z ? 1.0f : 0.4f);
        setClickable(z);
        setFocusable(z);
    }
}
