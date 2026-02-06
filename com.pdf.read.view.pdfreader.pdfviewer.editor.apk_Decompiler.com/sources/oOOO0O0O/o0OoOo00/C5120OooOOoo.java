package oOOO0O0O.o0OoOo00;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

/* renamed from: oOOO0O0O.o0OoOo00.OooOOoo  reason: case insensitive filesystem */
public abstract class C5120OooOOoo extends ImageButton {
    private int userSetVisibility = getVisibility();

    public C5120OooOOoo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.floatingActionButtonStyle);
    }

    public final void HISPj7KHQ7(int i, boolean z) {
        super.setVisibility(i);
        if (z) {
            this.userSetVisibility = i;
        }
    }

    public final int getUserSetVisibility() {
        return this.userSetVisibility;
    }

    public void setVisibility(int i) {
        HISPj7KHQ7(i, true);
    }
}
