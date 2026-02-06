package com.grow.common.utilities.feedback.custom;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatEditText;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o000OOoO.C1447OooO0oO;
import oOOO0O0O.o0oOo00O.C6342HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CustomEditText extends AppCompatEditText {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CustomEditText(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Typeface typeface;
        C8255OooO0o0.OooOOO0(context, "context");
        try {
            if (!isInEditMode()) {
                if (C6342HISPj7KHQ7.isSystemDefaultFont) {
                    typeface = null;
                } else {
                    typeface = C1447OooO0oO.Wja3o2vx62(R.font.lato_regular, getContext());
                    C8255OooO0o0.OooOO0(typeface);
                }
                if (typeface == null) {
                    typeface = Typeface.DEFAULT;
                    C8255OooO0o0.OooOO0o(typeface, "DEFAULT");
                }
                Typeface typeface2 = getTypeface();
                setTypeface(typeface, typeface2 != null ? typeface2.getStyle() : 0);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
